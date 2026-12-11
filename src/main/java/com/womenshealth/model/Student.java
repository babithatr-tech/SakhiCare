package com.womenshealth.model;

public class Student extends User {

    private int age;

    public Student(int id, String fullName, String email,
                   String passwordHash, int age) {

        super(id, fullName, email, passwordHash);
        setAge(age);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 13 || age > 100) {
            throw new IllegalArgumentException("Invalid age");
        }
        this.age = age;
    }

    @Override
    public String getRole() {
        return "STUDENT";
    }

    @Override
    public String getDashboardPath() {
        return "/student/dashboard";
    }
}