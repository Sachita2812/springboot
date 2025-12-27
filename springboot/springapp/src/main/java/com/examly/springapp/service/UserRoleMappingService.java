package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.model.UserRoleMapping;

public interface UserRoleMappingService {

    public UserRoleMapping addUserRoleMapping(UserRoleMapping userRoleMapping);

    public List<UserRoleMapping> getAllUserRoleMappings();
    
    public Optional<UserRoleMapping> getUserRoleMappingById(long id);

    public UserRoleMapping updateUserRoleMapping(long id,UserRoleMapping userRoleMapping);

    public List<UserRoleMapping> getUserRoleMappingByUserId(long userId);

    public List<UserRoleMapping> getUserRoleMappingByUserIdAndRoleId(long uderId,long roleId);
}
