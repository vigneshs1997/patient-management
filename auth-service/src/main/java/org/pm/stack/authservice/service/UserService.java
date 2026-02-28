package org.pm.stack.authservice.service;

import org.pm.stack.authservice.model.User;
import org.pm.stack.authservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {//Register the class as Spring Service with @Service

    /*Dependency Injection*/
    private final UserRepository userRepository; //instance variable

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public Optional<User> findByEmail(String email){
          return userRepository.findByEmail(email);
    }
}
