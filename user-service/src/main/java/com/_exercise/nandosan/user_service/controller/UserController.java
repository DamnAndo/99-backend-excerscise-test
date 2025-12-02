package com._exercise.nandosan.user_service.controller;

import com._exercise.nandosan.user_service.model.User;
import com._exercise.nandosan.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

public class UserController {

    private  UserService service;

    @GetMapping("/users")
    public Map<String, Object> getUsers(
            @RequestParam(defaultValue = "1") Integer page_num,
            @RequestParam(defaultValue = "10") Integer page_size
    ) {
        Page<User> users = service.getUsers(page_num, page_size);
        return Map.of(
                "result", true,
                "users", users.getContent()
        );
    }

    @GetMapping("/users/{id}")
    public Map<String, Object> getUserById(@PathVariable Long id) {
        return Map.of(
                "result", true,
                "user", service.getUser(id).orElse(null)
        );
    }

    @PostMapping(value = "/users", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Map<String, Object> createUser(@RequestParam String name) {
        User newUser = service.create(name);

        return Map.of(
                "result", true,
                "user", newUser
        );
    }


}
