package com.construct_hub.user_service.Respository;

import com.construct_hub.user_service.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
