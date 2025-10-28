package com.training.coforge.banking.utils;

public class UpiIdGenerator {

    public static String generateUpiId(String firstName, String lastName) {
        String uniqueSuffix = String.valueOf((int) (Math.random() * 9000 + 1000));
        return (firstName + "." + lastName + uniqueSuffix + "@bank").toLowerCase();
    }
}
