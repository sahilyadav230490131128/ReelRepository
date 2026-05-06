package com.example.EEIC.Controllers;
import com.example.EEIC.Dtos.ReelPostRequest;
import com.example.EEIC.Entities.Comment;
import com.example.EEIC.Exceptions.ReelNotFoundException;
import com.example.EEIC.Mapper.ReelMapper;
import com.example.EEIC.Repositories.LikeRepository;
import com.example.EEIC.Repositories.ReelRepository;
import com.example.EEIC.Service.AuthService;
import com.example.EEIC.Service.CloudinaryService;
import com.example.EEIC.Service.ReelService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/reels")
public class ReelController {

    private final ReelService reelService;

    @PostMapping("/post")
    public ResponseEntity<?> postNewReel(
           @RequestParam MultipartFile file,
            @RequestParam String caption,
           @RequestParam String visibility
           )
    {
        return ResponseEntity.ok(reelService.postNewReelService(file,caption,visibility));
    }

    @GetMapping("/getFeed")
    public ResponseEntity<?> getReelsFeed(
            @RequestParam(defaultValue = "0")int page,
            @RequestParam(defaultValue = "10")int size
    )
    {
        var feedResponse = reelService.getReelService(page,size);
        return  ResponseEntity.ok(feedResponse);
    }


}
