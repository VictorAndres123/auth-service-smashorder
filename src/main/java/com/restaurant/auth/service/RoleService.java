package com.restaurant.auth.service;

import com.restaurant.auth.entity.Role;

public interface RoleService {
    Role findOrCreateRole(String roleName);
}