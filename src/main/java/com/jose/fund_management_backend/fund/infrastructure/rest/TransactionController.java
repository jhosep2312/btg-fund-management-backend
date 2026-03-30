package com.jose.fund_management_backend.fund.infrastructure.rest;

import com.jose.fund_management_backend.fund.application.ports.in.FundService;
import com.jose.fund_management_backend.fund.infrastructure.rest.dto.TransactionResponse;
import com.jose.fund_management_backend.fund.infrastructure.rest.mapper.ResponseMapper;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/transactions/v1")
@RequiredArgsConstructor
@Validated
public class TransactionController {

    private final FundService fundService;
    private final ResponseMapper responseMapper;

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getHistory(@RequestParam @NotBlank String userId) {

        log.debug("getHistory(userId = {}) ",userId);
        return ResponseEntity.ok(fundService.getTransactionHistory(userId).stream().map(responseMapper::toResponse).toList());
    }
}
