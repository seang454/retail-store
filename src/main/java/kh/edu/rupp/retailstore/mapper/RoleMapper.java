package kh.edu.rupp.retailstore.mapper;

import kh.edu.rupp.retailstore.domain.Role;
import kh.edu.rupp.retailstore.dto.role.RoleCreateRequest;
import kh.edu.rupp.retailstore.dto.role.RoleResponse;
import kh.edu.rupp.retailstore.dto.role.RoleUpdateRequest;
import kh.edu.rupp.retailstore.dto.user.UserResponse;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    RoleResponse fromRole(Role role);

    @Mapping(target = "name",source = "name",ignore = true)
    Role toRole(RoleCreateRequest roleCreateRequest);


    @Mapping(target = "name",source = "name",ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateRole(RoleUpdateRequest roleUpdateRequest, @MappingTarget Role role);
}
