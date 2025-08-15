package kh.edu.rupp.retailstore.service.imp;

import kh.edu.rupp.retailstore.domain.Role;
import kh.edu.rupp.retailstore.dto.role.RoleCreateRequest;
import kh.edu.rupp.retailstore.dto.role.RoleResponse;
import kh.edu.rupp.retailstore.dto.role.RoleUpdateRequest;
import kh.edu.rupp.retailstore.mapper.RoleMapper;
import kh.edu.rupp.retailstore.mapper.RoleMapperImpl;
import kh.edu.rupp.retailstore.repository.RoleRepository;
import kh.edu.rupp.retailstore.service.serviceInterface.RoleService;
import kh.edu.rupp.retailstore.util.GenerateSlugWithName;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    public RoleResponse createRole(RoleCreateRequest roleCreateRequest) {
        if (roleRepository.existsByNameIgnoreCaseAndDeletedIsFalse(roleCreateRequest.name())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Role name already exists");
        }

        Role role = roleMapper.toRole(roleCreateRequest);
        int storeId;
        do {
            storeId = new Random().nextInt(10000);
        }while (roleRepository.existsByIdAndDeletedIsFalse(storeId));
        role.setId(storeId);
        role.setName(roleCreateRequest.name().toUpperCase());
        String uuid = null;
        do {
            uuid = UUID.randomUUID().toString();
        }while (roleRepository.existsByUuid(uuid));
        if (uuid== null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Please try again util you have created a new role");
        }
        role.setUuid(uuid);
        role.setSlug(GenerateSlugWithName.generateSlug(role.getName()));
        Role savedRole= roleRepository.save(role);
        return roleMapper.fromRole(savedRole);
    }

    @Override
    public RoleResponse updateRoleBUuid(String uuid,RoleUpdateRequest roleUpdateRequest) {
        if (!roleRepository.existsByUuidAndDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Role don't exist");
        }
        Role role = roleRepository.findByUuidAndDeletedIsFalse(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role not found"));
        roleMapper.updateRole(roleUpdateRequest,role);
        role.setName(roleUpdateRequest.name().toUpperCase());
        role.setSlug(GenerateSlugWithName.generateSlug(roleUpdateRequest.name()));
        Role savedRole= roleRepository.save(role);
        return roleMapper.fromRole(savedRole);
    }

    @Override
    public List<RoleResponse> getAllRoles() {
        List<Role> roles = roleRepository.findAllByDeletedIsFalse();
        if (roles.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NO_CONTENT, "Role is empty");
        }
        return roles.stream().map(roleMapper::fromRole).collect(Collectors.toList());
    }

    @Override
    public List<RoleResponse> searchRoleBySlug(String slug) {
        return roleRepository.findBySlugContainingIgnoreCaseAndDeletedFalse(slug).stream().map(roleMapper::fromRole).collect(Collectors.toList());
    }

    @Override
    public void deleteRoleByUuid(String uuid) {
        if (!roleRepository.existsByUuidAndDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Role do not exists");
        }
        Role role = roleRepository.findByUuidAndDeletedIsFalse(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role not found"));
        role.setDeleted(true);
        roleRepository.save(role);
    }
}
