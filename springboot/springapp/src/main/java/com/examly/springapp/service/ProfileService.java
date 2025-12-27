package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;




import com.examly.springapp.model.Profile;


public interface ProfileService {

    public Profile addProfile(Profile profile);

    public List<Profile> getAllProfiles();

    public Optional<Profile> getProfileById(long id);

    public Profile updateProfile(Profile profile);

    public List<Profile> getProfileByName(String firstName);

    public List<Profile> getProfilesByNameAndAddress(String firstName,String address);


}
