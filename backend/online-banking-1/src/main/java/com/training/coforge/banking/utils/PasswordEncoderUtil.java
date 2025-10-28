package com.training.coforge.banking.utils;

import java.util.Base64;

public class PasswordEncoderUtil {

    public static String encode(String plainText) {
        return Base64.getEncoder().encodeToString(plainText.getBytes());
    }

    public static boolean matches(String plainText, String encoded) {
        return encode(plainText).equals(encoded);
    }
}
