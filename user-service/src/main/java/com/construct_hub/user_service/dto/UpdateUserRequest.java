package com.construct_hub.user_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UpdateUserRequest {

    @NotBlank
    @Size(max =255)
    String name;

    @NotBlank
    @Pattern(regexp = "^\\+?[0-9]{10,15}$")
    String phone;

    @Size(max=255)
    String address;
}
