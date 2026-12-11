package com.womenshealth.demo;

import com.womenshealth.model.User;
import com.womenshealth.model.Student;
import com.womenshealth.model.Admin;
import com.womenshealth.model.HealthEducator;

public class UserPolymorphismDemo {

    public static void main(String[] args) {

        User student = new Student(
                1, "Ananya", "ananya@gmail.com", "demo-hash-1", 20
        );

        User admin = new Admin(
                2, "Priya", "priya@gmail.com", "demo-hash-2", "Management"
        );

        User educator = new HealthEducator(
                3, "Meera", "meera@gmail.com", "demo-hash-3", "Women's Health"
        );

        User[] users = {student, admin, educator};

        for (User user : users) {
            System.out.println("Name: " + user.getFullName());
            System.out.println("Role: " + user.getRole());
            System.out.println("Dashboard: " + user.getDashboardPath());
            System.out.println("----------------------------");
        }
    }
}