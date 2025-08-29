package com.example.hms.repository;

import com.example.hms.model.User;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


public interface UserRepository  extends MongoRepository<User,String> {
    Optional<User> findByEmail(String email);
}
