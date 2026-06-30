package com.ijse.aad.tsak.demo.service;

import com.ijse.aad.tsak.demo.dto.ItemDTO;

import java.util.List;

public interface ItemService {

    void saveItem(ItemDTO itemDTO);

    List<ItemDTO> filterItems(String itemName);
}
