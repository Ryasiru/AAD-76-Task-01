package com.ijse.aad.tsak.demo.dto;

import com.ijse.aad.tsak.demo.enumaration.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    private long userId;
    private String name;
    private UserRole role;
}
