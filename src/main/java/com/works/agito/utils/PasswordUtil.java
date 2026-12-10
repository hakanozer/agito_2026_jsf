package com.works.agito.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordUtil {

    private static final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder(12);

    // Şifreyi hash et
    public static String encrypt(String password) {
        return encoder.encode(password);
    }

    // Girilen şifreyi veritabanındaki hash ile karşılaştır
    public static boolean verify(
            String password,
            String hashedPassword) {

        return encoder.matches(password, hashedPassword);
    }
}
