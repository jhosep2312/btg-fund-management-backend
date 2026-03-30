package com.jose.fund_management_backend.fund.infraestructure.rest;

import com.jose.fund_management_backend.fund.application.ports.in.FundService;
import com.jose.fund_management_backend.fund.domain.model.Fund;
import com.jose.fund_management_backend.fund.domain.model.Transaction;
import com.jose.fund_management_backend.fund.domain.model.TransactionType;
import com.jose.fund_management_backend.fund.infrastructure.rest.FundController;
import com.jose.fund_management_backend.fund.infrastructure.rest.dto.FundResponse;
import com.jose.fund_management_backend.fund.infrastructure.rest.dto.SubscriptionRequest;
import com.jose.fund_management_backend.fund.infrastructure.rest.dto.TransactionResponse;
import com.jose.fund_management_backend.fund.infrastructure.rest.mapper.ResponseMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FundControllerTest {

    @Mock
    private FundService fundService;

    @Mock
    private ResponseMapper responseMapper;

    @InjectMocks
    private FundController fundController;

    @Test
    void givenExistingFunds_whenListFunds_thenReturnMappedFunds() {
        // given
        Fund fund1 = Fund.builder().id("fund-1").name("Fund 1").build();
        Fund fund2 = Fund.builder().id("fund-2").name("Fund 2").build();

        FundResponse response1 = FundResponse.builder().id("fund-1").name("Fund 1").build();
        FundResponse response2 = FundResponse.builder().id("fund-2").name("Fund 2").build();

        when(fundService.findAllFunds()).thenReturn(List.of(fund1, fund2));
        when(responseMapper.toResponse(fund1)).thenReturn(response1);
        when(responseMapper.toResponse(fund2)).thenReturn(response2);

        // when
        ResponseEntity<List<FundResponse>> result = fundController.listFunds();

        // then
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertNotNull(result.getBody());
        assertEquals(2, result.getBody().size());
        assertEquals("fund-1", result.getBody().get(0).getId());
        assertEquals("Fund 1", result.getBody().get(0).getName());
        assertEquals("fund-2", result.getBody().get(1).getId());
        assertEquals("Fund 2", result.getBody().get(1).getName());

        verify(fundService).findAllFunds();
        verify(responseMapper).toResponse(fund1);
        verify(responseMapper).toResponse(fund2);
        verifyNoMoreInteractions(fundService, responseMapper);
    }

    @Test
    void givenSubscriptionRequest_whenSubscribe_thenReturnMappedTransaction() {
        // given
        SubscriptionRequest request = SubscriptionRequest.builder()
                .userId("user-1")
                .fundId("fund-1")
                .build();

        Transaction transaction = Transaction.builder()
                .id("tx-1")
                .userId("user-1")
                .fundId("fund-1")
                .type(TransactionType.SUBSCRIBE)
                .amount(new BigDecimal("500000"))
                .date(LocalDateTime.of(2026, 3, 30, 13, 0))
                .build();

        TransactionResponse response = TransactionResponse.builder()
                .id("tx-1")
                .userId("user-1")
                .fundId("fund-1")
                .type(TransactionType.SUBSCRIBE)
                .amount(new BigDecimal("500000"))
                .date(LocalDateTime.of(2026, 3, 30, 13, 0))
                .build();

        when(fundService.subscribeToFund("user-1", "fund-1")).thenReturn(transaction);
        when(responseMapper.toResponse(transaction)).thenReturn(response);

        // when
        ResponseEntity<TransactionResponse> result = fundController.subscribe(request);

        // then
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertNotNull(result.getBody());
        assertEquals("tx-1", result.getBody().getId());
        assertEquals("user-1", result.getBody().getUserId());
        assertEquals("fund-1", result.getBody().getFundId());
        assertEquals(TransactionType.SUBSCRIBE, result.getBody().getType());
        assertEquals(new BigDecimal("500000"), result.getBody().getAmount());

        verify(fundService).subscribeToFund("user-1", "fund-1");
        verify(responseMapper).toResponse(transaction);
        verifyNoMoreInteractions(fundService, responseMapper);
    }

    @Test
    void givenSubscriptionRequest_whenUnsubscribe_thenReturnMappedTransaction() {
        // given
        SubscriptionRequest request = SubscriptionRequest.builder()
                .userId("user-1")
                .fundId("fund-1")
                .build();

        Transaction transaction = Transaction.builder()
                .id("tx-2")
                .userId("user-1")
                .fundId("fund-1")
                .type(TransactionType.UNSUBSCRIBE)
                .amount(new BigDecimal("500000"))
                .date(LocalDateTime.of(2026, 3, 30, 13, 30))
                .build();

        TransactionResponse response = TransactionResponse.builder()
                .id("tx-2")
                .userId("user-1")
                .fundId("fund-1")
                .type(TransactionType.UNSUBSCRIBE)
                .amount(new BigDecimal("500000"))
                .date(LocalDateTime.of(2026, 3, 30, 13, 30))
                .build();

        when(fundService.unsubscribeFromFund("user-1", "fund-1")).thenReturn(transaction);
        when(responseMapper.toResponse(transaction)).thenReturn(response);

        // when
        ResponseEntity<TransactionResponse> result = fundController.unsubscribe(request);

        // then
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertNotNull(result.getBody());
        assertEquals("tx-2", result.getBody().getId());
        assertEquals("user-1", result.getBody().getUserId());
        assertEquals("fund-1", result.getBody().getFundId());
        assertEquals(TransactionType.UNSUBSCRIBE, result.getBody().getType());
        assertEquals(new BigDecimal("500000"), result.getBody().getAmount());

        verify(fundService).unsubscribeFromFund("user-1", "fund-1");
        verify(responseMapper).toResponse(transaction);
        verifyNoMoreInteractions(fundService, responseMapper);
    }
}
