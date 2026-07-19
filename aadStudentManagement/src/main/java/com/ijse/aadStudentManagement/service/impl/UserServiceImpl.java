package com.ijse.aadStudentManagement.service.impl;

import com.ijse.aadStudentManagement.dto.UserDTO;
import com.ijse.aadStudentManagement.entity.User;
import com.ijse.aadStudentManagement.repository.UserRepository;
import com.ijse.aadStudentManagement.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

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

    @Override
    public UserDTO getUserDetails(String username, String password) {
        Optional<User> optionalUser = userRepository.findByUsername(username);
        if(optionalUser.isEmpty()){
            throw new RuntimeException("Can't find user " + username);
        }
        User user = optionalUser.get();
        return new UserDTO(user.getId(), user.getUsername(), user.getPassword(), user.getRole());
    }
}
