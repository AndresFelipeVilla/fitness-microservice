package com.fitness.userservice.mapper;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.model.User;
import org.mapstruct.Mapper;

import java.util.Optional;


@Mapper(componentModel = "spring")
public interface UserMapper {

    RegisterRequest toRequest(User user);
    User toUser (RegisterRequest registerRequest);
    UserResponse toResponse(User user);


}
