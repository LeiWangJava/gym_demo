package com.example.gym.entity;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * @author clown
 * @Date 1/11/2026  12:29 PM
 * @Version 1.0
 */

@Entity
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String courseName;
    private BigDecimal price; // 单节课费用
    private Integer capacity; // 最大人数
    private LocalDateTime startTime;

    public Course() {}
    public Course(String courseName, BigDecimal price, Integer capacity, LocalDateTime startTime) {
        this.courseName = courseName;
        this.price = price;
        this.capacity = capacity;
        this.startTime = startTime;
    }
}
