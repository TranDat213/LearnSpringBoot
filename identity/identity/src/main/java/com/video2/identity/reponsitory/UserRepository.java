package com.video2.identity.reponsitory;

import com.video2.identity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
        boolean existsByUserName(String userName);
}
