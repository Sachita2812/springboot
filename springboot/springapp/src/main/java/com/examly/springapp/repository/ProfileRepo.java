package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Profile;

@Repository
public interface ProfileRepo extends JpaRepository<Profile,Long>{
    @Query("SELECT p name FROM Profile p WHERE p.firstName =:firstName")
    List<Profile> findByName(@Param ("firstName")String firstName);

    @Query("SELECT p FROM Profile p WHERE p.firstName =:firstName AND p.address =:address")
    List<Profile> findByNameAndAddress(@Param ("firstName") String firstName,@Param ("address") String address);
    

    
}
