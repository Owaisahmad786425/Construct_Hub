package com.construct_hub.user_service.controller;

import com.construct_hub.user_service.Model.User;
import com.construct_hub.user_service.dto.*;
import com.construct_hub.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody UserRequest userRequest){
        UserResponse userResponse= userService.registerUser(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt){
        Long loggedInUserId= Long.valueOf(jwt.getSubject());

        String role=jwt.getClaimAsString("role");

        if(!loggedInUserId.equals(id) && !"ADMIN".equals(role)){
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Access denied"
            );
        }
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@Valid @RequestBody LoginRequest request){
        LoginResponse response=userService.loginUser(request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update")
    public ResponseEntity<UserResponse> updateUser(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody UpdateUserRequest request){
        Long userId=Long.valueOf(jwt.getSubject());

        UserResponse userResponse=userService.updateUser(userId,request);
        return ResponseEntity.ok(userResponse);
    }


    @PutMapping("/update/password")
    public ResponseEntity<Boolean> updatePassword(@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody ChangePasswordRequest request){
        Long userId=Long.valueOf(jwt.getSubject());

        return ResponseEntity.ok(userService.updatePassword(userId,request));
}

@PatchMapping("/{id}/role")
    public ResponseEntity<UserResponse> updateRole(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt,@Valid @RequestBody UpdateRoleRequest request){
        String role=jwt.getClaimAsString("role");

        if(!"ADMIN".equals(role)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Access denied");
        }

        return ResponseEntity.ok(userService.updateRole(id,request));
}

@GetMapping("/all")
    public ResponseEntity<List<UserResponse>> getAllUsers(@AuthenticationPrincipal Jwt jwt){
        String role=jwt.getClaimAsString("role");

        if(!"ADMIN".equals(role)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Access denied");
        }

        return ResponseEntity.ok(userService.getAllUsers());
}

}
