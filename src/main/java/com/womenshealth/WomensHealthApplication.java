package com.womenshealth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WomensHealthApplication {

    public static void main(String[] args) {

        SpringApplication.run(WomensHealthApplication.class, args);

        System.out.println("Women's Health Portal Started Successfully!");
    }
}