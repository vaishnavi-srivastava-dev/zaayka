package com.myorganisation.user.service.service;

import com.myorganisation.user.service.dto.request.UserRequestDto;
import com.myorganisation.user.service.dto.request.UserUpdateRequestDto;
import com.myorganisation.user.service.dto.response.GenericResponseDto;
import com.myorganisation.user.service.dto.response.UserResponseDto;
import com.myorganisation.user.service.model.User;

public interface UserService {

    UserResponseDto registerUser(UserRequestDto user);

    UserResponseDto getUserByEmail(String email);

    UserResponseDto getUserById(Long id);

    UserResponseDto updateUser(Long id, UserUpdateRequestDto request);

    GenericResponseDto deleteUser(Long id);

}