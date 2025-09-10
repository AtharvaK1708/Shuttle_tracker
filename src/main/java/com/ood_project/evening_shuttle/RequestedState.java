package com.ood_project.evening_shuttle;


import com.ood_project.evening_shuttle.model.Student;

// Class handles functionality in the requested state, according to the state design pattern

public class RequestedState implements State {
    @Override
    public void handleRequest(Student student) {
        System.out.println("Student has requested a shuttle.");
        student.setState("requested");
    }

    @Override
    public String getStateName() {
        return "requested";
    }
}