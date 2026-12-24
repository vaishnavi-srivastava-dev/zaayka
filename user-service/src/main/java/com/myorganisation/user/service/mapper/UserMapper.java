package com.myorganisation.user.service.mapper;

import com.myorganisation.user.service.dto.request.UserRequestDto;
import com.myorganisation.user.service.dto.request.UserUpdateRequestDto;
import com.myorganisation.user.service.dto.response.UserResponseDto;
import com.myorganisation.user.service.model.User;

public class UserMapper {

    public static User userRequestDtoToUser(UserRequestDto request){
        return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(request.getPassword())
                .phoneNumber(request.getPhoneNumber())
                .build();
    }

    public static UserResponseDto userToUserResponseDto(User user) {

        return UserResponseDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .profileImageUrl(user.getProfileImageUrl())
                .role(user.getRole())
                .createdAt(user.getCreatedAt())
                .build();
    }

    public static User userUpdateRequestDtoToUser(
            User user, UserUpdateRequestDto request) {

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setProfileImageUrl(request.getProfileImageUrl());

        return user;
    }
}
