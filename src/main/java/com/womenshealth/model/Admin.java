package com.womenshealth.model;

public class Admin extends User {

    private String department;

    public Admin(int id, String fullName, String email,
                 String passwordHash, String department) {

        super(id, fullName, email, passwordHash);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    @Override
    public String getDashboardPath() {
        return "/admin/dashboard";
    }
}