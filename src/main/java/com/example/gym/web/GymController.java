package com.example.gym.web;

import com.example.gym.entity.Booking;
import com.example.gym.entity.Member;
import com.example.gym.service.GymService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

/**
 * @author clown
 * @Date 1/11/2026  12:32 PM
 * @Version 1.0
 */

@RestController
@RequestMapping("/api/gym")
public class GymController {
    @Autowired
    private GymService gymService;

    // 充值: POST /api/gym/recharge?memberId=1&amount=100
    @PostMapping("/recharge")
    public Member recharge(@RequestParam Long memberId, @RequestParam BigDecimal amount) {
        return gymService.recharge(memberId, amount);
    }

    // 预约: POST /api/gym/book?memberId=1&courseId=1
    @PostMapping("/book")
    public Booking book(@RequestParam Long memberId, @RequestParam Long courseId) {
        return gymService.bookCourse(memberId, courseId);
    }

    // 签到: POST /api/gym/checkin?bookingId=1
    @PostMapping("/checkin")
    public String checkIn(@RequestParam Long bookingId) {
        gymService.checkIn(bookingId);
        return "签到成功！";
    }
}
