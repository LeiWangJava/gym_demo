package com.example.gym.repository;

import com.example.gym.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author clown
 * @Date 1/11/2026  12:30 PM
 * @Version 1.0
 */
public interface MemberRepository extends JpaRepository<Member, Long> {
}
