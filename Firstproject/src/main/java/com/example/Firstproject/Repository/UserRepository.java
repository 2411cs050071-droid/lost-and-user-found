package com.example.Firstproject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Firstproject.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}