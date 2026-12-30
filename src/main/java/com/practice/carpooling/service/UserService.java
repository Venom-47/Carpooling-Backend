package com.practice.carpooling.service;

import com.practice.carpooling.dto.request.RegisterUserRequest;
import com.practice.carpooling.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse registerUser(RegisterUserRequest request);
    UserResponse getUserById(Long id);
    List<UserResponse> getAllUsers();
}
