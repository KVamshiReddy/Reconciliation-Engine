package com.drivewealth.Reconciliation_Engine.reconciliation.api;

import com.drivewealth.Reconciliation_Engine.trade.TradeEvent;
import com.drivewealth.Reconciliation_Engine.trade.TradeSimulator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/trades")
@RequiredArgsConstructor
@Slf4j
public class TradeController {

    private final TradeSimulator tradeSimulator;

    @PostMapping("/simulate")
    public ResponseEntity<TradeEvent> simulateTrade() {
        log.info("Simulating a trade event");
        return ResponseEntity.ok(tradeSimulator.generateAndRecord());
    }

    @PostMapping("/simulate/batch")
    public ResponseEntity<Map<String, Object>> simulateBatch(@RequestParam(defaultValue = "10") int count) {
        log.info("Simulating {} trade events", count);
        for (int i = 0; i < count; i++) {
            tradeSimulator.generateAndRecord();
        }
        return ResponseEntity.ok(Map.of(
                "recorded", count,
                "message", "Recorded " + count + " trade events to the ledger"));
    }
}
