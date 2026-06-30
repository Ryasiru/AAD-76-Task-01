package com.ijse.aad.tsak.demo.repository;

import com.ijse.aad.tsak.demo.dto.ItemDTO;
import com.ijse.aad.tsak.demo.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item,Long> {

    @Query(value = "SELECT * FROM item WHERE (item_name LIKE %?1%)",nativeQuery = true)
    List<Item> filterItems(String itemName);

    @Query(value = "SELECT new com.ijse.aad.tsak.demo.dto.ItemDTO(i.itemId," +
            "i.itemName,i.itemPrice) " +
            "FROM Item i WHERE (i.itemName LIKE %?1%)")
    List<ItemDTO> filterItemsJPQL(String itemName);


}
