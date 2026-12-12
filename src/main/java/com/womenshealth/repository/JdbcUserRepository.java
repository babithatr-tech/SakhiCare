package com.womenshealth.repository;

import com.womenshealth.model.User;
import com.womenshealth.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.womenshealth.model.Admin;
import java.util.List;

@Repository
public class JdbcUserRepository implements UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcUserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void save(User user) {

        Integer age = null;

        if (user instanceof Student) {
            Student student = (Student) user;
            age = student.getAge();
        }

        String sql = """
                INSERT INTO users
                (full_name, email, password_hash, role, age)
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                user.getFullName(),
                user.getEmail(),
                user.getPasswordHash(),
                user.getRole(),
                age
        );
    }

    @Override
    public boolean existsByEmail(String email) {

        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";

        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, email
        );

        return count != null && count > 0;
    }

    @Override
    public String findPasswordHashByEmail(String email) {

        String sql = "SELECT password_hash FROM users WHERE email = ?";

        return jdbcTemplate.query(
                sql,
                resultSet -> {
                    if (resultSet.next()) {
                        return resultSet.getString("password_hash");
                    }
                    return null;
                },
                email
        );
    }
    @Override
public boolean isOwner(String email) {
    Integer count = jdbcTemplate.queryForObject(
        "SELECT COUNT(*) FROM users WHERE email = ? AND role = ?",
        Integer.class, email, "OWNER");

    return count != null && count > 0;
}
    @Override
public boolean isAdmin(String email) {
    Integer count = jdbcTemplate.queryForObject(
        "SELECT COUNT(*) FROM users WHERE email = ? AND role = ?",
        Integer.class,
        email,
        "ADMIN"
    );

    return count != null && count > 0;
}
@Override
public List<Admin> findAllAdmins() {
    return jdbcTemplate.query(
        "SELECT id, full_name, email, password_hash FROM users WHERE role = 'ADMIN'",
        (rs, rowNum) -> new Admin(
            rs.getInt("id"),
            rs.getString("full_name"),
            rs.getString("email"),
            rs.getString("password_hash"),
            "SakhiCare Admin"
        )
    );
}

@Override
public void deleteAdmin(String email) {
    jdbcTemplate.update(
        "DELETE FROM users WHERE email = ? AND role = 'ADMIN'",
        email
    );
}
@Override
public boolean ownerExists() {
    Integer count = jdbcTemplate.queryForObject(
        "SELECT COUNT(*) FROM users WHERE role = 'OWNER'",
        Integer.class
    );

    return count != null && count > 0;
}
}