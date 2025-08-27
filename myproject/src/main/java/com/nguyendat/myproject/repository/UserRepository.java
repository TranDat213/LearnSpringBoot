package com.nguyendat.myproject.repository;

import com.nguyendat.myproject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
    boolean existsByUserName(String UserName);
    Optional<User> findByUserName(String username);
}
