package com.example.collegeprojectm.controller;

import com.example.collegeprojectm.testing.router;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthChecker {

    @Autowired
    private final router router1;

    public HealthChecker(router router1) {
        this.router1 = router1;
    }

    @GetMapping("/health-checker")
    public String health_checker(){
    return " server is running on port 8080";}

   @GetMapping("/testing")
        public String process1(@RequestParam String name){
            return  router1.process(name);

       }



}
