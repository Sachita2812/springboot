package com.examly.springapp.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Profile;
import com.examly.springapp.service.ProfileService;


@RestController
@RequestMapping("/api/profiles")
public class ProfileController {
   @Autowired
   ProfileService profileService;

   @PostMapping
    public ResponseEntity<Profile> createProfile(@RequestBody Profile profile){
        Profile savedProfile=profileService.addProfile(profile);
        return new ResponseEntity<>(savedProfile,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Profile>> getAll(){
        List<Profile> savedProfile=profileService.getAllProfiles();
        return new ResponseEntity<>(savedProfile,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Profile>> getById(@PathVariable long id){
        Optional<Profile> savedProfile=profileService.getProfileById(id);
        return new ResponseEntity<>(savedProfile,HttpStatus.OK);
    }

    @PutMapping("/1")
    public ResponseEntity<Profile> update(@RequestBody  Profile profile){
        Profile savedProfile=profileService.updateProfile(profile);
        return new ResponseEntity<>(savedProfile,HttpStatus.OK);
       
    } 

    @GetMapping("/name/{firstName}")
    public ResponseEntity<List<Profile>> getByName(@PathVariable String firstName){
        List<Profile> savedProfile=profileService.getProfileByName(firstName);
        return new ResponseEntity<>(savedProfile,HttpStatus.OK);
    }

    @GetMapping("/search/{firstName}/{address}")
    public ResponseEntity<List<Profile>> getByNameAndAddress(@PathVariable String firstName,@PathVariable String address){
        List<Profile> savedProfile=profileService.getProfilesByNameAndAddress(firstName, address);
        return new ResponseEntity<>(savedProfile,HttpStatus.OK);
    }
    
    
}
