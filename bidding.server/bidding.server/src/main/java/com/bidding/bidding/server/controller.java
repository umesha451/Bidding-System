package com.bidding.bidding.server;

import com.bidding.bidding.server.model.Item;
import com.bidding.bidding.server.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin("*")
public class controller {

    @Autowired
    private ItemService service;

    @GetMapping
    public List<Item> getItems(){
        return service.getItems();
    }

    @PostMapping
    public void addItem(@RequestBody Item item){
        service.addItem(item);
    }

    @GetMapping("/{id}")
    public Item getItemById(@PathVariable Long id) {
        return service.getItemById(id);
    }

    @PutMapping("/{id}")
    public void updateItem(
            @PathVariable Long id,
            @RequestBody Item item
    ) {
        service.updateItem(id, item);
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Long id) {
        service.deleteItem(id);
    }


}
