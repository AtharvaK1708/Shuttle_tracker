package com.ood_project.evening_shuttle.controller;


import com.ood_project.evening_shuttle.service.ShuttleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShuttleController {

    @Autowired
    private ShuttleService shuttleService;

    // add passenger request which takes in an SUID and address as a parameter
    @GetMapping("/addPassenger")
    public String addPassenger(@RequestParam String suid, @RequestParam String address) {
        return shuttleService.addPassenger(address); // adds to the address list for the shuttle
    }


}