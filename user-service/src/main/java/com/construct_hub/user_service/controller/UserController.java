package com.construct_hub.user_service.controller;

import com.construct_hub.user_service.Model.User;
import com.construct_hub.user_service.service.UserService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    ResponseEntity<String> createUser(@RequestBody User user){
        return userService.createUser(user);
    }

    @GetMapping("/get/{id}")
    ResponseEntity<User> getUsers(@PathVariable Long id) {
        return userService.getUsers(id);
    }


}
