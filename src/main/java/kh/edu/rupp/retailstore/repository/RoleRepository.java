package kh.edu.rupp.retailstore.repository;

import kh.edu.rupp.retailstore.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role,String> {
    Optional<Role> findByNameIgnoreCaseAndDeletedIsFalse(String roleName);
    Optional<Role> findByUuidAndDeletedIsFalse(String uuid);
    boolean existsByNameIgnoreCaseAndDeletedIsFalse(String roleName);
    boolean existsByUuidAndDeletedFalse(String uuid);
    boolean existsByUuid(String uuid);
    boolean existsByIdAndDeletedIsFalse(Integer roleId);
    List<Role> findAllByDeletedIsFalse();
    List<Role>  findBySlugContainingIgnoreCaseAndDeletedFalse(String slug);
}
