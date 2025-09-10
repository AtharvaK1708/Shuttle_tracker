package com.ood_project.evening_shuttle;

import com.ood_project.evening_shuttle.model.Student;

// Class handles functionality in the idle state, according to the state design pattern

public class IdleState implements State {
    @Override
    public void handleRequest(Student student) {
        System.out.println("Student is idle, no active requests.");
        student.setState("requested");  // Set state as a string
    }

    @Override
    public String getStateName() {
        return "idle";
    }
}