package com.example.bank.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

// jakarta랑 javax가 무엇인지 알아놓기.
@Entity
@Table(name="customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    /*
    기본키 추가
    비즈니스 키(주민번호) = 절대 PK X
    DB가 생성하는 surrogate key 사용

    금융권 단골 질문
    주민번호를 PK로 쓰면 안 되는 이유?
    변경 가능성 + 보안 + 조인 비용
 */


    @Column(nullable = false, length = 50)
    private String name;

    /*
    고객이름 필드 추가
    nullable = false > DB제약 + 코드 의도
    길이 제한 > 실무 감각
     */

    @Column(name = "resident_no", nullable = false, length = 20)
    private String residentNo;
    /*
    주민번호 테스트용 필드 추가
    포트폴리오에서는 마스킹/더미가 전제
    실무에선 암호화 또는 별도 테이블로 분리합니다.
     */

     @Column(name = "created_at", nullable = false, updatable = false)
     private LocalDateTime createdAt;
     //금융 시스템에서 감사 필드 필수

    protected Customer(){
    }
    // protected인 이유는 jpa빌요, 외부에서 new Customer 를 막기 위함

    public Customer(String name, String residentNo){
        this.name = name;
        this.residentNo = residentNo;
        this.createdAt = LocalDateTime.now();
    }
}



