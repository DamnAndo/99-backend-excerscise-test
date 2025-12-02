package com._exercise.nandosan.user_service.repository;

import com._exercise.nandosan.user_service.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> { }

