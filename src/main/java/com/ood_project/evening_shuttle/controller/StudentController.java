package com.ood_project.evening_shuttle.controller;

import com.ood_project.evening_shuttle.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/requestPickup")
    public ResponseEntity<?> requestShuttle(@RequestParam String suid) { // Take in an SUID as a parameter
        Integer eta = studentService.requestShuttle(suid);

        if (eta != -1) { // If the SUID is valid
            return ResponseEntity.ok("ETA: " + eta + " minutes");
        } else { // if the SUID is invalid
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid SUID");
        }
    }
}