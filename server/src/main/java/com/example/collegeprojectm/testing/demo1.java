package com.example.collegeprojectm.testing;


import org.springframework.stereotype.Service;

@Service
public class demo1 implements  Nothing{

    @Override
    public String printMsg(String Name){
        return "demo 1 implements" + Name ;

    }


}
