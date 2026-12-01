package com.watchchat.whatsapp.sdk;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class WaChatIds {
    public static String canonicalSender(String str) {
        return str == null ? "" : str.replaceFirst("^([1-9][0-9]*):[0-9]+@(s\\.whatsapp\\.net|lid)$", "$1@$2");
    }

    public static String fallbackLabel(String str) {
        if (str == null || str.isEmpty()) {
            return "未知身份";
        }
        return str.endsWith("@lid") ? str.concat("（手机号身份尚未解析）") : str;
    }

    public static boolean isChat(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("[1-9][0-9]*@(s\\.whatsapp\\.net|lid)") || str.matches("[0-9]+(?:-[0-9]+)*@g\\.us");
    }

    public static String preferredContact(String str, List<String> list) {
        if ((str == null || !str.endsWith("@s.whatsapp.net")) && list != null) {
            for (String str2 : list) {
                if (str2 != null && str2.matches("[0-9]{5,20}@s\\.whatsapp\\.net")) {
                    return str2;
                }
            }
        }
        return str;
    }
}
