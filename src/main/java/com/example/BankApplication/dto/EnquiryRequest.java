package com.example.BankApplication.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class EnquiryRequest {
    private String accountNumber;

}
