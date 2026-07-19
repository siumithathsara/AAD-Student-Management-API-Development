package com.ijse.aadStudentManagement.controller;

import com.ijse.aadStudentManagement.constant.CommonResponse;
import com.ijse.aadStudentManagement.dto.UserDTO;
import com.ijse.aadStudentManagement.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.ijse.aadStudentManagement.constant.ResponseMessage.SUCCESS_MESSAGE;
import static com.ijse.aadStudentManagement.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v3/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping(value = "register", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveUser(@RequestBody UserDTO userDTO) {
        userService.saveUser(userDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }


}
