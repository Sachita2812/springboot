package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;

@Service
public class RoleServiceImpl implements RoleService {
       @Autowired
    RoleRepo roleRepo;

    @Override
    public Role addRole(Role role){
        return roleRepo.save(role);
    }

    @Override
    public List<Role> getAllRoles(){
        return roleRepo.findAll();
    }

    @Override
    public Optional<Role> getRoleById(long id){
        return roleRepo.findById(id);
    }

    @Override
    public Role updateRole(Role role){
        return roleRepo.save(role);
    }

    @Override
    public void deleteRole(long id){
        roleRepo.deleteById(id);
    } 

    @Override
    public Page<Role> getRoles(int pageNumber,int pageSize){
        Pageable pageable=PageRequest.of(pageNumber,pageSize);
        return roleRepo.findAll(pageable);
    }
}
