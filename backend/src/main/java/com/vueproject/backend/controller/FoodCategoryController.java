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
        category1.put("icon", "https://example.com/food.png");
        categories.add(category1);

        Map<String, Object> category2 = new HashMap<>();
        category2.put("id", 2);
        category2.put("name", "超市便利");
        category2.put("icon", "https://example.com/supermarket.png");
        categories.add(category2);

        Map<String, Object> category3 = new HashMap<>();
        category3.put("id", 3);
        category3.put("name", "生鲜果蔬");
        category3.put("icon", "https://example.com/fresh.png");
        categories.add(category3);

        response.put("code", 0);
        response.put("data", categories);
        return response;
    }
}