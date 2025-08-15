package kh.edu.rupp.retailstore.controller;

import kh.edu.rupp.retailstore.dto.store.StoreCreateRequest;
import kh.edu.rupp.retailstore.dto.store.StoreResponse;
import kh.edu.rupp.retailstore.dto.store.UpdateStoreRequest;
import kh.edu.rupp.retailstore.service.serviceInterface.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/stores")
@RequiredArgsConstructor
public class StoreController {
    private final StoreService storeService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    StoreResponse createStore(@RequestBody StoreCreateRequest storeCreateRequest){
        return storeService.createStore(storeCreateRequest);
    }
    @GetMapping("/id/{id}")
    StoreResponse findStoreById(@PathVariable int id){
        return storeService.findStoreById(id);
    }

    @GetMapping("/uuid/{uuid}")
    StoreResponse findStoreByUuid(@PathVariable String uuid){
        return storeService.findStoreByUuid(uuid);
    }

    @PatchMapping("/{uuid}")
    StoreResponse UpdateStoreByUuid(@PathVariable String uuid, @RequestBody UpdateStoreRequest updateStoreRequest){
        return storeService.UpdateStoreByUuid(uuid, updateStoreRequest);
    }

    @GetMapping
    List<StoreResponse> findAllStores(){
        return storeService.findAllStores();
    }
    @GetMapping("/slug")
    List<StoreResponse> findAllStoresBySlug(@RequestParam String slug){
        return storeService.findAllStoresBySlug(slug);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{uuid}")
    void deleteStoreById(@PathVariable String uuid){
        storeService.deleteStoreById(uuid);
    }
}
