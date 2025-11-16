package com.vueproject.backend.service;

import com.vueproject.backend.entity.User;
import com.vueproject.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User register(User user) {
        // 检查手机号是否已存在
        User existingUser = userRepository.findByPhone(user.getPhone());
        if (existingUser != null) {
            throw new RuntimeException("手机号已注册");
        }
        return userRepository.save(user);
    }

    public User loginByPhone(String phone) {
        return userRepository.findByPhone(phone);
    }

    public User loginByPassword(String phone, String password) {
        User user = userRepository.findByPhone(phone);
        if (user == null || !user.getPassword().equals(password)) {
            throw new RuntimeException("用户名或密码错误");
        }
        return user;
    }

    public User findById(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);
        return optionalUser.orElse(null);
    }

    public User update(User user) {
        return userRepository.save(user);
    }

    public User findByWechat(String wechat) {
        return userRepository.findByWechat(wechat);
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}