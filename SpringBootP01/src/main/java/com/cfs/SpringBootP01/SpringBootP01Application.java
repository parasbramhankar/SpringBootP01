package com.cfs.SpringBootP01;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootP01Application implements CommandLineRunner {

    public final Car car;


    SpringBootP01Application(Car car){
        System.out.println("this is the main class constructor");
        this.car=car;
    }


	public static void main(String[] args) {
        System.out.println("this is main method");
		SpringApplication.run(SpringBootP01Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println("this is the run method ");
        car.drive();
    }

}
