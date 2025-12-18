package com.example.bank.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="account_number",nullable = false,unique = true, length = 20)
    private String accountNumber;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal balance;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="customer_id",nullable = false)
    private Customer customer;

    @Column(name="created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Account(){

    }

    public Account(String accountNumber, Customer customer){
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = BigDecimal.ZERO;
        this.createdAt = LocalDateTime.now();
    }
}

//JPA는 객체를 DB row와 매핑
//Pk없으면 영속성관리,캐시,연관관계 X