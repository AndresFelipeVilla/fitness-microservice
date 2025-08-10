package com.fitness.userservice.service;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import jakarta.validation.Valid;

public interface IUserService {

    public UserResponse register(RegisterRequest request);
    public UserResponse getUserProfile(Long userId);

    Boolean existByKeycloakId(String userId);
}
