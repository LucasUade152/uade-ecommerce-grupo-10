package com.uade.tpo.marketplace.services.interfaces;

import java.util.List;

import com.uade.tpo.marketplace.entity.User;

public interface UserService {
    User registerUser(User user);
    User getUserById(Long id);
    User getUserByEmail(String email);
    List<User> getAllUsers();
    User getAdminUser();
}
