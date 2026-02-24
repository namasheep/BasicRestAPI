package com.nam.restapi.service;

import com.nam.restapi.domain.Item;
import com.nam.restapi.repository.ItemRepository;
import jakarta.transaction.Transactional;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ItemService {

    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public Item createItem(String name, int quantity) {
        Item i = new Item(name, quantity);
        return repository.save(i);
    }

    public Optional<Item> getItem(UUID id) {
        return repository.findById(id);
    }

    public Optional<Item> replaceItem(UUID id, String name, int quantity) {
        return repository
            .findById(id)
            .map(existing -> {
                existing.setName(name);
                existing.setQuantity(quantity);
                return repository.save(existing);
            });
    }

    public Optional<Item> patchItem(UUID id, String name, Integer quantity) {
        return repository
            .findById(id)
            .map(item -> {
                if (name != null) item.setName(name);
                if (quantity != null) item.setQuantity(quantity);
                return repository.save(item);
            });
    }
}
