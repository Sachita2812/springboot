package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.model.UserRoleMapping;

import com.examly.springapp.repository.UserRoleMappingRepo;
@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService  {
     @Autowired
    UserRoleMappingRepo userRoleMappingRepo;

    @Override
    public UserRoleMapping addUserRoleMapping(UserRoleMapping userRoleMapping){
        return userRoleMappingRepo.save(userRoleMapping);
    }

    @Override
    public List<UserRoleMapping> getAllUserRoleMappings(){
        return userRoleMappingRepo.findAll();
    }
    
    @Override
    public Optional<UserRoleMapping> getUserRoleMappingById(long id){
        return userRoleMappingRepo.findById(id);
    }

    @Override
    public UserRoleMapping updateUserRoleMapping(long id,UserRoleMapping userRoleMapping){
        if(userRoleMappingRepo.existsById(id)){
            UserRoleMapping toupdatUserRoleMapping=userRoleMappingRepo.findById(id).orElse(null);
            toupdatUserRoleMapping.setUser(userRoleMapping.getUser());
            toupdatUserRoleMapping.setRole(userRoleMapping.getRole());
            return toupdatUserRoleMapping;
        }
        return null;
    }
    @Override
    public List<UserRoleMapping> getUserRoleMappingByUserId(long userId){
        return userRoleMappingRepo.findByUser_Id(userId);

    }

    @Override
    public List<UserRoleMapping> getUserRoleMappingByUserIdAndRoleId(long userId,long roleId){
        return userRoleMappingRepo.findByUser_IdAndRole_Id(userId,roleId);
    }

   
}
