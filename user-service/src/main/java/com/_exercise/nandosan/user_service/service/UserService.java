package com._exercise.nandosan.user_service.service;

import com._exercise.nandosan.user_service.model.User;
import com._exercise.nandosan.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    public Page<User> getUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("createdAt").descending());
        return repo.findAll(pageable);
    }

    public Optional<User> getUser(Long id) {
        return repo.findById(id);
    }

    public User create(String name) {
        return repo.save(User.builder().name(name).build());
    }
}

