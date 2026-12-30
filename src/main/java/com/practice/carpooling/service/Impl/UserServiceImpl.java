package com.practice.carpooling.service.Impl;

import com.practice.carpooling.dto.request.RegisterUserRequest;
import com.practice.carpooling.dto.response.UserResponse;
import com.practice.carpooling.exception.ConflictException;
import com.practice.carpooling.exception.ResourceNotFoundException;
import com.practice.carpooling.model.User;
import com.practice.carpooling.repositories.UserRepo;
import com.practice.carpooling.service.UserService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepo repo;

    public UserResponse registerUser(RegisterUserRequest request){

        if(repo.existsByPhone(request.getPhone())){
            throw new ConflictException("This phone number is already registered in system.");
        }

        User user = User.builder()
                    .name(request.getName())
                    .age(request.getAge())
                    .phone(request.getPhone())
                    .build();

        User savedUser = repo.save(user);

        return mapUserToUserResponse(savedUser);
    }

    public UserResponse getUserById(Long id){

        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No user exists with id: " + id));
        
        return mapUserToUserResponse(user);
    }

    public List<UserResponse> getAllUsers(){

        return repo.findAll().stream()
                .map(u -> mapUserToUserResponse(u))
                .toList();
    }

    private UserResponse mapUserToUserResponse(User u){

        return UserResponse.builder()
                .id(u.getId())
                .name(u.getName())
                .phone(u.getPhone())
                .age(u.getAge())
                .build();
    }
}
