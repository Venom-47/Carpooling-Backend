package com.practice.carpooling.repositories.inmemory;

import com.practice.carpooling.model.User;
import com.practice.carpooling.repositories.UserRepo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryUserRepo implements UserRepo {
    private final Map<Long,User> users = new ConcurrentHashMap<>();
    private final Set<String> phoneBook = ConcurrentHashMap.newKeySet();

    private final AtomicLong id = new AtomicLong(0);

    @Override
    public User save(User user) {
        
        if(user.getId() == null) user.setId(id.incrementAndGet());
        users.put(user.getId(), user);

        phoneBook.add(user.getPhone());

        return User.builder()
                .id(user.getId())
                .name(user.getName())
                .age(user.getAge())
                .phone(user.getPhone())
                .build();
    }

    @Override
    public Optional<User> findById(Long id) {

        User foundUser = null;

        if(users.containsKey(id)){
            User user = users.get(id);

            foundUser =  User.builder()
                    .id(user.getId())
                    .name(user.getName())
                    .age(user.getAge())
                    .phone(user.getPhone())
                    .build();
        }

        return Optional.ofNullable(foundUser);
    }

    @Override
    public List<User> findAll() {
        
        List<User> allUsers = new ArrayList<>();

        for(User user: users.values()){

            allUsers.add(
                User.builder()
                .id(user.getId())
                .name(user.getName())
                .age(user.getAge())
                .phone(user.getPhone())
                .build()
            );
        }

        return allUsers;
    }

    @Override
    public boolean existsByPhone(String phone) {
        
        return phoneBook.contains(phone);
    }

}
