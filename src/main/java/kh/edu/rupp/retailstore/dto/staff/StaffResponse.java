package kh.edu.rupp.retailstore.dto.staff;

import kh.edu.rupp.retailstore.domain.Store;
import kh.edu.rupp.retailstore.domain.User;
import kh.edu.rupp.retailstore.dto.store.StoreResponse;
import kh.edu.rupp.retailstore.dto.user.UserResponse;

public record StaffResponse(
        String staffId,
        String uuid,
        UserResponse manager,
        StoreResponse store,
        UserResponse user
) {
}
