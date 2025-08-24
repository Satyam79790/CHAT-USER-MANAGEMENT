
package com.example.chatuser.service;

import com.example.chatuser.model.User;
import com.example.chatuser.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }

    public List<User> getAll() { return repo.findAll(); }
    public User get(Long id) { return repo.findById(id); }
    public void create(User u) { repo.save(u); }
    public void update(Long id, User u) { repo.update(id, u); }
    public void delete(Long id) { repo.delete(id); }
}
