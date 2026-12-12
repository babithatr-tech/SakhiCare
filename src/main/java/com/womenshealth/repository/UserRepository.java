package com.womenshealth.repository;

import com.womenshealth.model.User;
import java.util.List;
import com.womenshealth.model.Admin;

public interface UserRepository {

    void save(User user);

    boolean existsByEmail(String email);
    boolean isOwner(String email);

    String findPasswordHashByEmail(String email);

    boolean isAdmin(String email);
    List<Admin> findAllAdmins();
    boolean ownerExists();

void deleteAdmin(String email);
}