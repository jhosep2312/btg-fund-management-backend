package com.jose.fund_management_backend.auth.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private String id;
    private String email;
    private String password;
    private Set<Role> roles;
    private BigDecimal balance;


    public void subtractBalance(BigDecimal minimumAmount){
        this.balance = this.balance.subtract(minimumAmount);
    }
}
