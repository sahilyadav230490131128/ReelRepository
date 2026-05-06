package com.example.EEIC.Service;

import com.example.EEIC.Dtos.FeedResponse;
import com.example.EEIC.Dtos.ReelPostRequest;
import com.example.EEIC.Dtos.ReelResponse;
import com.example.EEIC.Entities.Like;
import com.example.EEIC.Entities.Reel;
import com.example.EEIC.Exceptions.ReelNotFoundException;
import com.example.EEIC.Mapper.ReelMapper;
import com.example.EEIC.Repositories.CommentRepository;
import com.example.EEIC.Repositories.LikeRepository;
import com.example.EEIC.Repositories.ReelRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@AllArgsConstructor
@Service
public class ReelService {

    private final LikeRepository likeRepository;
    private final CommentRepository commentRepository;
    private final ReelMapper reelMapper;
    private final ReelRepository reelRepository;
    private final AuthService authService;
    private final CloudinaryService cloudinaryService;

    public FeedResponse getReelService(int page,int size)
    {
        var pageable = PageRequest.of(page,size, Sort.by("createdAt").descending());
        Page<Reel> reelPage = reelRepository.findAll(pageable);
        List<Long> reelIds = reelPage.getContent().stream().map(reel -> reel.getReelId()).toList();
        List<Long> likedByUser = likeRepository.likedByUser(authService.getCurrentUser().getId(),reelIds);
        Map<Long,Long> likesCount = likeRepository.findLikesCount(reelIds).stream().collect(Collectors.toMap(
                row->(Long) row[0],
                row->(Long) row[1]
        ));
        Map<Long,Long> commentsCount = commentRepository.findCommentsCount(reelIds).stream().collect(Collectors.toMap(
                row->(Long) row[0],
                row->(Long) row[1]
        ));
        List<ReelResponse> content = reelPage.getContent().stream().map(r->
                {
                    var reelResponse = reelMapper.toReelResponse(r);
                    reelResponse.setLikesCount(likesCount.getOrDefault(r.getReelId(),0L));
                    reelResponse.setCommentsCount(commentsCount.getOrDefault(r.getReelId(),0L));
                    reelResponse.setLikedByUser(likedByUser.contains(r.getReelId()));
                    return reelResponse;
                }
        ).toList();
        var feedResponse = FeedResponse.builder()
                .content(content)
                .page(reelPage.getNumber()+1)
                .size(reelPage.getSize())
                .totalPages(reelPage.getTotalPages())
                .totalElements(reelPage.getTotalElements())
                .lastPage(reelPage.isLast())
                .hasPrevious(reelPage.hasPrevious())
                .hasNext(reelPage.hasNext())
                .build();
       return feedResponse;
    }
    public ReelResponse postNewReelService(MultipartFile multipartFile,String caption,String visibility)
    {
        var postRequest = ReelPostRequest.builder()
                .videoUrl(cloudinaryService.uploadVideo(multipartFile))
                .visibility((visibility==""||visibility==null)?"public":visibility)
                .caption((caption==""||caption==null)?"":caption)
                .build();


        var user = authService.getCurrentUser();
        var reel = reelMapper.toReel(postRequest);
        user.addReel(reel);
        reelRepository.save(reel);
        var reelResponse = reelMapper.toReelResponse(reel);
        reelResponse.setLikesCount(likeRepository.countByReel_ReelId(reel.getReelId()));
        reelResponse.setCommentsCount(0L);
        reelResponse.setLikedByUser(authService.getCurrentUser().getLikes().contains(reel.getReelId()));
        return reelResponse;
    }

    public Map<String,Boolean> reelLikeService(Long reelId)
    {
        var user = authService.getCurrentUser();
        var reel = reelRepository.findById(reelId).orElseThrow(()->new ReelNotFoundException());
        var alreadyLiked = likeRepository.findByUserIdAndReelId(user.getId(), reel.getReelId()).orElse(null);
        if(alreadyLiked!=null)
        {
            likeRepository.delete(alreadyLiked);
            return Map.of("Like",false);
        }
        var like = Like.builder()
                .user(user)
                .reel(reel)
                .createdAt(LocalDateTime.now())
                .build();

        likeRepository.save(like);
        return  Map.of("Like",true);
    }

}
