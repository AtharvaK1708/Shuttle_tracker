package com.ood_project.evening_shuttle;

import com.ood_project.evening_shuttle.model.Student;

// Interface to make the state design pattern on the student side
public interface State {
    void handleRequest(Student student);
    String getStateName();
}

