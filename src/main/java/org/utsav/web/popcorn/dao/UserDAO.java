package org.utsav.web.popcorn.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.utsav.web.popcorn.entity.User;
import org.utsav.web.popcorn.exception.auth.UserAlreadyExistsException;
import org.utsav.web.popcorn.exception.auth.UserNotFoundException;
import org.utsav.web.popcorn.repository.IUserRepository;

@Component
public class UserDAO implements IUserDAO {

    @Autowired
    IUserRepository userRepository;

    PasswordEncoder bCryptPasswordEncoder;

    public UserDAO() {
        bCryptPasswordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public User getUser(int id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    @Override
    public void createUser(User user) {
        User existingByName = userRepository.findByUserName(user.getUserName());
        if (existingByName != null) throw new UserAlreadyExistsException("User name is Already Exists");
        User existingByEmail = userRepository.findByEmail(user.getEmail());
        if (existingByEmail != null) throw new UserAlreadyExistsException("Email is Already Exists");
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    @Override
    public User validateUser(String userNameOrEmail, String password) {
        User existing = userRepository.findByUserNameOrEmail(userNameOrEmail, userNameOrEmail).orElseThrow(() -> new UserNotFoundException("Invalid user-name or email"));
        if (!bCryptPasswordEncoder.matches(password, existing.getPassword()))
            throw new UserNotFoundException("Invalid Password");
        return existing;
    }

    @Override
    public void deleteUser(int id) {
        userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        userRepository.deleteById(id);
    }

    @Override
    public void updateUser(int id, User user) {
        User existing = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        if (user.getUserName() != null) existing.setUserName(user.getUserName());
        if (user.getPassword() != null) existing.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        if (user.getEmail() != null) existing.setEmail(user.getEmail());
        if (user.getRole() != null) existing.setUserName(user.getRole().name());

        userRepository.save(existing);
    }
}
