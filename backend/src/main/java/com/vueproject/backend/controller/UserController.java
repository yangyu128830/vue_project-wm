package com.vueproject.backend.controller;

import com.vueproject.backend.entity.User;
import com.vueproject.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User registeredUser = userService.register(user);
            return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login_sms")
    public ResponseEntity<?> loginBySms(@RequestBody User user) {
        try {
            User loggedInUser = userService.loginByPhone(user.getPhone());
            if (loggedInUser == null) {
                // 如果用户不存在，自动注册
                loggedInUser = userService.register(user);
            }
            return new ResponseEntity<>(loggedInUser, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login_pwd")
    public ResponseEntity<?> loginByPassword(@RequestBody User user) {
        try {
            User loggedInUser = userService.loginByPassword(user.getPhone(), user.getPassword());
            return new ResponseEntity<>(loggedInUser, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/userinfo")
    public ResponseEntity<?> getUserInfo(@RequestParam Long id) {
        try {
            User user = userService.findById(id);
            if (user == null) {
                return new ResponseEntity<>("用户不存在", HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(user, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/userinfo")
    public ResponseEntity<?> updateUserInfo(@RequestBody User user) {
        try {
            User updatedUser = userService.update(user);
            return new ResponseEntity<>(updatedUser, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        // 登出逻辑，清理会话等
        return new ResponseEntity<>("登出成功", HttpStatus.OK);
    }
}