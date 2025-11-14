package com.dataguy.crudop.dao;

import com.dataguy.crudop.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDAO {
    private final JdbcTemplate jdbc;

    public UserDAO(JdbcTemplate jdbc){
        this.jdbc = jdbc;
    }

    private final RowMapper<User> rowMapper = (rs, rowNum) -> {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setName(rs.getString("name"));
        user.setEmail(rs.getString("email"));
        user.setAge(rs.getInt("age"));
        return user;
    };

    public List<User> findAll() {
        return jdbc.query("SELECT * FROM users", rowMapper);
    }

    public User findById(int id) {
        return jdbc.queryForObject("SELECT * FROM users WHERE id=?", rowMapper, id);
    }

    public void save(User user) {
        jdbc.update("INSERT INTO users(name, email, age) VALUES(?, ?, ?)",
                user.getName(), user.getEmail(), user.getAge());
    }

    public void update(User user) {
        jdbc.update("UPDATE users SET name=?, email=?, age=? WHERE id=?",
                user.getName(), user.getEmail(), user.getAge(), user.getId());
    }

    public void delete(int id) {
        jdbc.update("DELETE FROM users WHERE id=?", id);
    }

}
