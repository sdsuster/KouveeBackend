package com.example.Kouvee.repositories;

import com.example.Kouvee.models.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends SoftDeleteRepository<User, Long> {
    User findByUsername(String username);
    User findByUsernameAndDeletedAtIsNull(String username);
    Page<User> findByRoleNameAndDeletedAtIsNull(String name, Pageable pageable);
    Page<User> findByNameContainingIgnoreCaseAndRoleNameAndDeletedAtIsNull(String name, String role, Pageable pageable);
    Page<User> findByRoleNameNotAndDeletedAtIsNull(String name, Pageable pageable);
    Page<User> findByNameContainingIgnoreCaseAndRoleNameNotAndDeletedAtIsNull(String name, String role, Pageable pageable);
    Page<User> findByNameContainingIgnoreCaseAndDeletedAtIsNull(String name, Pageable pageable);
    User findByUsernameAndPasswordAndDeletedAtIsNull(String username, String password);
}
