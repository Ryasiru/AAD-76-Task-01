package com.ijse.aad.tsak.demo.service.impl;

import com.ijse.aad.tsak.demo.dto.CustomerDTO;
import com.ijse.aad.tsak.demo.dto.FilterOrderDTO;
import com.ijse.aad.tsak.demo.dto.ItemDTO;
import com.ijse.aad.tsak.demo.entity.Customer;
import com.ijse.aad.tsak.demo.entity.Item;
import com.ijse.aad.tsak.demo.entity.Order;
import com.ijse.aad.tsak.demo.entity.OrderItem;
import com.ijse.aad.tsak.demo.repository.CustomerRepository;
import com.ijse.aad.tsak.demo.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void saveCustomer(CustomerDTO customerDTO) {

        Customer customer = new Customer();
        customer.setCustomerName(customerDTO.getCustomerName());

        customerRepository.save(customer);

    }

    @Override
    public List<CustomerDTO> getAllCustomers() {

        List<CustomerDTO> responseList = new ArrayList<>();

        List<Customer> customerList = customerRepository.findAll();

        for(Customer customer : customerList){

            CustomerDTO dto = new CustomerDTO(customer.getCustomerId(),
                    customer.getCustomerName());

            responseList.add(dto);
        }

        return responseList;
    }

    @Override
    public CustomerDTO getCustomerDetails(long customerId) {

        Optional<Customer> optionalCustomer = customerRepository.findById(customerId);
        if(optionalCustomer.isEmpty())
            throw new RuntimeException("Sorry, related customer is not found.");

        Customer customer = optionalCustomer.get();

        return new CustomerDTO(customer.getCustomerId(),customer.getCustomerName());


    }

    @Override
    public void updateCustomerDetails(CustomerDTO customerDTO) {

        Optional<Customer> optionalCustomer = customerRepository.findById(customerDTO.getCustomerId());
        if(optionalCustomer.isEmpty())
            throw new RuntimeException("Sorry, related customer is not found.");

        Customer customer = optionalCustomer.get();
        customer.setCustomerName(customerDTO.getCustomerName());

        customerRepository.save(customer);

    }

    @Override
    public List<FilterOrderDTO> getCustomerOrders(long customerId) {

        log.info("Execute method getCustomerOrders ");
        try{

            Optional<Customer> optionalCustomer = customerRepository.findById(customerId);
            if(optionalCustomer.isEmpty())
                throw new RuntimeException("Sorry, related customer is not found");

            Customer customer = optionalCustomer.get();

            List<FilterOrderDTO> responseList = new ArrayList<>();

            List<Order> orderList = customer.getOrderList();

            for(Order order : orderList){
                FilterOrderDTO dto = new FilterOrderDTO();
                dto.setOrderId(order.getOrderId());

                List<ItemDTO> itemDTOList = new ArrayList<>();

                List<OrderItem> orderItemList = order.getOrderItemList();

                for(OrderItem orderItem : orderItemList){
                    Item item = orderItem.getItem();

                    ItemDTO itemDTO = new ItemDTO();
                    itemDTO.setItemId(item.getItemId());
                    itemDTO.setItemName(item.getItemName());
                    itemDTO.setItemPrice(item.getItemPrice());

                    itemDTOList.add(itemDTO);
                }

                dto.setItemList(itemDTOList);

                responseList.add(dto);
            }

            return responseList;

        }catch (Exception e){
            log.error("Error in method getCustomerOrders");
            throw e;
        }
    }
}
