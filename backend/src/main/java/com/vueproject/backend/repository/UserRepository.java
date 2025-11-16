package com.vueproject.backend.repository;

import com.vueproject.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByPhone(String phone);
    User findByWechat(String wechat);
    User findByEmail(String email);
}