package com.example.Kouvee.repositories;

import com.example.Kouvee.models.role.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Role getOneByNameIs(String name);
}
