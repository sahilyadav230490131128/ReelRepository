package com.example.EEIC.Dtos;

import com.example.EEIC.Entities.Comment;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ReplyResponse {

    private Long commentId;
    private String commentText;
    @JsonProperty("commentUser")
    private String user;

}
