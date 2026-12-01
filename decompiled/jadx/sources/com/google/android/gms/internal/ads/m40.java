package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes4.dex */
public final class m40 extends n40 {
    /* JADX INFO: renamed from: b */
    public static final String m52630b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < str.length() && str.charAt(i11) == ',') {
            i11++;
        }
        while (length > 0) {
            int i12 = length - 1;
            if (str.charAt(i12) != ',') {
                break;
            }
            length = i12;
        }
        if (length < i11) {
            return null;
        }
        if (i11 != 0) {
            i10 = i11;
        } else if (length == str.length()) {
            return str;
        }
        return str.substring(i10, length);
    }

    @Override // com.google.android.gms.internal.ads.n40
    /* JADX INFO: renamed from: a */
    public final String mo51100a(String str, String str2) {
        String strM52630b = m52630b(str);
        String strM52630b2 = m52630b(str2);
        if (TextUtils.isEmpty(strM52630b)) {
            return strM52630b2;
        }
        if (TextUtils.isEmpty(strM52630b2)) {
            return strM52630b;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM52630b).length() + 1 + String.valueOf(strM52630b2).length());
        sb2.append(strM52630b);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(strM52630b2);
        return sb2.toString();
    }
}
