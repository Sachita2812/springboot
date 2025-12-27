package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {
    
    @Autowired
    UserRoleMappingService userRoleMappingService;

    @PostMapping
    public ResponseEntity<UserRoleMapping> createRole(@RequestBody UserRoleMapping userRoleMapping){
        UserRoleMapping savedObject=userRoleMappingService.addUserRoleMapping(userRoleMapping);
        return new ResponseEntity<>(savedObject,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAllUserRoleMappings(){
        List<UserRoleMapping> savedObject=userRoleMappingService.getAllUserRoleMappings();
        return new ResponseEntity<>(savedObject, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<UserRoleMapping>> getUserRoleMappingById(@PathVariable long id){
        Optional<UserRoleMapping> savedObject=userRoleMappingService.getUserRoleMappingById(id);
        return new ResponseEntity<>(savedObject,HttpStatus.OK);
    }

   @PutMapping("/{id}")
   public ResponseEntity<UserRoleMapping> updateUserRoleMapping(@PathVariable long id,@RequestBody UserRoleMapping userRoleMapping){
        UserRoleMapping savedObject=userRoleMappingService.updateUserRoleMapping(id,userRoleMapping);
        return new ResponseEntity<>(savedObject,HttpStatus.OK);
    
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUserId(@PathVariable long userId){
        List<UserRoleMapping> savedObject=userRoleMappingService.getUserRoleMappingByUserId(userId);
        if(savedObject==null||savedObject.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(savedObject,HttpStatus.OK);

    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<List<UserRoleMapping>> getUserRoleMappingById(@PathVariable long userId,@PathVariable long roleId){
        List<UserRoleMapping> savedObject=userRoleMappingService.getUserRoleMappingByUserIdAndRoleId(userId,roleId);
        return new ResponseEntity<>(savedObject,HttpStatus.OK);
    }

   
}


