package com.example.EEIC.Mapper;

import ch.qos.logback.core.model.ComponentModel;
import com.example.EEIC.Dtos.RegisterUserRequest;
import com.example.EEIC.Dtos.UserDto;
import com.example.EEIC.Entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(RegisterUserRequest request);

    UserDto toDto(User user);
}
