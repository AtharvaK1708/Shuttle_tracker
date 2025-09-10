package com.ood_project.evening_shuttle.repository;

import com.ood_project.evening_shuttle.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {
    Student findBySuid(String suid);
}