package kh.edu.rupp.retailstore.repository;

import kh.edu.rupp.retailstore.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    boolean existsByPhoneAndDeletedFalse(String phoneNumber);
    boolean existsByIdAndDeletedFalse(int id);
    Optional<User> findUsersByEmailAndDeletedFalse(String email);
    Optional<User> findUsersByPhoneAndDeletedFalse(String phoneNumber);
    Optional<User> findByIdAndDeletedFalse(int id);
    List<User> findAllByDeletedIsFalse();
    @Query(value = """
            SELECT * FROM users  WHERE deleted = false LIMIT :limit OFFSET :offset
            """,nativeQuery = true)
    List<User> findByPagination(@Param("offset") int offset, @Param("limit") int limit);
    List<User> findBySlugContainingIgnoreCaseAndDeletedFalse(String slug);

}
