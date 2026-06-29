package com.example.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.admin.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

}