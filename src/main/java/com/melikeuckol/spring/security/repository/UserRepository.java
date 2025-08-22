package com.melikeuckol.spring.security.repository;

import com.melikeuckol.spring.security.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
   User findByUsername(String username);
}
