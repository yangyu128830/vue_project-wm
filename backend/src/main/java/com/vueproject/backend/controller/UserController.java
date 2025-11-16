package com.vueproject.backend.controller;

import com.vueproject.backend.entity.User;
import com.vueproject.backend.service.UserService;
import com.wf.captcha.*;
import com.wf.captcha.base.Captcha;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    // 生成验证码
    @GetMapping("/captcha")
    public ResponseEntity<byte[]> getCaptcha() throws IOException {
        // 生成验证码图片
        SpecCaptcha captcha = new SpecCaptcha(130, 48);
        captcha.setLen(4); // 设置验证码长度
        String code = captcha.text().toLowerCase();

        // 将验证码存入Redis，有效期5分钟
        redisTemplate.opsForValue().set("captcha:" + code, code, 5, TimeUnit.MINUTES);

        // 将图片转换为字节数组
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(captcha.getImage(), "png", baos);
        byte[] imageBytes = baos.toByteArray();

        // 设置响应头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_PNG);

        return new ResponseEntity<>(imageBytes, headers, HttpStatus.OK);
    }

    // 发送短信验证码
    @GetMapping("/sendcode")
    public ResponseEntity<Map<String, String>> sendCode(@RequestParam String phone) {
        Map<String, String> response = new HashMap<>();
        try {
            // 这里需要接入真实的短信服务，如阿里云、腾讯云等
            // 生成6位随机验证码
            String code = String.format("%06d", (int) (Math.random() * 999999));
            
            // 将验证码存入Redis，有效期5分钟
            redisTemplate.opsForValue().set("sms:code:" + phone, code, 5, TimeUnit.MINUTES);
            
            // 模拟发送短信
            System.out.println("向手机 " + phone + " 发送验证码: " + code);
            
            response.put("code", "0");
            response.put("msg", "验证码发送成功");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            response.put("code", "1");
            response.put("msg", "验证码发送失败");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User registeredUser = userService.register(user);
            Map<String, Object> response = new HashMap<>();
            response.put("code", 0);
            response.put("data", registeredUser);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("code", 1);
            response.put("msg", e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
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
            Map<String, Object> response = new HashMap<>();
            response.put("code", 0);
            response.put("data", loggedInUser);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("code", 1);
            response.put("msg", e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login_pwd")
    public ResponseEntity<?> loginByPassword(@RequestBody User user) {
        try {
            User loggedInUser = userService.loginByPassword(user.getPhone(), user.getPassword());
            Map<String, Object> response = new HashMap<>();
            response.put("code", 0);
            response.put("data", loggedInUser);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("code", 1);
            response.put("msg", e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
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