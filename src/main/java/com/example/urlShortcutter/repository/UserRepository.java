package com.example.urlShortcutter.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.urlShortcutter.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByGithubId(long githubId);
}