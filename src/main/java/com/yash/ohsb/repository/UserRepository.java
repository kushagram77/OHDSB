package com.yash.ohsb.repository;



import com.yash.ohsb.domain.User;
import com.yash.ohsb.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByNameAndPassword(String name, String password);
    List<User> findByRole(UserRole role);
    Optional<User> findByEmail(String email);
    Optional<User> findByName(String email);

}