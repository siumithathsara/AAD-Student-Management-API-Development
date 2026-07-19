package com.ijse.aadStudentManagement.controller;

import com.ijse.aadStudentManagement.constant.CommonResponse;
import com.ijse.aadStudentManagement.dto.AuthDTO;
import com.ijse.aadStudentManagement.dto.UserDTO;
import com.ijse.aadStudentManagement.security.JwtUtil;
import com.ijse.aadStudentManagement.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "v3/test")
public class LoginController {
    private final UserService userService;
    private final JwtUtil jwtUtil;

    public LoginController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping(value = "/login",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse authLogin(@RequestBody AuthDTO authDTO){
        UserDTO userDetails = userService.getUserDetails(authDTO.getUserName(), authDTO.getPassword());
        System.out.println("API called here");
        String token = jwtUtil.generateToken(userDetails);
        return new CommonResponse(0,token,"JWT Token");
    }
}
