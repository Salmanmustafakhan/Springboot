package com.usergraphqlservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.usergraphqlservice.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

}
