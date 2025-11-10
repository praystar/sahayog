package com.esociety.repository;

import com.esociety.model.Society;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface SocietyRepository extends MongoRepository<Society, String> {
    Optional<Society> findBySocietyName(String societyName);
}





