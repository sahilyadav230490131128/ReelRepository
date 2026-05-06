package com.example.EEIC.Dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class CommentResponse {

    private Long parentCommentId;
    private Long commentId;
    private String commentText;
    private String commentUser;
}
