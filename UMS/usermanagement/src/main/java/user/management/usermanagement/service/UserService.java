package user.management.usermanagement.service;

import user.management.usermanagement.dto.LoginRequest;
import user.management.usermanagement.dto.RegisterRequest;
import user.management.usermanagement.entity.User;

import java.util.List;

import jakarta.validation.Valid;

public interface UserService {
    String registerUser(@Valid RegisterRequest dto);
    User getUserById(Long id);
    List<User> getAllUsers();
    void deleteUser(Long id);
    User findByEmail(String email); // for login
	String login(@Valid LoginRequest dto);
	void registerUser(User user);
}
