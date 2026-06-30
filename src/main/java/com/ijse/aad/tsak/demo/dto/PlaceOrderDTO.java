package com.ijse.aad.tsak.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlaceOrderDTO {

    private long customerId;
    private double total;
    private List<Long> itemIdList;

}
