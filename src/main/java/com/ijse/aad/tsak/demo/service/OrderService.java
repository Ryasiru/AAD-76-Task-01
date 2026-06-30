package com.ijse.aad.tsak.demo.service;

import com.ijse.aad.tsak.demo.dto.FilterOrderDTO;
import com.ijse.aad.tsak.demo.dto.PlaceOrderDTO;

import java.util.List;

public interface OrderService {

    void placeOrder(PlaceOrderDTO placeOrderDTO);

    List<FilterOrderDTO> filterOrders(String customerName);
}
