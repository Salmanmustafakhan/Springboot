package com.usergraphqlservice.controller;

import com.usergraphqlservice.entity.UserEntity;
import com.usergraphqlservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * GraphQL Controller maps schema to Java methods.
 */
@Controller
@RequiredArgsConstructor
public class UserGraphqlController {

    private final UserService service;

    /**
     * Maps GraphQL Query.users -> Java method.
     */
    @QueryMapping
    public List<UserEntity> users() {
        return service.findAll();
    }

    /**
     * Maps GraphQL Mutation.createUser.
     */
    @MutationMapping
    public UserEntity createUser(
            @Argument String name,
            @Argument String email
    ) {
        return service.create(name, email);
    }
}
