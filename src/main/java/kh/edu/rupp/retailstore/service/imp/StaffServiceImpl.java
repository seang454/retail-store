package kh.edu.rupp.retailstore.service.imp;

import kh.edu.rupp.retailstore.domain.Staff;
import kh.edu.rupp.retailstore.domain.Store;
import kh.edu.rupp.retailstore.domain.User;
import kh.edu.rupp.retailstore.dto.staff.StaffCreateRequest;
import kh.edu.rupp.retailstore.dto.staff.StaffResponse;
import kh.edu.rupp.retailstore.mapper.StaffMapper;
import kh.edu.rupp.retailstore.repository.StaffRepository;
import kh.edu.rupp.retailstore.repository.StoreRepository;
import kh.edu.rupp.retailstore.repository.UserRepository;
import kh.edu.rupp.retailstore.service.serviceInterface.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StaffServiceImpl implements StaffService {
    private final StaffRepository staffRepository;
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final StaffMapper staffMapper;
    @Override
    public StaffResponse insertStaff(StaffCreateRequest staffCreateRequest) {
        User manager = userRepository.findByIdAndDeletedFalse(staffCreateRequest.managerId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
        boolean isManager = manager.getRoles().stream().anyMatch(role -> "manager".equalsIgnoreCase(role.getName()));
        if (!isManager) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only manager roles are allowed.");
        }
        User user = userRepository.findByIdAndDeletedFalse(staffCreateRequest.userId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
        boolean checkingManager = user.getRoles().stream().anyMatch(role -> "manager".equalsIgnoreCase(role.getName()));
        if (checkingManager) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This is manager");
        }
        Store store = storeRepository.findByStoreIdAndIsDeletedIsFalse(staffCreateRequest.storeId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Store not found"));
        Staff staff = staffMapper.toStaff(staffCreateRequest);
        int staffId;
        do {
            staffId = new Random().nextInt(Integer.MAX_VALUE);
        }while (staffRepository.existsByStaffIdAndIsDeletedFalse(staffId));
        String uuid;
        if (staffRepository.existsByUserIdAndIsDeletedFalse(staffCreateRequest.userId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "user already exists");
        }
        do {
            uuid = UUID.randomUUID().toString();
        }while (staffRepository.existsByUuidAndIsDeletedFalse(uuid));
        staff.setStaffId(staffId);
        staff.setUuid(uuid);
        staff.setActive(true);
        staff.setIsDeleted(false);
        staff.setUser(user);
        staff.setStore(store);
        staff.setManager(manager);
        staffRepository.save(staff);
        return staffMapper.fromStaff(staff);
    }

    @Override
    public List<StaffResponse> getAllStaff() {

        return List.of();
    }

    @Override
    public StaffResponse getStaffByUuid(String uuid) {
        return null;
    }

    @Override
    public void deleteStaffByUuid(String uuid) {

    }
}
