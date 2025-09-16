package com.example.BankApplication.service;

import com.example.BankApplication.dto.*;
import com.example.BankApplication.model.User;

import java.util.List;

public interface UserService {
    BankResponse createAccount(UserRequest userRequest);
    BankResponse balanceEnquiry(EnquiryRequest enquiryRequest);
    String nameEnquiry(EnquiryRequest enquiryRequest);
    BankResponse accountCredit(CreditDebitRequest creditRequest);
    BankResponse accountDebit(CreditDebitRequest debitRequest);
    BankResponse transferAccount(TransferRequest transferRequest);
    BankResponse updateUser(UserRequest userRequest);
    List<User> getUser();
    BankResponse deleteUser(EnquiryRequest deleteRequest);

    BankResponse verifyUser(LoginRequest loginRequest);
}
