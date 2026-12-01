package com.baidu.lbsapi.auth;

import com.baidu.p057b.p065d.C3573d;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C3628q {
    /* JADX INFO: renamed from: a */
    public static String m15664a(byte[] bArr, String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (z10) {
                hexString = hexString.toUpperCase();
            }
            if (hexString.length() == 1) {
                sb2.append("0");
            }
            sb2.append(hexString);
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m15665a(byte[] bArr, boolean z10) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return m15664a(messageDigest.digest(), "", z10);
        } catch (NoSuchAlgorithmException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }
}
