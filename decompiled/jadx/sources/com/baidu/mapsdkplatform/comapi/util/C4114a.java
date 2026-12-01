package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.os.Build;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4114a {

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static String m17838a(byte[] bArr) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            StringBuilder sb2 = new StringBuilder(bArr.length * 2);
            for (int i10 = 0; i10 < bArr.length; i10++) {
                sb2.append(cArr[(bArr[i10] & 240) >> 4]);
                sb2.append(cArr[bArr[i10] & 15]);
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m17835a(Context context, String str) {
        String strM17836a;
        try {
            strM17836a = m17836a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream((Build.VERSION.SDK_INT >= 28 ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory() : context.getPackageManager().getPackageInfo(str, 64).signatures)[0].toByteArray())));
        } catch (Exception e10) {
            e10.printStackTrace();
            strM17836a = "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < strM17836a.length(); i10++) {
            stringBuffer.append(strM17836a.charAt(i10));
            if (i10 > 0 && i10 % 2 == 1 && i10 < strM17836a.length() - 1) {
                stringBuffer.append(SystemInfoUtil.COLON);
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m17834a(Context context) {
        String packageName = context.getPackageName();
        return m17835a(context, packageName) + ";" + packageName;
    }

    /* JADX INFO: renamed from: a */
    public static String m17836a(X509Certificate x509Certificate) {
        try {
            return a.m17838a(m17837a(x509Certificate.getEncoded()));
        } catch (CertificateEncodingException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m17837a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA1").digest(bArr);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
