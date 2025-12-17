package com.panda.kandasamy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.panda.kandasamy.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    
} 