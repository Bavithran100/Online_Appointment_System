package com.example.Online_Appointment_System.service;

import com.example.Online_Appointment_System.model.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User registerUser(User user);
    Optional<User> findByEmail(String email);
    User findById(Long id);
    List<User> findByRole(User.Role role);
}
