package com.jose.fund_management_backend.fund.infrastructure.rest;

import com.jose.fund_management_backend.fund.infrastructure.rest.dto.FundResponse;
import com.jose.fund_management_backend.fund.infrastructure.rest.dto.SubscriptionRequest;
import com.jose.fund_management_backend.fund.application.ports.in.FundService;
import com.jose.fund_management_backend.fund.infrastructure.rest.dto.TransactionResponse;
import com.jose.fund_management_backend.fund.infrastructure.rest.mapper.ResponseMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/funds/v1")
@RequiredArgsConstructor
public class FundController {

    private final FundService fundService;
    private final ResponseMapper responseMapper;

    @GetMapping
    public ResponseEntity<List<FundResponse>> listFunds() {
        log.debug("action = listFunds()");
        return ResponseEntity.ok(fundService.findAllFunds().stream().map(responseMapper::toResponse).toList());
    }

    @PostMapping("/subscribe")
    public ResponseEntity<TransactionResponse> subscribe(@Valid @RequestBody SubscriptionRequest request) {
        log.debug("action = subscribe({})",request);
        return ResponseEntity.ok(responseMapper.toResponse(fundService.subscribeToFund(request.getUserId(), request.getFundId())));
    }

    @PostMapping("/unsubscribe")
    public ResponseEntity<TransactionResponse> unsubscribe(@Valid @RequestBody SubscriptionRequest request) {
        log.debug("action = unsubscribe({})",request);
        return ResponseEntity.ok(responseMapper.toResponse(fundService.unsubscribeFromFund(request.getUserId(), request.getFundId())));
    }
}
