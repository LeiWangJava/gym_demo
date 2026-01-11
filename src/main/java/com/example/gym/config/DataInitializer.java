package com.example.gym.config;

import com.example.gym.entity.Course;
import com.example.gym.entity.Member;
import com.example.gym.repository.CourseRepository;
import com.example.gym.repository.MemberRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;
/**
 * @author clown
 * @Date 1/11/2026  12:33 PM
 * @Version 1.0
 */
@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner initData(MemberRepository memberRepo, CourseRepository courseRepo) {
        return args -> {
            // 初始化会员
            Member m1 = new Member("张三", new BigDecimal("500.00")); // 余额 500
            Member m2 = new Member("李四", new BigDecimal("50.00"));  // 余额 50
            memberRepo.save(m1);
            memberRepo.save(m2);

            // 初始化课程
            Course c1 = new Course("瑜伽课", new BigDecimal("100.00"), 10, LocalDateTime.now().plusDays(1));
            Course c2 = new Course("搏击课", new BigDecimal("150.00"), 5, LocalDateTime.now().plusDays(2));
            courseRepo.save(c1);
            courseRepo.save(c2);

        };
    }
    
}
