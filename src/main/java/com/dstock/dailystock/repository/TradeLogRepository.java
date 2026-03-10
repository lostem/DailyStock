package com.dstock.dailystock.repository;

import com.dstock.dailystock.entity.TradeLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeLogRepository extends JpaRepository<TradeLog, Long> {

}
