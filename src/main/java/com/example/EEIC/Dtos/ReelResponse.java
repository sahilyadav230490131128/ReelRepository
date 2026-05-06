package com.example.EEIC.Dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@Data
public class ReelResponse {
    private Long id;
    private String videoUrl;
    private String caption;
    private LocalDateTime createdAt;
    private String userName;
    private Long likesCount;
    private boolean likedByUser;
    private Long commentsCount;
}
