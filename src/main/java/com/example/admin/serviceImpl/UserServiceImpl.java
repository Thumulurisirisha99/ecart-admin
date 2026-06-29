package com.example.admin.serviceImpl;

import org.springframework.stereotype.Service;

import com.example.admin.entity.Role;
import com.example.admin.entity.User;
import com.example.admin.repository.RoleRepository;
import com.example.admin.repository.UserRepository;
import com.example.admin.service.UserService;


@Service
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;

    private final RoleRepository roleRepository;


    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }


    @Override
    public User register(User user) {

        // check role exists
        if (user.getRole() != null) {

            Role role = roleRepository
                    .findById(user.getRole().getRoleId())
                    .orElseThrow(() ->
                        new RuntimeException("Role not found"));

            user.setRole(role);
        }


        // default status
        user.setStatus(1001);


        return userRepository.save(user);
    }

}