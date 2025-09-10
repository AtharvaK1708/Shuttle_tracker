package com.ood_project.evening_shuttle.service;

import com.ood_project.evening_shuttle.model.Student;
import com.ood_project.evening_shuttle.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;

// I have used a random generator to give some ETA to the student, just to simulate real conditions.


@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Integer requestShuttle(String suid) {
        // Find the input SUID in the database, if it exists
        Student student = studentRepository.findBySuid(suid);

        if (student != null) {
            // Generate random ETA from 1 to 20
            int eta = new Random().nextInt(20) + 1;

            // Update student state to "requested" using the state design pattern
            student.setStateRequested(); // Set state as "requested"
            studentRepository.save(student);

            return eta;
        } else {
            // return -1 if the SUID is invalid, and print a message from the controller
            return -1;
        }
    }
}