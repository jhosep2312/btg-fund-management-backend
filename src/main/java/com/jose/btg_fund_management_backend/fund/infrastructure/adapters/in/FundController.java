package com.jose.btg_fund_management_backend.fund.infrastructure.adapters.in;

import com.jose.btg_fund_management_backend.fund.domain.model.Fund;
import com.jose.btg_fund_management_backend.fund.domain.model.SubscriptionRequest;
import com.jose.btg_fund_management_backend.fund.domain.model.Transaction;
import com.jose.btg_fund_management_backend.fund.domain.ports.in.FundService;
import com.jose.btg_fund_management_backend.fund.domain.ports.out.FundRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funds")
@RequiredArgsConstructor
public class FundController {

    private final FundService fundService;
    private final FundRepositoryPort fundRepositoryPort;

    @GetMapping
    public ResponseEntity<List<Fund>> listFunds() {
        return ResponseEntity.ok(fundRepositoryPort.findAll());
    }

    @PostMapping("/subscribe")
    public ResponseEntity<Transaction> subscribe(@RequestBody SubscriptionRequest request) {
        return ResponseEntity.ok(fundService.subscribeToFund(request.getUserId(), request.getFundId()));
    }

    @PostMapping("/unsubscribe")
    public ResponseEntity<Transaction> unsubscribe(@RequestBody SubscriptionRequest request) {
        return ResponseEntity.ok(fundService.unsubscribeFromFund(request.getUserId(), request.getFundId()));
    }
}
