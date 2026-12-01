package p416jg;

/* JADX INFO: renamed from: jg.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C14880c {
    /* JADX INFO: renamed from: a */
    public static boolean m77247a(CharSequence charSequence, CharSequence charSequence2) {
        int iM77248b;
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
            if (cCharAt != cCharAt2 && ((iM77248b = m77248b(cCharAt)) >= 26 || iM77248b != m77248b(cCharAt2))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m77248b(char c10) {
        return (char) ((c10 | ' ') - 97);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m77249c(char c10) {
        return c10 >= 'a' && c10 <= 'z';
    }

    /* JADX INFO: renamed from: d */
    public static boolean m77250d(char c10) {
        return c10 >= 'A' && c10 <= 'Z';
    }

    /* JADX INFO: renamed from: e */
    public static String m77251e(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (m77250d(str.charAt(i10))) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (m77250d(c10)) {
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

    /* JADX INFO: renamed from: f */
    public static String m77252f(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (m77249c(str.charAt(i10))) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (m77249c(c10)) {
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
}
