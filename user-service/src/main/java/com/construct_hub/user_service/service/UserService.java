package com.construct_hub.user_service.service;


import com.construct_hub.user_service.Enums.Role;
import com.construct_hub.user_service.Model.User;
import com.construct_hub.user_service.Respository.UserRepository;
import com.construct_hub.user_service.dto.UserRequest;
import com.construct_hub.user_service.dto.UserResponse;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    //for registration of new user
    public UserResponse registerUser(UserRequest request) {

        //this is basically normalization
        //means that we are storing the email in a general purpose format to avoid duplicacy issues
        //Locale.ROOT ka matlb no matter konse language me lowercase horha wo genral purpose same hoga for every language
        String email=request.getEmail().trim().toLowerCase(Locale.ROOT);

        if(userRepository.existsByEmail(email)){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already registered"
            );
        }

        if(userRepository.existsByPhone(request.getPhone())){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Phone number already exists"
            );
        }

        if(request.getPassword().getBytes(StandardCharsets.UTF_8).length>72){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Password is too long"
            );
        }
        User user=new User();
        user.setName(request.getName());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        user.setRole(Role.CUSTOMER);

        User savedUser= userRepository.save(user);

        return convertToResponse(savedUser);

    }

    public UserResponse convertToResponse(User user){
        UserResponse response=new UserResponse();

        response.setUserId(user.getUser_id());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setAddress(user.getAddress());
        response.setRole(user.getRole());
        response.setCreatedAt(user.getCreated_at());
        response.setUpdatedAt(user.getUpdated_at());

        return response;

    }

    public UserResponse getUserById(Long id){
        User user=userRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id: "+id));
        return convertToResponse(user);
    }
}
