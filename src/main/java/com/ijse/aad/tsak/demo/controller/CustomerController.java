package com.ijse.aad.tsak.demo.controller;

import com.ijse.aad.tsak.demo.constant.CommonResponse;
import com.ijse.aad.tsak.demo.dto.CustomerDTO;
import com.ijse.aad.tsak.demo.dto.FilterOrderDTO;
import com.ijse.aad.tsak.demo.service.CustomerService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ijse.aad.tsak.demo.constant.ResponseMessage.SUCCESS_MESSAGE;
import static com.ijse.aad.tsak.demo.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveCustomer(@RequestBody CustomerDTO customerDTO){
        customerService.saveCustomer(customerDTO);
        return new CommonResponse(OPERATION_SUCCESS,SUCCESS_MESSAGE);
    }

    @GetMapping(value = "/all",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllCustomers(){
        List<CustomerDTO> allCustomers = customerService.getAllCustomers();
        return new CommonResponse(OPERATION_SUCCESS,allCustomers,SUCCESS_MESSAGE);

    }

    @GetMapping(value = "/{customerId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getCustomersDetails(@PathVariable long customerId){
        CustomerDTO customerDetails = customerService.getCustomerDetails(customerId);
        return new CommonResponse(OPERATION_SUCCESS,customerDetails,SUCCESS_MESSAGE);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateCustomer(@RequestBody CustomerDTO customerDTO){
        customerService.updateCustomerDetails(customerDTO);
        return new CommonResponse(OPERATION_SUCCESS,SUCCESS_MESSAGE);
    }

    @GetMapping(value = "/{customerId}/orders",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getCustomerOrders(@PathVariable long customerId){
        List<FilterOrderDTO> customerOrders = customerService.getCustomerOrders(customerId);
        return new CommonResponse(OPERATION_SUCCESS,customerOrders,SUCCESS_MESSAGE);
    }

}
