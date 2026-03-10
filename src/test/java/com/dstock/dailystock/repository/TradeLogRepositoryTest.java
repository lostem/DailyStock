package com.dstock.dailystock.repository;

import com.dstock.dailystock.entity.TradeLog;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

// 1. 스프링 부트 기능을 다 쓰겠다는 어노테이션 달기
@SpringBootTest
class TradeLogRepositoryTest {
    // 2. 레포지토리를 자동으로 가져오도록 설정하기 (@Autowired)
    // 레포지토리 장비 가져와라 라고 선언
    @Autowired
    TradeLogRepository tradeLogRepository;

    // 3. 테스트용 메서드 만들기 (@Test)
    @Test
    public void buy(){
        // 4. [준비   ] 저장할 데이터 객체 하나 만들기
        TradeLog td = new TradeLog();
        td.setMaketType("KOSPI");
        td.setStockName("삼성전자");
        td.setQuantity(10);
        td.setBuyPrice(180000.00);
        td.setTradeDateTime(LocalDateTime.now());

        // 5. [실행] 드디어 매수 버튼 클릭! (DB 저장)
        TradeLog savedTd = tradeLogRepository.save(td);

        // 6. [검증] 영수증에 '삼성전자'가 적혀 있는지 확인
        assertEquals("삼성전자", savedTd.getStockName());

        // 보너스: DB가 자동으로 부여한 번호(ID) 확인하기
        System.out.println("저장된 매매번호: " + savedTd.getId());
    }


}