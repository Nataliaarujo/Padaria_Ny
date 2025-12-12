package com.javaNaty.padaria.infrastructure.repository;

import com.javaNaty.padaria.infrastructure.entitys.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
    User findByUsername(String username);
}
