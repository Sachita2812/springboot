package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;

@Service
public class ProfileServiceImpl implements ProfileService{
    @Autowired
    ProfileRepo profileRepo;

    
        @Override
        public Profile addProfile(Profile profile){
            return profileRepo.save(profile);
        }
    
        @Override
        public List<Profile> getAllProfiles(){
            return profileRepo.findAll();
        }
    
        @Override
        public Optional<Profile> getProfileById(long id){
            return profileRepo.findById(id);
        }
        
    @Override
    public Profile updateProfile(Profile profile){
        return profileRepo.save(profile);
    }
    
    @Override
    public List<Profile> getProfileByName(String firstName){
        return profileRepo.findByName(firstName);
    }

    @Override
    public List<Profile> getProfilesByNameAndAddress(String firstName,String address){
        return profileRepo.findByNameAndAddress(firstName,address);

        
    }
}
   

