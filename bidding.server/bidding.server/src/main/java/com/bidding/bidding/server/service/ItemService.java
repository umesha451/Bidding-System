package com.bidding.bidding.server.service;

import com.bidding.bidding.server.model.Item;
import com.bidding.bidding.server.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    @Autowired
    private ItemRepository repository;

    public List<Item> getItems(){
        return repository.getAllItems();
    }

    public void addItem(Item item){
        repository.createItem(item);
    }
    public Item getItemById(Long id) {
        return repository.getItemById(id);
    }
    public int updateItem(Long id, Item item){
        return repository.updateItem( id,  item);
    }
    public int deleteItem(Long id){
        return repository.deleteItem(id);
    }

}
