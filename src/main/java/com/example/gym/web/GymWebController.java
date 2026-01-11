package com.example.gym.web;

import com.example.gym.entity.Member;
import com.example.gym.repository.BookingRepository;
import com.example.gym.repository.CourseRepository;
import com.example.gym.repository.MemberRepository;
import com.example.gym.service.GymService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

/**
 * @author clown
 * @Date 1/11/2026  12:49 PM
 * @Version 1.0
 */

@Controller
public class GymWebController {
    @Autowired private GymService gymService;
    @Autowired private MemberRepository memberRepo;
    @Autowired private CourseRepository courseRepo;
    @Autowired private BookingRepository bookingRepo;

    // 1. 首页：展示会员列表和课程列表
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("members", memberRepo.findAll());
        model.addAttribute("courses", courseRepo.findAll());
        return "index"; // 对应 templates/index.html
    }

    // 2. 查看某个会员的预约记录
    @GetMapping("/member/{id}/bookings")
    public String memberBookings(@PathVariable Long id, Model model) {
        Member member = memberRepo.findById(id).orElseThrow();
        // 这里为了简单，直接查出所有预约，实际应该按 memberId 筛选
        // 注意：JPA Repository 需要加一个 findByMemberId 方法，下面我会补充
        // 为了演示方便，这里先用 findAll 过滤（生产环境不要这样写）
        model.addAttribute("member", member);
        model.addAttribute("bookings", bookingRepo.findAll().stream()
                .filter(b -> b.getMember().getId().equals(id))
                .toList());
        return "bookings";
    }

    // --- 以下是表单提交的动作 ---

    // 动作：充值
    @PostMapping("/web/recharge")
    public String recharge(Long memberId, BigDecimal amount) {
        gymService.recharge(memberId, amount);
        return "redirect:/"; // 操作完重定向回首页
    }

    // 动作：预约课程
    @PostMapping("/web/book")
    public String book(Long memberId, Long courseId, RedirectAttributes redirectAttributes) {
        try {
            gymService.bookCourse(memberId, courseId);
            redirectAttributes.addFlashAttribute("success", "预约成功！");
        } catch (Exception e) {
            // 捕获余额不足等异常，传回页面显示
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/";
    }

    // 动作：签到
    @PostMapping("/web/checkin")
    public String checkIn(Long bookingId, Long memberId) {
        gymService.checkIn(bookingId);
        return "redirect:/member/" + memberId + "/bookings"; // 签到后留在预约页
    }
}
