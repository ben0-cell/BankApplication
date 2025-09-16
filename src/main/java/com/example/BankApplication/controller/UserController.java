package com.example.BankApplication.controller;

import com.example.BankApplication.dto.*;
import com.example.BankApplication.model.User;
import com.example.BankApplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("register_account")
    public BankResponse createAccount(@RequestBody UserRequest userRequest) {
        return userService.createAccount(userRequest);
    }
    @GetMapping("balanceEnquiry")
    public BankResponse balanceEnquiry(@RequestBody EnquiryRequest enquiryRequest) {
        return userService.balanceEnquiry(enquiryRequest);
    }

    @GetMapping("nameEnquiry")
    String nameEnquiry(@RequestBody EnquiryRequest enquiryRequest) {
       return userService.nameEnquiry(enquiryRequest);

    }

    @PostMapping("creditAccount")
    public BankResponse accountCredit(@RequestBody CreditDebitRequest creditRequest){
        return userService.accountCredit(creditRequest);
    }

    @PostMapping("debitAccount")
    public BankResponse accountDebit(@RequestBody CreditDebitRequest creditRequest){
        return userService.accountDebit(creditRequest);
    }
    @PostMapping("transferAccount")
    public BankResponse transferAccount(@RequestBody TransferRequest transferRequest){
        return userService.transferAccount(transferRequest);
    }
    @GetMapping("user")
    public List<User> getUser(){
        return userService.getUser();
    }

    @PutMapping("updateUser")
    public BankResponse updateUser(@RequestBody UserRequest userRequest){
        return userService.updateUser(userRequest);
    }

    @PostMapping("login")
    public BankResponse verifyUser(@RequestBody LoginRequest loginRequest){
        return userService.verifyUser(loginRequest);
    }

    @DeleteMapping("deleteUser")
    public BankResponse deleteUser(@RequestBody EnquiryRequest deleteRequest){
        return userService.deleteUser(deleteRequest);
    }

}
