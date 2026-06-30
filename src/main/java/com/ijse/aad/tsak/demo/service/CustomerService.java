package com.ijse.aad.tsak.demo.service;

import com.ijse.aad.tsak.demo.dto.CustomerDTO;
import com.ijse.aad.tsak.demo.dto.FilterOrderDTO;

import java.util.List;

public interface CustomerService {

    void saveCustomer(CustomerDTO customerDTO);

    List<CustomerDTO> getAllCustomers();

    CustomerDTO getCustomerDetails(long customerId);

    void updateCustomerDetails(CustomerDTO customerDTO);

    List<FilterOrderDTO> getCustomerOrders(long customerId);
}
