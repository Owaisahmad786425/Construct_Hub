package com.construct_hub.user_service.service;


import com.construct_hub.user_service.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class JwtService {
    private final JwtEncoder jwtEncoder;

    public String generateToken(User user){
        Instant now=Instant.now();

        JwtClaimsSet claims=JwtClaimsSet.builder()
                .issuer("construct-hub")
                .subject(user.getUserId().toString())
                .issuedAt(now)
                .expiresAt(now.plusSeconds(3600))
                .claim("role",user.getRole().name())
                .claim("role",user.getRole().name())
                .build();

        JwsHeader header=JwsHeader
                .with(MacAlgorithm.HS256)
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(header,claims))
                .getTokenValue();
    }



}
