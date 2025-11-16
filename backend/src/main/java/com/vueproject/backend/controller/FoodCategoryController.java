package com.vueproject.backend.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class FoodCategoryController {

    // 获取食品分类列表
    @GetMapping("/index_category")
    public Map<String, Object> getFoodCategorys() {
        Map<String, Object> response = new HashMap<>();
        List<Map<String, Object>> categories = new ArrayList<>();

        Map<String, Object> category1 = new HashMap<>();
        category1.put("id", 1);
        category1.put("name", "美食");
        category1.put("image_url", "/f/7f/d1422ec824a0a9d1fb879c57ab533jpeg.jpeg");
        categories.add(category1);

        Map<String, Object> category2 = new HashMap<>();
        category2.put("id", 2);
        category2.put("name", "超市便利");
        category2.put("image_url", "/6/82/2cd3d681f5e93292b3eb49d6b412ajpeg.jpeg");
        categories.add(category2);

        Map<String, Object> category3 = new HashMap<>();
        category3.put("id", 3);
        category3.put("name", "生鲜果蔬");
        category3.put("image_url", "/8/93/4cf527b6462eea634f69755374f88jpeg.jpeg");
        categories.add(category3);

        response.put("code", 0);
        response.put("data", categories);
        return response;
    }
}