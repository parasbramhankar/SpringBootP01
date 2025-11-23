package com.cfs.SpringBootP01;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {


    @Autowired
    Engine engine;

    Car(Engine engine){
        System.out.println("this is the car constructor");
        this.engine=engine;
    }

    void drive(){
        int start=engine.start();
        if(start>0){
            System.out.println("Car engine started...");
        }else{
            System.out.println("engine in trouble");
        }
    }
}
