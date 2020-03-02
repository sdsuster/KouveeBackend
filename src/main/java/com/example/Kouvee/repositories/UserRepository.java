package com.example.Kouvee.repositories;

import com.example.Kouvee.models.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends SoftDeleteRepository<User, Long> {
    User findByUsername(String username);
    User findByUsernameAndDeletedAtIsNull(String username);
    User findByUsernameAndPasswordAndDeletedAtIsNull(String username, String password);
}
