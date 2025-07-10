package com.axs.readycash.user.service;

import com.axs.readycash.user.model.User;
import com.axs.readycash.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user){
        return userRepository.save(user);
    }

    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }

    public Optional<User> updateUser(Long id, User updateUser){
        return userRepository.findById(id).map(existingUser -> {
           existingUser.setName(updateUser.getName());
           existingUser.setNric(updateUser.getNric());
           return userRepository.save(existingUser);
        });
    }

    public boolean deleteUser(Long id){
        if (userRepository.existsById(id)){
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
