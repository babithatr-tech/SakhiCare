package com.womenshealth.repository;

import com.womenshealth.model.User;

public interface UserRepository {

    void save(User user);

    boolean existsByEmail(String email);

    String findPasswordHashByEmail(String email);

    boolean isAdmin(String email);
}