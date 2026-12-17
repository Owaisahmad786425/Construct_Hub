package com.construct_hub.user_service.dto;

import com.construct_hub.user_service.Enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {
    private Long userId;

    private String email;

    private Role role;

    private String token;

}
