package com.jetacademy.springsecurity.dao.repository;

import com.jetacademy.springsecurity.dao.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {

    Optional<UserEntity> getByName (String name);
}
