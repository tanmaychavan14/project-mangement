package com.example.collegeprojectm.testing;


import org.springframework.stereotype.Service;

@Service
public class router {

    private final demo1 a;
    private final demo2 b;

    public router( demo1 a , demo2 b){
    this.a = a;
    this.b = b;}

    public String process(String name){
        if(name.equals("demo1")){
         return   a.printMsg(name);
        }
        else{
           return b.printMsg(name);
        }
    }

}
