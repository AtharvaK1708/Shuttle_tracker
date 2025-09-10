package com.ood_project.evening_shuttle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Check if a student exists by their SUID
    public boolean isValidStudent(String suid) {
        return studentRepository.existsBySuid(suid);
    }
}