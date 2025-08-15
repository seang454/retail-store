package kh.edu.rupp.retailstore.controller;

import kh.edu.rupp.retailstore.dto.staff.StaffCreateRequest;
import kh.edu.rupp.retailstore.dto.staff.StaffResponse;
import kh.edu.rupp.retailstore.service.serviceInterface.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/staffs")
@RequiredArgsConstructor
public class StaffController {
    private final StaffService staffService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    StaffResponse insertStaff(@RequestBody StaffCreateRequest staffCreateRequest){
        return staffService.insertStaff(staffCreateRequest);
    }


}
