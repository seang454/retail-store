package kh.edu.rupp.retailstore.controller;

import kh.edu.rupp.retailstore.domain.Role;
import kh.edu.rupp.retailstore.dto.role.RoleCreateRequest;
import kh.edu.rupp.retailstore.dto.role.RoleResponse;
import kh.edu.rupp.retailstore.dto.role.RoleUpdateRequest;
import kh.edu.rupp.retailstore.service.serviceInterface.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {
    private  final RoleService roleService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public RoleResponse createRole(@RequestBody RoleCreateRequest roleCreateRequest) {
        return  roleService.createRole(roleCreateRequest);
    }

    @PatchMapping("/{uuid}")
    public RoleResponse updateRole(@PathVariable String uuid, @RequestBody RoleUpdateRequest roleUpdateRequest) {
        return roleService.updateRoleBUuid(uuid,roleUpdateRequest);
    }

    @GetMapping
    public List<RoleResponse> getAllRoles() {
        return roleService.getAllRoles();
    }

    @GetMapping("/slug")
    public List<RoleResponse> getAllRolesBySlug(@RequestParam String slug) {
        return roleService.searchRoleBySlug(slug);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{uuid}")
    public ResponseEntity<?> deleteRole(@PathVariable String uuid) {
        roleService.deleteRoleByUuid(uuid);
        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.NO_CONTENT.value());
        response.put("message", "Role deleted successfully");
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }



}
