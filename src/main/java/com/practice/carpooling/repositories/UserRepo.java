package com.practice.carpooling.repositories;

import com.practice.carpooling.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepo {
    User save(User user);
    Optional<User> findById(Long id);
    List<User> findAll();
    boolean existsByPhone(String phone);
}
