package com.vueproject.backend.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PositionController {

    // 根据经纬度获取位置详情
    @GetMapping("/position/{geohash}")
    public Map<String, Object> getPosition(@PathVariable String geohash) {
        Map<String, Object> response = new HashMap<>();
        Map<String, Object> data = new HashMap<>();
        data.put("address", "北京市朝阳区");
        data.put("city", "北京市");
        data.put("geohash", geohash);
        data.put("latitude", 39.9042);
        data.put("longitude", 116.4074);
        data.put("name", "朝阳区");
        response.put("code", 0);
        response.put("data", data);
        return response;
    }
}