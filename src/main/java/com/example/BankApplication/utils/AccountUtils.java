package com.example.BankApplication.utils;

import java.time.Year;

public class AccountUtils {

    public static final String AKAUNTI_IPO_UJUMBE = "AKAUNTI HII TAYARI IPO KWENYE KANZIDATA YETU";
    public static final String AKAUNTI_IPO_CODE ="002";
    public static final String AKAUNTI_IMETENEGEZWA_UJUMBE = "AKAUNTI IMETENGENEZWA KIKAMILIFU";
    public static final String AKAUNTI_IMETENEGEZWA_CODE ="001";
    public static final String AKAUNTI_HAIPO_UJUMBE = "AKAUNTI UNAYOTAFUTA HAIPO";
    public static final String AKAUNTI_HAIPO_CODE ="003";
    public static final String AKAUNTI_MAULIZO_IPO_UJUMBE = "TAARIFA ZA AKAUNTI";
    public static final String AKAUNTI_MAULIZO_IPO_CODE ="004";
    public static final String AKAUNTI_HAINA_PESA_UJUMBE = "SAMAHANI HAUNA SALIO LA KUTOSHA KUFANYA MUAMALA HUU";
    public static final String AKAUNTI_HAINA_PESA_CODE ="005";
    public static final String AKAUNTI_KUHAMISHA_CODE = "006";
    public static final String AKAUNTI_KUHAMISHA_UJUMBE = "HAMISHO LA PESA LIMEKAMILIKA";
    public static final String AKAUNTI_KUHUISHA_CODE = "007";
    public static final String AKAUNTI_KUHUISHA_UJUMBE ="UMEFANIKIWA KUHUISHA TAARIFA ZAKO KIKAMILIFU";
    public static final String AKAUNTI_KUINGIA_CODE = "008";
    public static final String AKAUNTI_KUINGIA_UUMBE ="UMEFANIKIWA KUINGIA";
    public static final String AKAUNTI_KUFUTA_CODE = "009";
    public static final String AKAUNTI_KUFUTA_UJUMBE ="UMEFANIKIWA KUFUTA";

    public static String accountNumberGenerator() {
        Year currentyear = Year.now();
        int min = 100000;
        int max = 999999;

        int randomNumber = (int) Math.floor(Math.random() * (max - min + 1)+ min);
        String year = String.valueOf(currentyear);
        String random = String.valueOf(randomNumber);
        StringBuilder accountNumber = new StringBuilder();
        return accountNumber.append(year).append(random).toString();
    }
}
