package com.app.pft.repository;

import com.app.pft.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Integer, User> {
    @Query("Select u from User u WHERE u.username = ?1")
    User getByUsername(String username);
}
