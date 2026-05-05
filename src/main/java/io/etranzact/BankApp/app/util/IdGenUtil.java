package io.etranzact.BankApp.app.util;

import java.util.UUID;

public class IdGenUtil {
    private static String ACCOUNT_ID_PREFIX = "GHSEACCT";
    private static String CUSTOMER_ID_PREFIX = "EBANK";
    private static String TRANSACTION_ID_PREFIX = "EBTXN";

    private static String generateId() {
        return UUID.randomUUID().toString().toUpperCase();
    }

    public static String generateCustomerId() {
        return CUSTOMER_ID_PREFIX.concat(generateId().substring(0, 8).replace("-", ""));
    }

    public  static String generateAccountId() {
        return ACCOUNT_ID_PREFIX.concat(generateId().substring(0, 13).replace("-", ""));
    }

    public static String generateTransactionId() {
        return TRANSACTION_ID_PREFIX.concat(generateId().substring(0, 6).replace("-", ""));
    }
}
