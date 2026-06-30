package com.ijse.aad.tsak.demo.service;

import com.ijse.aad.tsak.demo.dto.UserDTO;

import java.util.List;

public interface UserService {

    void saveEmployee(UserDTO userDTO);

    List<UserDTO> getAllEmployees();

    UserDTO getEmployeeDetails(long userId);

    void updateEmployeeDetails(UserDTO userDTO);
}
