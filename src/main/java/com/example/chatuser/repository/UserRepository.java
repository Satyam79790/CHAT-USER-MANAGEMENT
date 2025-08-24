
package com.example.chatuser.repository;

import com.example.chatuser.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UserRepository {
    private final JdbcTemplate jdbc;

    public UserRepository(JdbcTemplate jdbc) { 
    	this.jdbc = jdbc;
    	}

    private static class UserMapper implements RowMapper<User> {
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new User(rs.getLong("id"), rs.getString("name"), rs.getString("email"));
        }
    }

    public List<User> findAll() {
        return jdbc.query("SELECT * FROM users", new UserMapper());
    }

    public User findById(Long id) {
        return jdbc.queryForObject("SELECT * FROM users WHERE id=?", new UserMapper(), id);
    }

    public int save(User user) {
        return jdbc.update("INSERT INTO users(name,email) VALUES(?,?)", user.getName(), user.getEmail());
    }

    public int update(Long id, User user) {
        return jdbc.update("UPDATE users SET name=?, email=? WHERE id=?", user.getName(), user.getEmail(), id);
    }

    public int delete(Long id) {
        return jdbc.update("DELETE FROM users WHERE id=?", id);
    }
}
