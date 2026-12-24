package com.myorganisation.user.service.service;

import com.myorganisation.user.service.dto.request.UserRequestDto;
import com.myorganisation.user.service.dto.request.UserUpdateRequestDto;
import com.myorganisation.user.service.dto.response.GenericResponseDto;
import com.myorganisation.user.service.dto.response.UserResponseDto;
import com.myorganisation.user.service.enums.Role;
import com.myorganisation.user.service.exception.UserAlreadyExistsException;
import com.myorganisation.user.service.exception.UserNotFoundException;
import com.myorganisation.user.service.mapper.UserMapper;
import com.myorganisation.user.service.model.User;
import com.myorganisation.user.service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDto registerUser(UserRequestDto request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already registered");

        }

        User user = UserMapper.userRequestDtoToUser(request);

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        user.setRole(Role.USER);

        User savedUser = userRepository.save(user);

        return UserMapper.userToUserResponseDto(savedUser);
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " +email));

        return UserMapper.userToUserResponseDto(user);
    }

    @Override
    public UserResponseDto getUserById(Long id) {
       User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with Id: " + id));
        return UserMapper.userToUserResponseDto(user);
    }

    @Override
    public UserResponseDto updateUser(Long id, UserUpdateRequestDto request) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with ID: " + id));

        UserMapper.userUpdateRequestDtoToUser(user, request);

        User updatedUser = userRepository.save(user);

        return UserMapper.userToUserResponseDto(updatedUser);
    }

    @Override
    public GenericResponseDto deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with ID: " + id));

        userRepository.delete(user);

        GenericResponseDto response = new GenericResponseDto();
        response.setSuccess(true);
        response.setMessage("User deleted successfully");

        return response;
    }
}
