package p421jl;

import android.text.TextUtils;

/* JADX INFO: renamed from: jl.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C15012p {
    /* JADX INFO: renamed from: a */
    public static boolean m77571a(int i10) {
        if (i10 >= 126976 && i10 <= 129791) {
            return true;
        }
        if (i10 >= 9728 && i10 <= 10175) {
            return true;
        }
        if (i10 >= 11008 && i10 <= 11263) {
            return true;
        }
        if (i10 >= 8960 && i10 <= 9215) {
            return true;
        }
        if (i10 < 8592 || i10 > 8703) {
            return (i10 >= 65024 && i10 <= 65039) || i10 == 8205 || i10 == 8419 || i10 == 12336 || i10 == 12349 || i10 == 12951 || i10 == 12953;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m77572b(String str) {
        int iCodePointAt;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int length = str.length();
        int iCharCount = 0;
        boolean z10 = false;
        while (iCharCount < length) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt2);
            if (!Character.isWhitespace(iCodePointAt2)) {
                if (!m77571a(iCodePointAt2) && (((iCodePointAt2 < 48 || iCodePointAt2 > 57) && iCodePointAt2 != 35 && iCodePointAt2 != 42) || iCharCount >= length || ((iCodePointAt = str.codePointAt(iCharCount)) != 65039 && iCodePointAt != 8419))) {
                    return false;
                }
                z10 = true;
            }
        }
        return z10;
    }
}
