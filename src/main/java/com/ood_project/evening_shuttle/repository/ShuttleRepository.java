package com.ood_project.evening_shuttle.repository;

import com.ood_project.evening_shuttle.model.Shuttle;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ShuttleRepository extends MongoRepository<Shuttle, String> {
}