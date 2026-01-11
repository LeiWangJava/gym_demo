package com.example.gym.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * @author clown
 * @Date 1/11/2026  12:29 PM
 * @Version 1.0
 */
@Entity
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Member member;

    @ManyToOne
    private Course course;

    private LocalDateTime bookingTime;

    // 0: 已预约, 1: 已签到
    private Integer status;

    public Booking(Member member, Course course) {
        this.member = member;
        this.course = course;
        this.bookingTime = LocalDateTime.now();
        this.status = 0;
    }
    public Booking() {}
}
