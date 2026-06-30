package com.ijse.aad.tsak.demo.service.impl;

import com.ijse.aad.tsak.demo.dto.ItemDTO;
import com.ijse.aad.tsak.demo.entity.Item;
import com.ijse.aad.tsak.demo.repository.ItemRepository;
import com.ijse.aad.tsak.demo.service.ItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    public ItemServiceImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public void saveItem(ItemDTO itemDTO) {

        Item item = new Item();
        item.setItemName(itemDTO.getItemName());
        item.setItemPrice(itemDTO.getItemPrice());

        itemRepository.save(item);

    }

    @Override
    public List<ItemDTO> filterItems(String itemName) {

//        List<ItemDTO> responseList = new ArrayList<>();
//
//        List<Item> itemList = itemRepository.filterItems(itemName);
//
//        for(Item item : itemList){
//
//            ItemDTO dto = new ItemDTO(item.getItemId(),item.getItemName(),
//                    item.getItemPrice());
//
//            responseList.add(dto);
//        }
//
//        return responseList;

        return itemRepository.filterItemsJPQL(itemName);

    }
}
