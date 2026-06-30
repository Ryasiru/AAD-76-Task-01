package com.ijse.aad.tsak.demo.controller;

import com.ijse.aad.tsak.demo.constant.CommonResponse;
import com.ijse.aad.tsak.demo.dto.FilterOrderDTO;
import com.ijse.aad.tsak.demo.dto.PlaceOrderDTO;
import com.ijse.aad.tsak.demo.service.OrderService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ijse.aad.tsak.demo.constant.ResponseMessage.SUCCESS_MESSAGE;
import static com.ijse.aad.tsak.demo.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse placeOrder(@RequestBody PlaceOrderDTO placeOrderDTO){
        orderService.placeOrder(placeOrderDTO);
        return new CommonResponse(OPERATION_SUCCESS,SUCCESS_MESSAGE);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse filterOrder(
            @RequestParam(value = "customerName",required = false) String customerName){

        List<FilterOrderDTO> filterOrderDTOS = orderService.filterOrders(customerName);
        return new CommonResponse(OPERATION_SUCCESS,filterOrderDTOS,SUCCESS_MESSAGE);
    }
}
