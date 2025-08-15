package kh.edu.rupp.retailstore.mapper;

import kh.edu.rupp.retailstore.domain.Store;
import kh.edu.rupp.retailstore.dto.staff.StaffResponse;
import kh.edu.rupp.retailstore.dto.store.StoreCreateRequest;
import kh.edu.rupp.retailstore.dto.store.StoreResponse;
import kh.edu.rupp.retailstore.dto.store.UpdateStoreRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StoreMapper {

    Store toStore(StoreCreateRequest storeCreateRequest);
    StoreResponse fromStore(Store store);
    void updateStore(@MappingTarget Store store, UpdateStoreRequest updateStoreRequest);
}
