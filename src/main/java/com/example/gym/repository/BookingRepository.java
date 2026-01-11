package com.example.gym.repository;

import com.example.gym.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author clown
 * @Date 1/11/2026  12:31 PM
 * @Version 1.0
 */
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // 统计某课程的已预约人数
    long countByCourseId(Long courseId);
    List<Booking> findByMemberId(Long memberId);
}
