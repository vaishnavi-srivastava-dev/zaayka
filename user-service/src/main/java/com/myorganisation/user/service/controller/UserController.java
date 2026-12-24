package com.myorganisation.user.service.controller;

import com.myorganisation.user.service.dto.request.UserRequestDto;
import com.myorganisation.user.service.dto.request.UserUpdateRequestDto;
import com.myorganisation.user.service.dto.response.GenericResponseDto;
import com.myorganisation.user.service.dto.response.UserResponseDto;
import com.myorganisation.user.service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(@Valid @RequestBody UserRequestDto request) {
        return new ResponseEntity<>(userService.registerUser(request), HttpStatusCode.valueOf(201));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        return new ResponseEntity<>(userService.getUserById(id), HttpStatusCode.valueOf(200));
    }

    @GetMapping("/getByEmail")
    public ResponseEntity<UserResponseDto> getUserByEmail(@RequestBody UserRequestDto request) {
        return new ResponseEntity<>(userService.getUserByEmail(request.getEmail()), HttpStatusCode.valueOf(200));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id, @RequestBody UserUpdateRequestDto request) {
        return new ResponseEntity<>(userService.updateUser(id, request), HttpStatusCode.valueOf(200));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<GenericResponseDto> deleteUser(@PathVariable Long id) {
        return new ResponseEntity<>(userService.deleteUser(id), HttpStatusCode.valueOf(200));
    }
}
