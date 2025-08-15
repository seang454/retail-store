package kh.edu.rupp.retailstore.service.serviceInterface;

import kh.edu.rupp.retailstore.dto.role.RoleCreateRequest;
import kh.edu.rupp.retailstore.dto.role.RoleResponse;
import kh.edu.rupp.retailstore.dto.role.RoleUpdateRequest;

import java.util.List;

public interface RoleService {
    RoleResponse createRole(RoleCreateRequest roleCreateRequest);
    RoleResponse updateRoleBUuid(String uuid,RoleUpdateRequest roleUpdateRequest);
    List<RoleResponse> getAllRoles();
    List<RoleResponse> searchRoleBySlug(String slug);
    void deleteRoleByUuid(String uuid);
}
