package com.example.EEIC.Controllers;

import com.example.EEIC.Exceptions.ReelNotFoundException;
import com.example.EEIC.Service.ReelService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/like/reel")
public class LikeController {

    private final ReelService reelService;

    @PostMapping("{reelId}/like")
    public ResponseEntity<?> reelLike(
            @PathVariable("reelId") Long reelId
    )
    {
        Map<String,Boolean> map = reelService.reelLikeService(reelId);
        return ResponseEntity.ok().body(map);
    }
    @ExceptionHandler(ReelNotFoundException.class)
    public ResponseEntity<?> reelNotFoundExceptionHandler()
    {
        return ResponseEntity.badRequest().body(Map.of("error", "Reel with this id not found"));
    }
}
