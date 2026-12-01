package com.jieli.component.utils;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class StringUtil {
    public static boolean isAllLetter(String str) {
        return str.matches("[a-zA-Z]+");
    }

    public static boolean isAllLetterAndNum(String str) {
        return str.matches("[a-zA-Z0-9]+");
    }

    public static String removeAllMark(String str) {
        return Pattern.compile("[`~!@#$%^&*()+=|{}':;',\\[\\].<>/?~！@#￥%……& ;*（）_——+|{}【】‘；：”“’。，、？-]").matcher(str).replaceAll("").trim();
    }

    public static String splitAndFilterString(String str, int i10) {
        if (str == null || str.trim().equals("")) {
            return "";
        }
        String strReplaceAll = str.replaceAll("\\&[a-zA-Z]{1,10};", "").replaceAll("<[^>]*>", "").replaceAll("[(/>)<]", "");
        return strReplaceAll.length() <= i10 ? strReplaceAll : strReplaceAll.substring(0, i10).concat("......");
    }
}
