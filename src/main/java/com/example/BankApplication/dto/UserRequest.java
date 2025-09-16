package com.example.BankApplication.dto;

import lombok.*;

import java.math.BigDecimal;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequest {
    private String firstName;
    private String lastName;
    private String otherName;
    private String gender;
    private String address;
    private String stateOfOrigin;
    private String accountType;
    private String email;
    private String password;
    private String role;
    private String phoneNumber;
    private String alternativePhoneNumber;

}
