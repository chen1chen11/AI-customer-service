package com.review.bookbackend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 测试接口：用于前后端对接验证
 */
@RestController
@RequestMapping("/test") // 完整路径：http://localhost:8080/api/test/hello
public class TestController {

    @GetMapping("/hello")
    public Map<String, Object> hello() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "前后端对接成功！");
        result.put("data", "AI客服系统测试数据");
        return result;
    }
}