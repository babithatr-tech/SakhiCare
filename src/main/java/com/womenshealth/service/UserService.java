package com.womenshealth.service;

import com.womenshealth.model.Student;
import com.womenshealth.model.Admin;
import com.womenshealth.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public void registerStudent(String fullName, String email,
                                String password, int age) {

        if (fullName == null || fullName.isBlank())
            throw new IllegalArgumentException("Name is required");

        if (email == null ||
            !email.trim().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            throw new IllegalArgumentException("Enter a valid email");

        if (password == null || password.length() < 8)
            throw new IllegalArgumentException("Password must contain at least 8 characters");

        if (age < 13 || age > 100)
            throw new IllegalArgumentException("Enter a valid age");

        String normalizedEmail = email.trim().toLowerCase();

        if (userRepository.existsByEmail(normalizedEmail))
            throw new IllegalArgumentException("This email is already registered");

        Student student = new Student(
            0, fullName.trim(), normalizedEmail,
            passwordEncoder.encode(password), age
        );

        userRepository.save(student);
    }
    public boolean isOwner(String email) {
    if (email == null) return false;
    return userRepository.isOwner(email.trim().toLowerCase());
}

    public boolean loginStudent(String email, String password) {
        if (email == null || password == null) return false;

        String hash = userRepository.findPasswordHashByEmail(
            email.trim().toLowerCase()
        );

        return hash != null && passwordEncoder.matches(password, hash);
    }

    public boolean loginAdmin(String email, String password) {
    if (email == null || password == null) return false;

    String normalizedEmail = email.trim().toLowerCase();

    String hash = userRepository.findPasswordHashByEmail(normalizedEmail);

    if (hash == null || !passwordEncoder.matches(password, hash))
        return false;

    return userRepository.isAdmin(normalizedEmail)
            || userRepository.isOwner(normalizedEmail);
}
}