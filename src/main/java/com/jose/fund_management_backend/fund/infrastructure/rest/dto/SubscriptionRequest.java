package com.jose.fund_management_backend.fund.infrastructure.rest.dto;
 
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionRequest {

    @NotEmpty(message = "El userId es obligatorio")
    private String userId;

    @NotEmpty(message = "El fundId es obligatorio")
    private String fundId;
}
