package kh.edu.rupp.retailstore.service.serviceInterface;

import kh.edu.rupp.retailstore.dto.staff.StaffCreateRequest;
import kh.edu.rupp.retailstore.dto.staff.StaffResponse;

import java.util.List;

public interface StaffService {
    StaffResponse insertStaff(StaffCreateRequest staffCreateRequest);
    List<StaffResponse> getAllStaff();
    StaffResponse getStaffByUuid(String uuid);
    void deleteStaffByUuid(String uuid);
}
