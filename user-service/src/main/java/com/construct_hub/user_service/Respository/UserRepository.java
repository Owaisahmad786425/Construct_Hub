package com.construct_hub.user_service.Respository;

import com.construct_hub.user_service.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    //finds a user using email address
    //Mainly used during login to retrieve user details
    //Optional is used because the user may or may not exist
    Optional<User> findByEmail(String email);

    //checks wether email is already registered
    //Returns true if the email exists, otherwise false
    //Used during registration to prevent duplicate users
    boolean existsByEmail(String email);


    //this time checking the existence of phone number
    boolean existsByPhone(String phone);

}
