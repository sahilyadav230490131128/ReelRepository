package com.example.EEIC.Mapper;

import com.example.EEIC.Dtos.ReelPostRequest;
import com.example.EEIC.Dtos.ReelResponse;
import com.example.EEIC.Entities.Reel;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Mapper(componentModel = "spring")
public interface ReelMapper {
    @Mapping(target = "visibility", expression = "java(com.example.EEIC.Entities.Visibility.valueOf(request.getVisibility().toUpperCase()))")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    Reel toReel(ReelPostRequest request);


    @Mapping(target="id",source = "reelId")
    @Mapping(target = "userName",source = "user.name")
    ReelResponse toReelResponse(Reel reel);


}
