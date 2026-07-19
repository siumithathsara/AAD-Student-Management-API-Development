package com.ijse.aadStudentManagement.service.impl;

import com.ijse.aadStudentManagement.dto.UserDTO;
import com.ijse.aadStudentManagement.entity.User;
import com.ijse.aadStudentManagement.repository.UserRepository;
import com.ijse.aadStudentManagement.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public void saveUser(UserDTO userDTO) {

        log.info("saveUser");
        try{
            if(userDTO.getUsername() == null){
                throw new RuntimeException("username is null");
            }
            if(userDTO.getPassword() == null){
                throw new RuntimeException("password is null");
            }
            if(userDTO.getRole() == null){
                throw new RuntimeException("role is null");
            }
            User user = new User();
            user.setUsername(userDTO.getUsername());
            user.setPassword(userDTO.getPassword());
            user.setRole(userDTO.getRole());
            userRepository.save(user);
        }catch(Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
}
