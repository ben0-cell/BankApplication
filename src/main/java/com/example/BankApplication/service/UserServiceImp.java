package com.example.BankApplication.service;

import com.example.BankApplication.dto.*;
import com.example.BankApplication.model.User;
import com.example.BankApplication.repository.UserRepository;
import com.example.BankApplication.utils.AccountUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    private BCryptPasswordEncoder encoder1;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private EmailService emailService;
    @Autowired
    private AuthenticationManager authManager;


    @Override
    public BankResponse createAccount(UserRequest userRequest) {
        if(userRepository.existsByEmail(userRequest.getEmail())) {
            return BankResponse.builder()
                    .responseCode(AccountUtils.AKAUNTI_IPO_CODE)
                    .responseMessage(AccountUtils.AKAUNTI_IPO_UJUMBE)
                    .accountInfo(null)
                    .build();
        }
        User newUser = User.builder()
                .firstName(userRequest.getFirstName())
                .lastName(userRequest.getLastName())
                .otherName(userRequest.getOtherName())
                .gender(userRequest.getGender())
                .address(userRequest.getAddress())
                .accountType(userRequest.getAccountType())
                .stateOfOrigin(userRequest.getStateOfOrigin())
                .accountNumber(AccountUtils.accountNumberGenerator())
                .accountType(userRequest.getAccountType())
                .accountBalance(BigDecimal.ZERO)
                .email(userRequest.getEmail())
                .password(encoder1.encode(userRequest.getPassword()))
                .role(userRequest.getRole())
                .phoneNumber(String.valueOf(userRequest.getPhoneNumber()))
                .alternativePhoneNumber(String.valueOf(userRequest.getAlternativePhoneNumber()))
                .accountStatus("ACTIVE")
                .build();
        User savedUser = userRepository.save(newUser);
        EmailDetails emailDetails = EmailDetails.builder()
                .recipient(savedUser.getEmail())
                .subject("AKAUNTI YA VIKOBA BANK")
                .messageBody(" Habari, "+savedUser.getFirstName()+ " hongera umefanikiwa kutengeneza akaunti yako"+
                        "\n Taarifa za Akaunti yako"+
                        "\n Jina la Akaunti: "+savedUser.getFirstName()+" "+savedUser.getLastName()+
                        "\n Namba ya Akaunti: "+savedUser.getAccountNumber()+
                        "\n Salio lako Akaunti yako ni: "+savedUser.getAccountBalance()+
                        "\n ASANTE KWA KUCHAGUA VIKOBA BANK")
                .build();
        emailService.sendEmail(emailDetails);
        return BankResponse.builder()
                .responseCode(AccountUtils.AKAUNTI_IMETENEGEZWA_CODE)
                .responseMessage(AccountUtils.AKAUNTI_IMETENEGEZWA_UJUMBE)
                .accountInfo(AccountInfo.builder()
                        .accountName(savedUser.getFirstName()+" "+savedUser.getLastName()+" "+savedUser.getOtherName())
                        .accountNumber(savedUser.getAccountNumber())
                        .accountType(savedUser.getAccountType())
                        .accountBalance(savedUser.getAccountBalance())
                        .accountStatus(savedUser.getAccountStatus())
                        .build())
                .build();
    }

    @Override
    public BankResponse balanceEnquiry(EnquiryRequest enquiryRequest) {
        boolean isAccountExist = userRepository.existsByAccountNumber(enquiryRequest.getAccountNumber());
        System.out.println("System is ready " + isAccountExist);
        if(!isAccountExist){
            return BankResponse.builder()
                    .responseCode(AccountUtils.AKAUNTI_HAIPO_CODE)
                    .responseMessage(AccountUtils.AKAUNTI_HAIPO_UJUMBE)
                    .accountInfo(null)
                    .build();
        }
        User balanceUser = userRepository.findByAccountNumber(enquiryRequest.getAccountNumber());
        return BankResponse.builder()
                .responseCode(AccountUtils.AKAUNTI_MAULIZO_IPO_CODE)
                .responseMessage(AccountUtils.AKAUNTI_MAULIZO_IPO_UJUMBE)
                .accountInfo(AccountInfo.builder()
                        .accountName(balanceUser.getFirstName()+" "+balanceUser.getLastName()+" "+balanceUser.getOtherName())
                        .accountNumber(enquiryRequest.getAccountNumber())
                        .accountBalance(balanceUser.getAccountBalance())
                        .accountType(balanceUser.getAccountType())
                        .accountStatus(balanceUser.getAccountStatus())
                        .build())
                .build();
    }

    @Override
    public String nameEnquiry(EnquiryRequest enquiryRequest) {
        boolean isAccountExist = userRepository.existsByAccountNumber(enquiryRequest.getAccountNumber());
        if(!isAccountExist){
            return AccountUtils.AKAUNTI_HAIPO_UJUMBE;
        }
        User nameUser = userRepository.findByAccountNumber(enquiryRequest.getAccountNumber());
        return nameUser.getFirstName()+" "+nameUser.getLastName()+" "+nameUser.getOtherName();
    }

    @Override
    public BankResponse accountCredit(CreditDebitRequest creditRequest) {
        boolean isAccountExist = userRepository.existsByAccountNumber(creditRequest.getAccountNumber());
        if(!isAccountExist){
            return BankResponse.builder()
                    .responseCode(AccountUtils.AKAUNTI_HAIPO_CODE)
                    .responseMessage(AccountUtils.AKAUNTI_HAIPO_UJUMBE)
                    .accountInfo(null)
                    .build();
        }
        User creditUser = userRepository.findByAccountNumber(creditRequest.getAccountNumber());
        creditUser.setAccountBalance(creditUser.getAccountBalance().add(creditRequest.getAmount()));
        userRepository.save(creditUser);

        //Send email Alert
        EmailDetails creditAlert = EmailDetails.builder()
                .recipient(creditUser.getEmail())
                .messageBody("Habari"+" "+creditUser.getFirstName()+" "+"Kiasi cha "+creditRequest.getAmount()+
                        "kimeongezwa kwenye Akaunti yako."+
                        "\nSalio la Akaunti yako ni: "+creditUser.getAccountBalance()+
                        "\nASANTE KWA KUCHAGUA VIKOBA BANK")
                .build();
           emailService.sendEmail(creditAlert);
        return BankResponse.builder()
                .responseCode(AccountUtils.AKAUNTI_MAULIZO_IPO_CODE)
                .responseMessage(AccountUtils.AKAUNTI_MAULIZO_IPO_UJUMBE)
                .accountInfo(AccountInfo.builder()
                        .accountName(creditUser.getFirstName()+" "+creditUser.getLastName()+" "+creditUser.getOtherName())
                        .accountNumber(creditRequest.getAccountNumber())
                        .accountBalance(creditUser.getAccountBalance())
                        .accountType(creditUser.getAccountType())
                        .accountStatus(creditUser.getAccountStatus())

                        .build())
                .build();

    }

    @Override
    public BankResponse accountDebit(CreditDebitRequest debitRequest) {
        boolean isAccountExist = userRepository.existsByAccountNumber(debitRequest.getAccountNumber());
        if(!isAccountExist){
            return BankResponse.builder()
                    .responseCode(AccountUtils.AKAUNTI_HAIPO_CODE)
                    .responseMessage(AccountUtils.AKAUNTI_HAIPO_UJUMBE)
                    .accountInfo(null)
                    .build();

    }
        User debitUser = userRepository.findByAccountNumber(debitRequest.getAccountNumber());
//        BigInteger availableBalance = debitUser.getAccountBalance().toBigInteger();
//        BigInteger debitAmount =debitRequest.getAmount().toBigInteger();
//        if(availableBalance.intValue() < debitAmount.intValue())

        if(debitRequest.getAmount().compareTo(debitUser.getAccountBalance())>0){
            return BankResponse.builder()
                    .responseCode(AccountUtils.AKAUNTI_HAINA_PESA_CODE)
                    .responseMessage(AccountUtils.AKAUNTI_HAINA_PESA_UJUMBE)
                    .accountInfo(AccountInfo.builder()
                            .accountBalance(debitUser.getAccountBalance())
                            .build())
                    .build();
        }

        else{
            debitUser.setAccountBalance(debitUser.getAccountBalance().subtract(debitRequest.getAmount()));
            userRepository.save(debitUser);
            BankResponse.builder()
                    .responseCode(AccountUtils.AKAUNTI_MAULIZO_IPO_CODE)
                    .responseMessage(AccountUtils.AKAUNTI_MAULIZO_IPO_UJUMBE)
                    .accountInfo(AccountInfo.builder()
                            .accountNumber(debitRequest.getAccountNumber())
                            .accountName(debitUser.getFirstName()+" "+debitUser.getLastName())
                            .accountBalance(debitUser.getAccountBalance())
                            .build())
                    .build();
            //Send email Alert
            EmailDetails debitAlert = EmailDetails.builder()
                    .recipient(debitUser.getEmail())
                    .messageBody("Habari"+" "+debitUser.getFirstName()+" "+"Kiasi cha "+debitRequest.getAmount()+" "+
                            "kimetolewa kwenye Akaunti yako."+
                            "\nSalio la Akaunti yako ni: "+debitUser.getAccountBalance()+
                            "\nASANTE KWA KUCHAGUA VIKOBA BANK")
                    .build();
            emailService.sendEmail(debitAlert);
            return BankResponse.builder()
                    .responseMessage("umefanikiwa kutoa pesa kikamilifu")
                    .build();

        }
    }

    @Override
    public BankResponse transferAccount(TransferRequest transferRequest) {
        boolean isDestinationAccountExists = userRepository.existsByAccountNumber(transferRequest.getDestinationAccountNumber());
        if(!isDestinationAccountExists){
            return BankResponse.builder()
                    .responseCode(AccountUtils.AKAUNTI_HAIPO_CODE)
                    .responseMessage(AccountUtils.AKAUNTI_HAIPO_UJUMBE)
                    .accountInfo(null)
                    .build();
        }
        User sourceAccountUser = userRepository.findByAccountNumber(transferRequest.getSourceAccountNumber());
         if(transferRequest.getAmount().compareTo(sourceAccountUser.getAccountBalance()) >0){
             return BankResponse.builder()
                     .responseMessage("SALIO HALITOSHI KUFANYA MUAMALA HUU")
                     .accountInfo(null)
                     .build();
         }
         sourceAccountUser.setAccountBalance(sourceAccountUser.getAccountBalance().subtract(transferRequest.getAmount()));
         userRepository.save(sourceAccountUser);

         User destinationAccountUser = userRepository.findByAccountNumber(transferRequest.getDestinationAccountNumber());
         destinationAccountUser.setAccountBalance(destinationAccountUser.getAccountBalance().add(transferRequest.getAmount()));
         userRepository.save(destinationAccountUser);

         EmailDetails transferAlert = EmailDetails.builder()
                 .recipient(destinationAccountUser.getEmail())
                 .messageBody("Habari"+" "+destinationAccountUser.getFirstName()+" "+"Kiasi cha "+transferRequest.getAmount()+" "+
                         "kimewekwa kwenye Akaunti yako."+" "+"Kutoka kwa"+" "+sourceAccountUser.getAccountNumber()+ " "+sourceAccountUser.getFirstName() +" "+sourceAccountUser.getLastName()+
                                 "\nSalio la Akaunti yako ni: "+destinationAccountUser.getAccountBalance()+
                                 "\nASANTE KWA KUCHAGUA VIKOBA BANK")
                 .build();
         emailService.sendEmail(transferAlert);
         return BankResponse.builder()
                 .responseCode(AccountUtils.AKAUNTI_KUHAMISHA_CODE)
                 .responseMessage(AccountUtils.AKAUNTI_KUHAMISHA_UJUMBE)
                 .accountInfo(null)
                 .build();
    }

    @Override
    public BankResponse updateUser(UserRequest userRequest) {
        boolean isAccountExist = userRepository.existsByEmail(userRequest.getEmail());
        if (!isAccountExist) {
            return BankResponse.builder()
                    .responseCode(AccountUtils.AKAUNTI_HAIPO_CODE)
                    .responseMessage(AccountUtils.AKAUNTI_HAIPO_UJUMBE)
                    .accountInfo(null)
                    .build();
        }
        User updatedUser = userRepository.findByEmail(userRequest.getEmail());
        if (updatedUser != null){
            updatedUser.setFirstName(userRequest.getFirstName());
            updatedUser.setLastName(userRequest.getLastName());
            updatedUser.setOtherName(userRequest.getOtherName());
            updatedUser.setGender(userRequest.getGender());
            updatedUser.setAddress(userRequest.getAddress());
            updatedUser.setStateOfOrigin(userRequest.getStateOfOrigin());
            updatedUser.setEmail(userRequest.getEmail());
            updatedUser.setPassword(encoder1.encode(userRequest.getPassword()));
            updatedUser.setRole(userRequest.getRole());
            updatedUser.setPhoneNumber(userRequest.getPhoneNumber());
            updatedUser.setAlternativePhoneNumber(userRequest.getAlternativePhoneNumber());
        }
        userRepository.save(updatedUser);
        return BankResponse.builder()
                .responseCode(AccountUtils.AKAUNTI_KUHUISHA_CODE)
                .responseMessage(AccountUtils.AKAUNTI_KUHUISHA_UJUMBE)
                .build();
    }

    @Override
    public List<User> getUser() {
        return userRepository.findAll();
    }

    @Override
    public BankResponse deleteUser(EnquiryRequest deleteRequest) {
        boolean isAccountExist = userRepository.existsByAccountNumber(deleteRequest.getAccountNumber());
        if(!isAccountExist){
            return BankResponse.builder()
                    .responseCode(AccountUtils.AKAUNTI_HAIPO_CODE)
                    .responseMessage(AccountUtils.AKAUNTI_HAIPO_UJUMBE)
                    .build();
        }

        User deletedUser = userRepository.findByAccountNumber(deleteRequest.getAccountNumber());
       userRepository.delete(deletedUser);
        return BankResponse.builder()
                .responseCode(AccountUtils.AKAUNTI_KUFUTA_CODE)
                .responseMessage(AccountUtils.AKAUNTI_KUFUTA_UJUMBE)
                .build();
    }

    @Override
    public BankResponse verifyUser(LoginRequest loginRequest) {
     Authentication authentication =
             authManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

        if(!authentication.isAuthenticated()){
            return BankResponse.builder()
                    .responseCode(AccountUtils.AKAUNTI_HAIPO_CODE)
                    .responseMessage(AccountUtils.AKAUNTI_HAIPO_UJUMBE)
                    .build();
        }
        return BankResponse.builder()
                .responseCode(AccountUtils.AKAUNTI_KUINGIA_CODE)
                .responseMessage(AccountUtils.AKAUNTI_KUINGIA_UUMBE)
                .build();

    }
}
