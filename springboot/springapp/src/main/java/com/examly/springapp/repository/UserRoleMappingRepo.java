package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.examly.springapp.model.UserRoleMapping;

@Repository
public interface UserRoleMappingRepo extends JpaRepository<UserRoleMapping,Long> {
    @Query("SELECT u FROM UserRoleMapping u WHERE u.user.id=:userId")
    List<UserRoleMapping> findByUser_Id(@Param ("userId") long userId);

    @Query("SELECT u FROM UserRoleMapping u WHERE u.user.id=:userId AND u.role.id=:roleId ")
    

    

    List<UserRoleMapping> findByUser_IdAndRole_Id(@Param ("userId")long userId,@Param ("roleId") long roleId);
}
