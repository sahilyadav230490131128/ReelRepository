package com.example.EEIC.Controllers;
import com.example.EEIC.Dtos.CommentRequest;
import com.example.EEIC.Entities.Comment;
import com.example.EEIC.Exceptions.CommentNotFoundException;
import com.example.EEIC.Exceptions.ReelNotFoundException;
import com.example.EEIC.Mapper.CommentMapper;
import com.example.EEIC.Repositories.CommentRepository;
import com.example.EEIC.Repositories.ReelRepository;
import com.example.EEIC.Service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/comments")
public class CommentsController {

    private final ReelRepository reelRepository;
    private final AuthService authService;
    private final CommentRepository commentRepository;
    private final CommentMapper commentMapper;

    @PostMapping("reels/{reelId}/comment")
    public ResponseEntity<?> postReelComment(
            @PathVariable("reelId") Long reelId,
            @RequestBody CommentRequest request
    )
    {
        var reel = reelRepository.findById(reelId).orElseThrow(()->new ReelNotFoundException());
        var comment = Comment.builder()
                .reel(reel)
                .user(authService.getCurrentUser())
                .parentComment(null)
                .commentText(request.getText())
                .createdAt(LocalDateTime.now())
                .build();
        commentRepository.save(comment);
        var commentResponse = commentMapper.toCommentResponse(comment);
        return ResponseEntity.ok(commentResponse);

    }
    @GetMapping("/reels")
    public ResponseEntity<?> getAllCommentsOfReel(
            @RequestParam Long reelId,
            @RequestParam int page,
            @RequestParam int size
    )
    {
        var pageable = PageRequest.of(page,size, Sort.by("createdAt").descending());
        var commentResponses = commentRepository.findAllByReelId(reelId,pageable).stream().map(c->commentMapper.toCommentResponse(c)).toList();

        return ResponseEntity.ok(commentResponses);
    }

    @GetMapping("/reply")
    private ResponseEntity<?> getReplyOfAComment(
            @RequestParam Long commentId,
            @RequestParam(defaultValue = "5") int size
    )
    {
        var pageable = PageRequest.of(0,size,Sort.by("createdAt").descending());
        var replies = commentRepository.findAllByParentComment_CommentId(commentId,pageable).stream().map(c->commentMapper.toReplyResponse(c));
        return ResponseEntity.ok(replies);
    }
    @GetMapping("/{commentId}")
    public ResponseEntity<?> getCommentById(
            @PathVariable Long commentId
    )
    {
        var comment = commentRepository.findById(commentId).orElseThrow(()->new CommentNotFoundException());
        var commentResponse = commentMapper.toCommentResponse(comment);
        return ResponseEntity.ok(commentResponse);
    }
    @PostMapping("reels/{reelId}/{parentCommentId}/comment")
    public ResponseEntity<?> reelCommentReply(
            @PathVariable("reelId") Long reelId,
            @PathVariable("parentCommentId") Long parentCommentId,
            @RequestBody CommentRequest request
    )
    {
        var reel = reelRepository.findById(reelId).orElseThrow(()->new ReelNotFoundException());
        var parentComment = commentRepository.findById(parentCommentId).orElseThrow(()->new CommentNotFoundException());
        if(!parentComment.getReel().getReelId().equals(reelId))
        {
            throw new IllegalArgumentException();
        }
        var commentReply = Comment.builder()
                .reel(reel)
                .user(authService.getCurrentUser())
                .parentComment(parentComment)
                .commentText(request.getText())
                .createdAt(LocalDateTime.now())
                .build();
       var savedReply = commentRepository.save(commentReply);
        var replyResponse = commentMapper.toReplyResponse(savedReply);
        return ResponseEntity.ok(replyResponse);

    }
    @ExceptionHandler(ReelNotFoundException.class)
    public ResponseEntity<?> reelNotFoundExceptionHandler()
    {
        return ResponseEntity.badRequest().body(Map.of("error", "Reel with this id not found"));
    }
    @ExceptionHandler(CommentNotFoundException.class)
    public ResponseEntity<?> commentNotFoundExceptionHandler()
    {
        return ResponseEntity.badRequest().body(Map.of("error","Comment with this id didn't found,you can't reply"));
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> IllegalArgumentExceptionHandler()
    {
        return ResponseEntity.badRequest().body(Map.of("error","Comment with this id doesn't belong to this reel"));
    }

}
