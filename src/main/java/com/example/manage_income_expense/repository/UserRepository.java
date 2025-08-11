package com.example.manage_income_expense.repository;

import com.example.manage_income_expense.entity.User;
import com.example.manage_income_expense.enums.Role;
import com.example.manage_income_expense.projection.UserProjection;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Query("SELECT u FROM User u")
    List<UserProjection> getAllUsers();

    @Transactional
    @Modifying
    @Query(value = "/* dialect=postgresql */DELETE FROM manage_income.users WHERE id=:id", nativeQuery = true)
    void deleteUserById(Long id);

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    @Query("SELECT u FROM User u JOIN FETCH u.roles WHERE u.username = :username")
    Optional<User> findByUsername(@Param("username") String username);
}
