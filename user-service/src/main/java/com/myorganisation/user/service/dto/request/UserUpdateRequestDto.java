package com.myorganisation.user.service.dto.request;

import lombok.Data;

@Data
public class UserUpdateRequestDto {

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String profileImageUrl;
}
