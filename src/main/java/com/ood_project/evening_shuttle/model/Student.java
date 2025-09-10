package com.ood_project.evening_shuttle.model;

import com.ood_project.evening_shuttle.IdleState;
import com.ood_project.evening_shuttle.RequestedState;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// Get access to Student collection in the MongoDB database
@Document(collection = "Student")
public class Student {

    @Id
    private String id;
    private String suid;
    private String name;
    private String state;

    public Student(String suid, String name) {
        this.suid = suid;
        this.name = name;
        this.state = "idle"; // Initial state of student will be idle
    }

    // Getters and Setters:

    public String getSuid() {
        return suid;
    }

    public void setSuid(String suid) {
        this.suid = suid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    // Methods to follow the state design pattern and set states accordingly
    public void setStateIdle() {
        this.state = new IdleState().getStateName();
    }

    public void setStateRequested() {
        this.state = new RequestedState().getStateName();
    }
}