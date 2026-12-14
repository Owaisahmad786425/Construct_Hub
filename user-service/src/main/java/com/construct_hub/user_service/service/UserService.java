package com.construct_hub.user_service.service;


import com.construct_hub.user_service.Model.User;
import com.construct_hub.user_service.Respository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public ResponseEntity<String> createUser(User user){
      userRepository.save(user);
      return ResponseEntity.ok("User created successfully");
    }

    public ResponseEntity<User> getUsers(Long id){
        return ResponseEntity.ok(userRepository.findById(id).get());
    }

}
