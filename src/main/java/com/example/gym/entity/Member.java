package com.example.gym.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

/**
 * @author clown
 * @Date 1/11/2026  12:26 PM
 * @Version 1.0
 */

@Entity
@Data
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // 余额 (用于费用结算)
    private BigDecimal balance;

    public Member() {}
    public Member(String name, BigDecimal balance) {
        this.name = name;
        this.balance = balance;
    }
}
