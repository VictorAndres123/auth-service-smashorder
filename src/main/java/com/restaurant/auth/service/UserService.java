package com.restaurant.auth.service;

import com.restaurant.auth.dto.LoginDTO;
import com.restaurant.auth.dto.UserDTO;
import com.restaurant.auth.dto.JWTAuthResponseDTO;

public interface UserService {
    UserDTO register(UserDTO userDTO);
    JWTAuthResponseDTO login(LoginDTO loginDTO);
}