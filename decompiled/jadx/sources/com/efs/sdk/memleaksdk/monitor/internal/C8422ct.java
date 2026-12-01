package com.efs.sdk.memleaksdk.monitor.internal;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ct */
/* JADX INFO: loaded from: classes3.dex */
public final class C8422ct {

    /* JADX INFO: renamed from: a */
    public static final Charset f41055a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        charsetForName.getClass();
        f41055a = charsetForName;
    }

    /* JADX INFO: renamed from: a */
    private static final String m44535a(String str, String str2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.update(m44536b(str));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(Integer.toHexString(b10 & 255));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError("Unable to construct MessageDigest for " + str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m44536b(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(f41055a);
        bytes.getClass();
        return bytes;
    }

    /* JADX INFO: renamed from: a */
    public static final String m44533a(String str) {
        str.getClass();
        return m44535a(str, McElieceCCA2KeyGenParameterSpec.SHA1);
    }

    /* JADX INFO: renamed from: a */
    public static final String m44534a(String str, char c10) {
        str.getClass();
        int iM93927r0 = C19614g0.m93927r0(str, c10, 0, false, 6, null);
        return iM93927r0 == -1 ? str : str.substring(iM93927r0 + 1);
    }
}
