package com.shree.airlines.service;

import com.shree.airlines.entity.Role;
import java.util.List;
import java.util.Optional;

public interface RoleService {
    // Save or create a role
    Role saveRole(Role role);

    // Find a role by ID
    Optional<Role> getRoleById(Long roleId);

    // Find a role by name
    Optional<Role> getRoleByName(String roleName);

    // Get all roles
    List<Role> getAllRoles();

    // Delete a role by ID
    void deleteRoleById(Long roleId);
}
