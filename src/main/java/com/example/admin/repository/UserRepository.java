package com.example.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.admin.entity.User;

public interface UserRepository  extends JpaRepository<User,Long>{

}
