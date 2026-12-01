package com.example.loan_application.user.repository;

import com.example.loan_application.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}