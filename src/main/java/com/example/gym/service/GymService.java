package com.example.gym.service;

import com.example.gym.entity.*;
import com.example.gym.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * @author clown
 * @Date 1/11/2026  12:32 PM
 * @Version 1.0
 */
@Service
public class GymService {
    @Autowired private MemberRepository memberRepo;
    @Autowired private CourseRepository courseRepo;
    @Autowired private BookingRepository bookingRepo;

    // 1. 充值功能
    public Member recharge(Long memberId, BigDecimal amount) {
        Member member = memberRepo.findById(memberId).orElseThrow(() -> new RuntimeException("会员不存在"));
        member.setBalance(member.getBalance().add(amount));
        return memberRepo.save(member);
    }

    // 2. 预约功能 (含费用结算)
    @Transactional
    public Booking bookCourse(Long memberId, Long courseId) {
        Member member = memberRepo.findById(memberId).orElseThrow(() -> new RuntimeException("会员不存在"));
        Course course = courseRepo.findById(courseId).orElseThrow(() -> new RuntimeException("课程不存在"));

        // 检查人数是否已满
        long currentBookings = bookingRepo.countByCourseId(courseId);
        if (currentBookings >= course.getCapacity()) {
            throw new RuntimeException("课程预约已满");
        }

        // 检查余额并扣费 (简单的费用结算逻辑)
        if (member.getBalance().compareTo(course.getPrice()) < 0) {
            throw new RuntimeException("余额不足，请充值");
        }
        member.setBalance(member.getBalance().subtract(course.getPrice()));
        memberRepo.save(member);

        // 创建预约
        Booking booking = new Booking(member, course);
        return bookingRepo.save(booking);
    }

    // 3. 签到功能
    public Booking checkIn(Long bookingId) {
        Booking booking = bookingRepo.findById(bookingId).orElseThrow(() -> new RuntimeException("预约不存在"));

        if (booking.getStatus() == 1) {
            throw new RuntimeException("请勿重复签到");
        }

        booking.setStatus(1); // 更新为已签到
        return bookingRepo.save(booking);
    }
}
