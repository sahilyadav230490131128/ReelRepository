package com.example.EEIC.Dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@AllArgsConstructor
@Data
public class FeedResponse {
    private List<ReelResponse> content;
    private int page;
    private int size;
    private Long totalElements;
    private int totalPages;
    private boolean lastPage;
    private boolean hasPrevious;
    private boolean hasNext;


}
