package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Role;
import com.examly.springapp.service.RoleService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    @Autowired
    RoleService roleService;
    @PostMapping
    public ResponseEntity<Role> createRole(@RequestBody Role role){
        Role savedRole=roleService.addRole(role);
        if(savedRole==null){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(savedRole,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles(){
        List<Role> savedRole=roleService.getAllRoles();
        return new ResponseEntity<>(savedRole,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Role>> getById(@PathVariable long id){
        Optional<Role> savedRole=roleService.getRoleById(id);
        return ResponseEntity.status(HttpStatus.OK).body(savedRole);
        
    }

    @PutMapping("/1")
    public ResponseEntity<Role> updateRole(@RequestBody Role role){
        Role savedRole=roleService.updateRole(role);
        return new ResponseEntity<>(savedRole,HttpStatus.OK);
    }  

    @DeleteMapping("/{id}")
    public ResponseEntity<Role> deleteRole(@PathVariable long id){
        roleService.deleteRole(id);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Role>> getAllRoles(@PathVariable int pageNumber,@PathVariable int pageSize){
        Page<Role> savedRole=roleService.getRoles(pageNumber, pageSize);
        return new ResponseEntity<>(savedRole,HttpStatus.OK);
    }
}
