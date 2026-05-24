package com.daqiao.ec.util;

import java.util.Random;

public class TextUtil {

    public static String generateCode(int length) {
        String str = "0123456789";
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < 4; i++) {
            char ch = str.charAt(new Random().nextInt(str.length()));
            sb.append(ch);
        }
        return sb.toString();
    }
}
