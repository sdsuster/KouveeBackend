package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.role.Role;
import com.example.Kouvee.models.role.RoleResponse;
import com.example.Kouvee.services.RoleService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class RoleServiceImpl implements RoleService {
    @Override
    public RoleResponse find(Long id) {
        return null;
    }

    @Override
    public RoleResponse delete(Long id) {
        return null;
    }

    @Override
    public RoleResponse store(Role obj) {
        return null;
    }

    @Override
    public RoleResponse update(Long id, Role obj) {
        return null;
    }

    @Override
    public List<RoleResponse> all() {
        return null;
    }

    @Override
    public List<RoleResponse> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<RoleResponse> pagination(Pageable pageable, String keyword) {
        return null;
    }
}
