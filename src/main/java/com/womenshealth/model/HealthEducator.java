package com.womenshealth.model;

public class HealthEducator extends User {

    private String specialization;

    public HealthEducator(int id, String fullName, String email,
                          String passwordHash, String specialization) {

        super(id, fullName, email, passwordHash);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String getRole() {
        return "HEALTH EDUCATOR";
    }

    @Override
    public String getDashboardPath() {
        return "/educator/dashboard";
    }
}