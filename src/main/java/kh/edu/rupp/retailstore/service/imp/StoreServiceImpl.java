package kh.edu.rupp.retailstore.service.imp;

import kh.edu.rupp.retailstore.domain.Store;
import kh.edu.rupp.retailstore.dto.store.StoreCreateRequest;
import kh.edu.rupp.retailstore.dto.store.StoreResponse;
import kh.edu.rupp.retailstore.dto.store.UpdateStoreRequest;
import kh.edu.rupp.retailstore.mapper.StoreMapper;
import kh.edu.rupp.retailstore.repository.StoreRepository;
import kh.edu.rupp.retailstore.service.serviceInterface.StoreService;
import kh.edu.rupp.retailstore.util.GenerateSlugWithName;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class StoreServiceImpl implements StoreService {
    private final StoreRepository storeRepository;
    private final StoreMapper storeMapper;
    @Override
    public StoreResponse createStore(StoreCreateRequest storeCreateRequest) {
        log.info("createStore {}", storeCreateRequest);
        if (storeRepository.existsByPhoneAndIsDeletedFalse(storeCreateRequest.phone())){
         throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists");
        }
        Store store = storeMapper.toStore(storeCreateRequest);
        store.setSlug(GenerateSlugWithName.generateSlug(storeCreateRequest.storeName()));
        int storeId;
        do {
            storeId = new Random().nextInt(10000);
        }while (storeRepository.existsByStoreIdAndIsDeletedIsFalse(storeId));
        store.setStoreId(storeId);
        String storeUuid;
        do {
            storeUuid = UUID.randomUUID().toString();
        }while (storeRepository.existsByUuidAndIsDeletedFalse(storeUuid));
        store.setUuid(storeUuid);
        store.setIsDeleted(false);
        Store savedStore = storeRepository.save(store);
        return storeMapper.fromStore(savedStore);
    }

    @Override
    public StoreResponse findStoreById(int id) {
        if (!storeRepository.existsByStoreIdAndIsDeletedIsFalse(id)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Store don't exists with id " + id);
        }
        Store store = storeRepository.findByStoreIdAndIsDeletedIsFalse(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Store not found"));
        return storeMapper.fromStore(store);
    }

    @Override
    public StoreResponse findStoreByUuid(String uuid) {
        if (!storeRepository.existsByUuidAndIsDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.CONFLICT,  "Store don't exists with uuid " + uuid);
        }
        Store store = storeRepository.findByUuidAndIsDeletedIsFalse(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Store not found"));
        return storeMapper.fromStore(store);
    }

    @Override
    public StoreResponse UpdateStoreByUuid(String uuid, UpdateStoreRequest updateStoreRequest) {
        if (!storeRepository.existsByUuidAndIsDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.CONFLICT,  "Store don't exists with uuid " + uuid);
        }
        Store store = storeRepository.findByUuidAndIsDeletedIsFalse(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Store not found"));
        storeMapper.updateStore(store, updateStoreRequest);
        storeRepository.save(store);
        return storeMapper.fromStore(store);
    }

    @Override
    public List<StoreResponse> findAllStores() {
        List<Store> stores = storeRepository.findAllByIsDeletedIsFalse();
        if (stores.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Store not found");        }
        return stores.stream().map(storeMapper::fromStore).collect(Collectors.toList());
    }

    @Override
    public List<StoreResponse> findAllStoresBySlug(String slug) {
        List<Store> stores = storeRepository.findBySlugContainingAndIsDeletedIsFalse(slug);
        if (stores.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Store not found");
        }
        return stores.stream().map(storeMapper::fromStore).collect(Collectors.toList());
    }

    @Override
    public void deleteStoreById(String uuid) {
        if (!storeRepository.existsByUuidAndIsDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Store don't exists with uuid " + uuid);
        }
        Store store = storeRepository.findByUuidAndIsDeletedIsFalse(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Store not found"));
        store.setIsDeleted(true);
        storeRepository.save(store);
    }
}
