package com.ijse.aad.tsak.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FilterOrderDTO {

    private long orderId;
    private String customerName;
    List<ItemDTO> itemList;
}
