
package com.example.chatuser.controller;

import com.example.chatuser.model.User;
import com.example.chatuser.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service = service; }

    @GetMapping
    public List<User> all() { return service.getAll(); }

    @GetMapping("/{id}")
    public User one(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    public String create(@RequestBody User u) {
        service.create(u);
        return "User created";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody User u) {
        service.update(id, u);
        return "User updated";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "User deleted";
    }
}
