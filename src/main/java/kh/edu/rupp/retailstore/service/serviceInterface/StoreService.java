package kh.edu.rupp.retailstore.service.serviceInterface;

import kh.edu.rupp.retailstore.domain.Store;
import kh.edu.rupp.retailstore.dto.store.StoreCreateRequest;
import kh.edu.rupp.retailstore.dto.store.StoreResponse;
import kh.edu.rupp.retailstore.dto.store.UpdateStoreRequest;

import java.util.List;

public interface StoreService {
    StoreResponse createStore(StoreCreateRequest storeCreateRequest);
    StoreResponse findStoreById(int id);
    StoreResponse findStoreByUuid(String uuid);
    StoreResponse UpdateStoreByUuid(String uuid, UpdateStoreRequest updateStoreRequest);
    List<StoreResponse> findAllStores();
    List<StoreResponse> findAllStoresBySlug(String slug);
    void deleteStoreById(String uuid);

}
