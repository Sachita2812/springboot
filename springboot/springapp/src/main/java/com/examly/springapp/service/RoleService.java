package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Role;

public interface RoleService {

    public Role addRole(Role role);

    public List<Role> getAllRoles();

    public Optional<Role> getRoleById(long id);

    public Role updateRole(Role role);

    public void deleteRole(long id);
    
    public Page<Role> getRoles(int pageNumber,int pageSize);
}
