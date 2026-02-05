package com.example.demo.service;

import com.example.demo.model.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ItemService {

    private final List<Item> items = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public Item addItem(Item item) {
        item.setId(counter.incrementAndGet());
        items.add(item);
        return item;
    }

    public Item getItem(Long id) {
        return items.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new com.example.demo.exception.ItemNotFoundException("Item not found with id: " + id));
    }

    public List<Item> getAllItems() {
        return new ArrayList<>(items);
    }

    public Item updateItem(Long id, Item updatedItem) {
        Item existingItem = getItem(id); // Will throw exception if not found
        
        existingItem.setName(updatedItem.getName());
        existingItem.setDescription(updatedItem.getDescription());
        existingItem.setPrice(updatedItem.getPrice());
        return existingItem;
    }

    public void deleteItem(Long id) {
        Item item = getItem(id); // Will throw exception if not found
        items.remove(item);
    }
}
