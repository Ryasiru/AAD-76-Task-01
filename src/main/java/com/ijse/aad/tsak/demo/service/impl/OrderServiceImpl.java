package com.ijse.aad.tsak.demo.service.impl;

import com.ijse.aad.tsak.demo.dto.FilterOrderDTO;
import com.ijse.aad.tsak.demo.dto.ItemDTO;
import com.ijse.aad.tsak.demo.dto.PlaceOrderDTO;
import com.ijse.aad.tsak.demo.entity.Customer;
import com.ijse.aad.tsak.demo.entity.Item;
import com.ijse.aad.tsak.demo.entity.Order;
import com.ijse.aad.tsak.demo.entity.OrderItem;
import com.ijse.aad.tsak.demo.repository.CustomerRepository;
import com.ijse.aad.tsak.demo.repository.ItemRepository;
import com.ijse.aad.tsak.demo.repository.OrderItemRepository;
import com.ijse.aad.tsak.demo.repository.OrderRepository;
import com.ijse.aad.tsak.demo.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ItemRepository itemRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderServiceImpl(OrderRepository orderRepository, CustomerRepository customerRepository, ItemRepository itemRepository, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.itemRepository = itemRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public void placeOrder(PlaceOrderDTO placeOrderDTO) {
        log.info("Execute method placeOrder");
        try{

            Order order = new Order();
            order.setTotal(placeOrderDTO.getTotal());

            Optional<Customer> optionalCustomer = customerRepository.findById(placeOrderDTO.getCustomerId());
            if(optionalCustomer.isEmpty())
                throw new RuntimeException("Sorry, related customer is not found.");

            Customer customer = optionalCustomer.get();
            order.setCustomer(customer);

            Order savedOrder = orderRepository.save(order);

            for(Long itemId : placeOrderDTO.getItemIdList()){

                Optional<Item> optionalItem = itemRepository.findById(itemId);
                if(optionalItem.isEmpty())
                    throw new RuntimeException("Sorry, related item is not found.");

                Item item = optionalItem.get();

                OrderItem orderItem = new OrderItem();

                orderItem.setOrder(savedOrder);
                orderItem.setItem(item);

                orderItemRepository.save(orderItem);

            }

        }catch (Exception e){
            log.error("Error in method placeOrder : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public List<FilterOrderDTO> filterOrders(String customerName) {
        log.info("Execute method filterOrders");
        try{

            List<FilterOrderDTO> responseList = new ArrayList<>();

            List<Order> orderList = orderRepository.filterOrders(customerName);

            for(Order order : orderList){

                FilterOrderDTO dto = new FilterOrderDTO();

                dto.setOrderId(order.getOrderId());
                dto.setCustomerName(order.getCustomer().getCustomerName());

                List<ItemDTO> itemDTOList = new ArrayList<>();

                List<OrderItem> orderItemList = order.getOrderItemList();

                for(OrderItem orderItem : orderItemList){

                    Item item = orderItem.getItem();

                    ItemDTO itemDTO = new ItemDTO();
                    itemDTO.setItemId(item.getItemId());
                    itemDTO.setItemName(item.getItemName());

                    itemDTOList.add(itemDTO);

                }

                dto.setItemList(itemDTOList);

                responseList.add(dto);
            }

            return responseList;

        }catch (Exception e){
            log.error("Error in method filterOrders : "+e.getMessage());
            throw e;
        }
    }
}
