package com.sarthak.projects.airBnbApp.service;

import com.sarthak.projects.airBnbApp.dto.ProfileUpdateRequestDto;
import com.sarthak.projects.airBnbApp.dto.UserDto;
import com.sarthak.projects.airBnbApp.entity.User;

public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();
}
