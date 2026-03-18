package com.jose.btg_fund_management_backend.fund.infrastructure.adapters.in;

import com.jose.btg_fund_management_backend.fund.domain.model.Transaction;
import com.jose.btg_fund_management_backend.fund.domain.ports.in.FundService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final FundService fundService;

    @GetMapping
    public ResponseEntity<List<Transaction>> getHistory(@RequestParam String userId) {
        return ResponseEntity.ok(fundService.getTransactionHistory(userId));
    }
}
