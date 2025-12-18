package com.example.bank.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transaction")
public class Transcation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //거래테이블은 건수가 많아질 것이므로 단순하고 빠른 Pk전략

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;
    //계좌 1: 거래 N
    //거래 조회시 계좌 전체 로딩 X

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;
    //거래 종류는 숫자로 저장 나중에 의미가 바뀌면 DB가 망가짐

    @Column(nullable=false, precision = 19, scale = 4)
    private BigDecimal amount;
    //항상 양수, 입/출금 방향은 type으로 판단

    @Column(name="balance_after", nullable = false, precision = 19, scale = 4)
    private BigDecimal balanceAfter;
    //거래 시점의 잔액 스냅샷
    //나중에 감사/분쟁/추적 가능
    //현재 잔액만 있으면 안되고, 거래 당시 잔액을 남겨야 합니다.

    @Column(name="created_at", nullable = false, updatable = false)
    private LocalDateTime createdAT;
    //수정,삭제 X append only

    protected Transcation(){

    }

    public Transcation(Account account, TransactionType type, BigDecimal amount, BigDecimal balanceAfter){
        this.account = account;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.createdAT = LocalDateTime.now();
    }
    //어떤 계좌, 어떤 거래, 얼마, 잔액이 어떻게 되었는지 고정

}
