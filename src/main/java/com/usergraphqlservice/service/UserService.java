package com.usergraphqlservice.service;

import com.usergraphqlservice.entity.UserEntity;
import com.usergraphqlservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Business layer for user operations.
 */
@Service
@RequiredArgsConstructor
public class UserService {

    /**
     * Constructor injection via Lombok.
     */
    private final UserRepository repository;

    /**
     * Fetch all users from DB.
     */
    public List<UserEntity> findAll() {
        return repository.findAll();
    }

    /**
     * Save new user.
     */
    public UserEntity create(String name, String email) {
        UserEntity user = UserEntity.builder()
                .name(name)
                .email(email)
                .build();

        return repository.save(user);
    }
}
