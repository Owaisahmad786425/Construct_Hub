package com.construct_hub.user_service.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

//this annotation means that we are giving the configuration instructions for our applications=
//Spring Boot automatically discovers this class during application startup
@Configuration
public class PasswordConfig {

    //IoC container is the part of spring framework used for creating, managing and configuring objects rather than doing these things manually



    //Bean is applied to Methods rather than all component annotations are applied with class
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }



}
