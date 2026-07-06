package com.demo.erasm_project.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.Role;
import com.demo.erasm_project.entity.User;
import com.demo.erasm_project.repository.RoleRepository;
import com.demo.erasm_project.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public User addUser(User user) {

        if (user == null) {
            throw new RuntimeException(
                    "User cannot be null"
            );
        }

        if (user.getPassword() == null ||
                user.getPassword().isBlank()) {

            throw new RuntimeException(
                    "Password cannot be empty"
            );
        }

        if (user.getRole() == null) {

            throw new RuntimeException(
                    "Role is required"
            );
        }

        int roleId =
                user.getRole().getRoleId();

        Role existingRole =
                roleRepository
                        .findById(roleId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Role not found with id: "
                                                + roleId
                                )
                        );

      
        user.setRole(existingRole);

     
        user.setPassword(
                passwordEncoder.encode(
                        user.getPassword()
                )
        );

        user.setActive(true);

        user.setCreatedAt(
                LocalDateTime.now()
        );

        user.setUpdatedAt(
                LocalDateTime.now()
        );

        
        return userRepository.save(user);
    }


    public User getUser(int id) {

        return userRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with id: "
                                        + id
                        )
                );
    }


    public List<User> getAllUsers() {

        return userRepository.findAll();
    }


    public User getUserByEmail(
            String email) {

        return userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with email: "
                                        + email
                        )
                );
    }


    public User updateUser(
            int id,
            User user) {

        User existingUser =
                userRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found with id: "
                                                + id
                                )
                        );


        if (user.getName() != null &&
                !user.getName().isBlank()) {

            existingUser.setName(
                    user.getName()
            );
        }


       
        if (user.getEmail() != null &&
                !user.getEmail().isBlank()) {

            existingUser.setEmail(
                    user.getEmail()
            );
        }


        
        existingUser.setActive(
                user.isActive()
        );

        if (user.getPassword() != null &&
                !user.getPassword().isBlank()) {

            existingUser.setPassword(
                    passwordEncoder.encode(
                            user.getPassword()
                    )
            );
        }


        if (user.getRole() != null) {

            int roleId =
                    user.getRole()
                            .getRoleId();

            Role existingRole =
                    roleRepository
                            .findById(roleId)
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Role not found with id: "
                                                    + roleId
                                    )
                            );

            existingUser.setRole(
                    existingRole
            );
        }
        existingUser.setUpdatedAt(
                LocalDateTime.now()
        );


        return userRepository.save(
                existingUser
        );
    }


    public String deleteUser(int id) {

        User existingUser =
                userRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found with id: "
                                                + id
                                )
                        );

        userRepository.delete(
                existingUser
        );

        return "User deleted successfully";
    }
}