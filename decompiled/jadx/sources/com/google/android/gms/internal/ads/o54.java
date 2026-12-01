package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class o54 {
    /* JADX INFO: renamed from: a */
    public static String m53735a(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (m53738d(str.charAt(i10))) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (m53738d(c10)) {
                        charArray[i10] = (char) (c10 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static String m53736b(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (m53737c(str.charAt(i10))) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (m53737c(c10)) {
                        charArray[i10] = (char) (c10 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m53737c(char c10) {
        return c10 >= 'a' && c10 <= 'z';
    }

    /* JADX INFO: renamed from: d */
    public static boolean m53738d(char c10) {
        return c10 >= 'A' && c10 <= 'Z';
    }

    /* JADX INFO: renamed from: e */
    public static boolean m53739e(CharSequence charSequence, CharSequence charSequence2) {
        char c10;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = charSequence.charAt(i10);
            char cCharAt2 = charSequence2.charAt(i10);
            if (cCharAt != cCharAt2 && ((c10 = (char) ((cCharAt | ' ') - 97)) >= 26 || c10 != ((char) ((cCharAt2 | ' ') - 97)))) {
                return false;
            }
        }
        return true;
    }
}
