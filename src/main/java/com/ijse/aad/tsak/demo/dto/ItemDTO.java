package com.ijse.aad.tsak.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemDTO {

    private long itemId;
    private String itemName;
    private double itemPrice;
}
