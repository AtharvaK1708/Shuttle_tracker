package com.ood_project.evening_shuttle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShuttleController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/requestPickup")
    public ResponseEntity<String> requestPickup(@RequestParam String suid) {
        if (studentService.isValidStudent(suid)) {
            return ResponseEntity.ok("Valid SUID: Pickup request accepted");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid SUID");
        }
    }
}