package com.ijse.aadStudentManagement.service;

import com.ijse.aadStudentManagement.dto.UserDTO;

public interface UserService {
    void saveUser (UserDTO userDTO);
    UserDTO getUserDetails(String username, String password);
}
