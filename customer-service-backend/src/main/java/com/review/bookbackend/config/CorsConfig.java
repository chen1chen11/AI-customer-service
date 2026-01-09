package com.review.bookbackend.config;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**") // 只允许/api前缀的接口跨域
                .allowedOriginPatterns("*") // 开发环境允许所有域名，生产环境指定前端域名（如http://localhost:8081）
                .allowedMethods("GET", "POST", "PUT", "DELETE") // 允许的请求方法
                .allowedHeaders("*") // 允许的请求头
                .allowCredentials(true) // 允许携带Cookie（如JWT令牌）
                .maxAge(3600); // 预检请求缓存时间（1小时）
    }
}
