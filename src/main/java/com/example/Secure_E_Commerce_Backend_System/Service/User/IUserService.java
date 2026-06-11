package com.example.Secure_E_Commerce_Backend_System.Service.User;

import com.example.Secure_E_Commerce_Backend_System.DTO.UserDto;
import com.example.Secure_E_Commerce_Backend_System.Request.CreateUserRequest;
import com.example.Secure_E_Commerce_Backend_System.Request.UserUpdateRequest;
import com.example.Secure_E_Commerce_Backend_System.Model.User;

public interface IUserService {

    User getUserById(Long userId);
    User createUser(CreateUserRequest request);

    User updateUser(UserUpdateRequest request, Long userId);

    void deleteUser(Long userId);

    UserDto convertToDto(User user);

    User getAuthenticatedUser();
}
