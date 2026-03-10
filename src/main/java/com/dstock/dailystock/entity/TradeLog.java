package com.dstock.dailystock.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "trade_log")
public class TradeLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //거래 날짜
    private LocalDateTime tradeDateTime;

    //종목명
    private String stockName;

    //시장 구분(NASDAQ , KOSPI)
    private String maketType;

    //매수 / 매도 구분(Buy/Sell)
    private String maketTraded;

    //매수 단가
    private Double buyPrice;
    
    //매도 단가
    private Double sellPrice;
    
    //매매 수량
    private Integer quantity;

    //수익률(매수 시 금액에서의 수익률 %)
    private Double profitRate;

    //수익금(금액)
    private Double profitAmount;

    //수수료 및 세금
    private Double fee;

    //매매사유
    @Column(length = 500)
    private String memo;
}
