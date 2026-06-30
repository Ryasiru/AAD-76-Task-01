package com.ijse.aad.tsak.demo.controller;

import com.ijse.aad.tsak.demo.constant.CommonResponse;
import com.ijse.aad.tsak.demo.dto.UserDTO;
import com.ijse.aad.tsak.demo.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ijse.aad.tsak.demo.constant.ResponseMessage.SUCCESS_MESSAGE;
import static com.ijse.aad.tsak.demo.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveEmployees(@RequestBody UserDTO userDTO){
        userService.saveEmployee(userDTO);
        return new CommonResponse(OPERATION_SUCCESS,SUCCESS_MESSAGE);
    }

    @GetMapping(value = "/all",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllEmployees(){
        List<UserDTO> allEmployees = userService.getAllEmployees();
        return new CommonResponse(OPERATION_SUCCESS,allEmployees,SUCCESS_MESSAGE);
    }

    @GetMapping(value = "/{userId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getEmployeeDetails(@PathVariable long userId){
        UserDTO employeeDetails = userService.getEmployeeDetails(userId);
        return new CommonResponse(OPERATION_SUCCESS,employeeDetails,SUCCESS_MESSAGE);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateEmployeeDetails(@RequestBody UserDTO userDTO){
        userService.updateEmployeeDetails(userDTO);
        return new CommonResponse(OPERATION_SUCCESS,SUCCESS_MESSAGE);
    }
}
