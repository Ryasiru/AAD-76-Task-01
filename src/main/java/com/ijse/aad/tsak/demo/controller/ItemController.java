package com.ijse.aad.tsak.demo.controller;

import com.ijse.aad.tsak.demo.constant.CommonResponse;
import com.ijse.aad.tsak.demo.dto.ItemDTO;
import com.ijse.aad.tsak.demo.service.ItemService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ijse.aad.tsak.demo.constant.ResponseMessage.SUCCESS_MESSAGE;
import static com.ijse.aad.tsak.demo.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v1/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveItem(@RequestBody ItemDTO itemDTO){
        itemService.saveItem(itemDTO);
        return new CommonResponse(OPERATION_SUCCESS,SUCCESS_MESSAGE);
    }

    @GetMapping(value = "/filter",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse filterItem(
            @RequestParam(value = "itemName",required = false) String itemName){

        List<ItemDTO> itemDTOS = itemService.filterItems(itemName);
        return new CommonResponse(OPERATION_SUCCESS,itemDTOS,SUCCESS_MESSAGE);
    }
}
