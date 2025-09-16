package com.example.BankApplication.dto;

import lombok.*;

import java.math.BigDecimal;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class AccountInfo {
    private String accountName;
    private String accountNumber;
    private BigDecimal accountBalance;
    private String accountType;
    private String accountStatus;
}
