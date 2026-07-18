package com.example.collegeprojectm.testing;

import org.springframework.stereotype.Service;

@Service
public class demo2 implements  Nothing {

    @Override
    public String printMsg(String Name){
        return "demo 2 return " + Name;
    }
}
