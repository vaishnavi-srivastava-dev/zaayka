package com.myorganisation.user.service.dto.response;

import com.myorganisation.user.service.enums.Role;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
//@Builder simplifies setting a value, instead of user.set();
@Builder
public class UserResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String profileImageUrl;
    private Role role;
    private LocalDateTime createdAt;
}
