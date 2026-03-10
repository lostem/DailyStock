package com.dstock.dailystock.service;

import com.dstock.dailystock.entity.TradeLog;
import com.dstock.dailystock.repository.TradeLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaradeLogService {

    //1. 부품 Repository를 준비함
    private final TradeLogRepository tradeLogRepository;

    //2. 저장 로직 만들기
    public TradeLog save(TradeLog log) {
        //매매일지 데이터 들어옴 매도수량 매도가격 수익률계산 수익률 계산된거 DB에 저장
        if(log.getBuyPrice() > 0 && log.getQuantity() != null) {
//            profitRate = (log.getSellPrice() - log.getBuyPrice()) / log.getBuyPrice() * 100;
//            double profitRate = new double profiteRate;
        }
        return log;

    //3. 수정 로직 만들기


    //4. 삭제 로직 만들기

    }
}
