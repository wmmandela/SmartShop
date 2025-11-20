package com.example.smartstore.utils;

import java.util.Random;

public class MpesaSimulator {

    public static String generateMpesaCode() {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
        Random r = new Random();
        StringBuilder code = new StringBuilder();

        for (int i = 0; i < 10; i++) {
            code.append(alphabet.charAt(r.nextInt(alphabet.length())));
        }
        return code.toString();
    }
}
