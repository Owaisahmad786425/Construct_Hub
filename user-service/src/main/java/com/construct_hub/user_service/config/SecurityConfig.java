package com.construct_hub.user_service.config;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
                .csrf(csrf->csrf.disable())
                .sessionManagement(session->session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth-> auth
                        .dispatcherTypeMatchers(DispatcherType.ERROR)
                        .permitAll()
                        .requestMatchers(HttpMethod.POST,"/users/register","/users/login").permitAll()

                        .requestMatchers(HttpMethod.GET,"/users/get/**").authenticated()
                        .requestMatchers(HttpMethod.PUT,"/users/update")
                        .authenticated()
                        .requestMatchers(HttpMethod.PATCH,"/users/*/role")
                        .authenticated()
                        .requestMatchers(HttpMethod.PUT,"/users/update/password")
                        .authenticated()
                        .anyRequest().denyAll()
                )
                .oauth2ResourceServer(oauth2->oauth2.jwt(Customizer.withDefaults()));

                return http.build();
    }

}
