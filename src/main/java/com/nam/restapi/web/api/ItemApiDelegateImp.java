package com.nam.restapi.web.api;

import com.nam.restapi.domain.Item;
import com.nam.restapi.repository.ItemRepository;
import com.nam.restapi.service.ItemService;
import com.nam.restapi.service.api.dto.ItemPatchRequest;
import com.nam.restapi.service.api.dto.ItemRequest;
import com.nam.restapi.service.api.dto.ItemResponse;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ItemApiDelegateImp implements ItemApiDelegate {

    private final ItemService itemService;

    public ItemApiDelegateImp(ItemService itemService) {
        this.itemService = itemService;
    }

    @Override
    public ResponseEntity<ItemResponse> itemPost(ItemRequest itemRequest) {
        Item saved = itemService.createItem(itemRequest.getName(), itemRequest.getQuantity());
        ItemResponse resp = new ItemResponse();
        resp.setId(saved.getId());
        resp.setName(saved.getName());
        resp.setQuantity(saved.getQuantity());
        return new ResponseEntity<ItemResponse>(resp, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ItemResponse> itemIdGet(UUID id) {
        return itemService
            .getItem(id)
            .map(item -> {
                ItemResponse resp = new ItemResponse();
                resp.setId(item.getId());
                resp.setName(item.getName());
                resp.setQuantity(item.getQuantity());
                return ResponseEntity.ok(resp);
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<ItemResponse> itemIdPatch(UUID id, ItemPatchRequest itemPatchRequest) {
        return itemService
            .patchItem(id, itemPatchRequest.getName(), itemPatchRequest.getQuantity())
            .map(item -> {
                ItemResponse resp = new ItemResponse(item.getId(), item.getName(), item.getQuantity());
                return ResponseEntity.ok(resp);
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<ItemResponse> itemIdPut(UUID id, ItemRequest itemRequest) {
        return itemService
            .replaceItem(id, itemRequest.getName(), itemRequest.getQuantity())
            .map(item -> {
                ItemResponse resp = new ItemResponse(id, item.getName(), item.getQuantity());
                return ResponseEntity.ok(resp);
            })
            .orElse(ResponseEntity.notFound().build());
    }
}
