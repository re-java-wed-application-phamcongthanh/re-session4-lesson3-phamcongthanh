package com.example.bai2.controller;

import com.example.bai2.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller("orderControllerBai2")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping(value = "/bai2/orders")
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping(value = "/bai2/orders/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PostMapping(value = "/bai2/orders")
    @ResponseBody
    public String createOrder() {
        return orderService.createOrder();
    }

    // ==========================================
    // YÊU CẦU BÀI 2: XỬ LÝ QUÊN THAM SỐ
    // ==========================================
    @GetMapping(value = "/bai2/menu")
    @ResponseBody
    public String getMenu(
            @RequestParam(value = "category", required = false, defaultValue = "chay") String category) {
        return "Hien thi thuc don cho loai: " + category;
    }

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "He thong Bai 2 da khoi dong! Hay truy cap vao /bai2/menu de test.";
    }

    @GetMapping(value = "/bai3/orders/{id}")
    @ResponseBody
    public String getOrderDetails(@PathVariable("id") Long id) {
        // Trả về thẳng chuỗi String lên trình duyệt để kiểm chứng
        return "Chi tiết đơn hàng số " + id;
    }
}