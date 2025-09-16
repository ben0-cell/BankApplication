package com.example.BankApplication.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Builder
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String firstName;
    private String lastName;
    private String otherName;
    private String gender;
    private String address;
    private String stateOfOrigin;
    private String accountNumber;
    private String accountType;
    private BigDecimal accountBalance;
    private String email;
    private String password;
    private String role;
    private String phoneNumber;
    private String alternativePhoneNumber;
    private String accountStatus;
    @CreationTimestamp
    private LocalDateTime craetedOn;
    @UpdateTimestamp
    private LocalDateTime modifiedOn;

}
