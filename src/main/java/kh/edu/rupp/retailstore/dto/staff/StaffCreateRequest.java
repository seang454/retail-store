package kh.edu.rupp.retailstore.dto.staff;

public record StaffCreateRequest(
        Integer managerId,
        Integer storeId,
        Integer userId
) {
}
