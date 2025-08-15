package kh.edu.rupp.retailstore.mapper;

import kh.edu.rupp.retailstore.domain.Staff;
import kh.edu.rupp.retailstore.dto.staff.StaffCreateRequest;
import kh.edu.rupp.retailstore.dto.staff.StaffResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StaffMapper {

    StaffResponse fromStaff(Staff staff);
    Staff toStaff(StaffCreateRequest staffCreateRequest);


}
