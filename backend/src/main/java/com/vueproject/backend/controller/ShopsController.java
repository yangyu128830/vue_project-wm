package com.vueproject.backend.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ShopsController {

    // 根据经纬度获取商铺列表
    @GetMapping("/shops")
    public Map<String, Object> getShops(@RequestParam Double latitude, @RequestParam Double longitude) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("data", getShopList());
        return response;
    }

    // 获取商铺商品列表
    @GetMapping("/shop_goods")
    public Map<String, Object> getShopGoods() {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("data", getGoodsList());
        return response;
    }

    // 获取商铺评价列表
    @GetMapping("/shop_ratings")
    public Map<String, Object> getShopRatings() {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("data", getRatingsList());
        return response;
    }

    // 获取商铺信息
    @GetMapping("/shop_info")
    public Map<String, Object> getShopInfo() {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("data", getShopInfoData());
        return response;
    }

    // 模拟商铺信息数据
    private Map<String, Object> getShopInfoData() {
        Map<String, Object> shopInfo = new HashMap<>();
        shopInfo.put("id", 1);
        shopInfo.put("name", "美食店铺1");
        shopInfo.put("address", "北京市朝阳区XX路1号");
        shopInfo.put("phone", "13800138001");
        shopInfo.put("rating", 4.5);
        shopInfo.put("opening_hours", Arrays.asList("08:00", "22:00"));
        return shopInfo;
    }

    // 获取商铺评价列表
    @GetMapping("/shop_ratings")
    public Map<String, Object> getShopRatings() {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("data", getRatingsList());
        return response;
    }

    // 模拟商铺评价数据
    private List<Map<String, Object>> getRatingsList() {
        List<Map<String, Object>> ratings = new ArrayList<>();
        Map<String, Object> rating1 = new HashMap<>();
        rating1.put("id", 1);
        rating1.put("username", "用户1");
        rating1.put("score", 5);
        rating1.put("text", "这家店的食物非常美味！");
        rating1.put("time", "2023-05-15 12:00:00");
        ratings.add(rating1);

        Map<String, Object> rating2 = new HashMap<>();
        rating2.put("id", 2);
        rating2.put("username", "用户2");
        rating2.put("score", 4);
        rating2.put("text", "这家店的服务态度很好！");
        rating2.put("time", "2023-05-14 18:00:00");
        ratings.add(rating2);

        return ratings;
    }

    // 模拟商铺列表数据
    private List<Map<String, Object>> getShopList() {
        List<Map<String, Object>> shops = new ArrayList<>();
        Map<String, Object> shop1 = new HashMap<>();
        shop1.put("id", 1);
        shop1.put("name", "美食店铺1");
        shop1.put("address", "北京市朝阳区XX路1号");
        shop1.put("phone", "13800138001");
        shop1.put("rating", 4.5);
        shop1.put("distance", "500m");
        shops.add(shop1);

        Map<String, Object> shop2 = new HashMap<>();
        shop2.put("id", 2);
        shop2.put("name", "美食店铺2");
        shop2.put("address", "北京市朝阳区XX路2号");
        shop2.put("phone", "13800138002");
        shop2.put("rating", 4.2);
        shop2.put("distance", "1.2km");
        shops.add(shop2);

        return shops;
    }

    // 模拟商铺商品数据
    private Map<String, Object> getGoodsList() {
        Map<String, Object> goodsData = new HashMap<>();
        List<Map<String, Object>> goods = new ArrayList<>();

        Map<String, Object> good1 = new HashMap<>();
        good1.put("id", 1);
        good1.put("name", "商品1");
        good1.put("price", 10.0);
        good1.put("description", "美味的商品1");
        good1.put("icon", "https://example.com/icon1.png");
        goods.add(good1);

        Map<String, Object> good2 = new HashMap<>();
        good2.put("id", 2);
        good2.put("name", "商品2");
        good2.put("price", 15.0);
        good2.put("description", "美味的商品2");
        good2.put("icon", "https://example.com/icon2.png");
        goods.add(good2);

        goodsData.put("goods", goods);
        goodsData.put("categories", new ArrayList<>());
        return goodsData;
    }

    // 模拟商铺评价数据
    private List<Map<String, Object>> getRatingsList() {
        List<Map<String, Object>> ratings = new ArrayList<>();

        Map<String, Object> rating1 = new HashMap<>();
        rating1.put("id", 1);
        rating1.put("username", "用户1");
        rating1.put("score", 5.0);
        rating1.put("content", "味道很好，服务也不错");
        rating1.put("time", "2023-01-01 12:00:00");
        ratings.add(rating1);

        Map<String, Object> rating2 = new HashMap<>();
        rating2.put("id", 2);
        rating2.put("username", "用户2");
        rating2.put("score", 4.0);
        rating2.put("content", "味道还可以，价格有点高");
        rating2.put("time", "2023-01-02 13:00:00");
        ratings.add(rating2);

        return ratings;
    }

    // 模拟商铺信息数据
    private Map<String, Object> getShopInfoData() {
        Map<String, Object> shopInfo = new HashMap<>();
        shopInfo.put("id", 1);
        shopInfo.put("name", "美食店铺1");
        shopInfo.put("address", "北京市朝阳区XX路1号");
        shopInfo.put("phone", "13800138001");
        shopInfo.put("rating", 4.5);
        shopInfo.put("openingHours", "09:00-22:00");
        shopInfo.put("description", "一家美味的餐厅");
        return shopInfo;
    }
}