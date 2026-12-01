package com.baidu.lbsapi.auth;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.d */
/* JADX INFO: loaded from: classes2.dex */
class C3615d {

    /* JADX INFO: renamed from: com.baidu.lbsapi.auth.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static String m15635a(byte[] bArr) {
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
    private static String m15630a(Context context, String str) {
        StringBuilder sb2;
        String strM15631a;
        Signature[] apkContentsSigners;
        SigningInfo signingInfo;
        try {
            if (Build.VERSION.SDK_INT < 28 || (signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo) == null) {
                PackageManager packageManager = context.getPackageManager();
                apkContentsSigners = packageManager.getPackageInfo(str, 64).signatures;
            } else {
                apkContentsSigners = signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory();
            }
            strM15631a = m15631a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(apkContentsSigners[0].toByteArray())));
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            sb2 = new StringBuilder("getFingerPrint：");
            sb2.append(e.toString());
            C3613b.m15622a(sb2.toString());
            strM15631a = "";
        } catch (CertificateException e11) {
            e = e11;
            sb2 = new StringBuilder("getFingerPrint：");
            sb2.append(e.toString());
            C3613b.m15622a(sb2.toString());
            strM15631a = "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (strM15631a != null) {
            for (int i10 = 0; i10 < strM15631a.length(); i10++) {
                stringBuffer.append(strM15631a.charAt(i10));
                if (i10 > 0 && i10 % 2 == 1 && i10 < strM15631a.length() - 1) {
                    stringBuffer.append(SystemInfoUtil.COLON);
                }
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: b */
    private static String[] m15634b(Context context, String str) {
        String[] strArr;
        StringBuilder sb2;
        Signature[] apkContentsSigners;
        SigningInfo signingInfo;
        String[] strArr2 = null;
        try {
            if (Build.VERSION.SDK_INT < 28 || (signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo) == null) {
                PackageManager packageManager = context.getPackageManager();
                apkContentsSigners = packageManager.getPackageInfo(str, 64).signatures;
            } else {
                apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
            }
            if (apkContentsSigners == null || apkContentsSigners.length <= 0) {
                strArr = null;
            } else {
                strArr = new String[apkContentsSigners.length];
                for (int i10 = 0; i10 < apkContentsSigners.length; i10++) {
                    try {
                        strArr[i10] = m15631a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(apkContentsSigners[i10].toByteArray())));
                    } catch (PackageManager.NameNotFoundException e10) {
                        e = e10;
                        sb2 = new StringBuilder("getFingerPrint：");
                        sb2.append(e.toString());
                        C3613b.m15622a(sb2.toString());
                    } catch (CertificateException e11) {
                        e = e11;
                        sb2 = new StringBuilder("getFingerPrint：");
                        sb2.append(e.toString());
                        C3613b.m15622a(sb2.toString());
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e12) {
            e = e12;
            strArr = null;
        } catch (CertificateException e13) {
            e = e13;
            strArr = null;
        }
        if (strArr != null && strArr.length > 0) {
            strArr2 = new String[strArr.length];
            for (int i11 = 0; i11 < strArr.length; i11++) {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i12 = 0; i12 < strArr[i11].length(); i12++) {
                    stringBuffer.append(strArr[i11].charAt(i12));
                    if (i12 > 0 && i12 % 2 == 1 && i12 < strArr[i11].length() - 1) {
                        stringBuffer.append(SystemInfoUtil.COLON);
                    }
                }
                strArr2[i11] = stringBuffer.toString();
            }
        }
        return strArr2;
    }

    /* JADX INFO: renamed from: a */
    public static String m15629a(Context context) {
        String packageName = context.getPackageName();
        return m15630a(context, packageName) + ";" + packageName;
    }

    /* JADX INFO: renamed from: a */
    public static String m15628a() {
        return Locale.getDefault().getLanguage();
    }

    /* JADX INFO: renamed from: a */
    public static String m15631a(X509Certificate x509Certificate) {
        try {
            return a.m15635a(m15632a(x509Certificate.getEncoded()));
        } catch (CertificateEncodingException e10) {
            C3613b.m15622a("getFingerprintAs：" + e10.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m15632a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA1").digest(bArr);
        } catch (NoSuchAlgorithmException e10) {
            C3613b.m15622a("generateSHA1：" + e10.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String[] m15633b(Context context) {
        String packageName = context.getPackageName();
        String[] strArrM15634b = m15634b(context, packageName);
        if (strArrM15634b == null || strArrM15634b.length <= 0) {
            return null;
        }
        int length = strArrM15634b.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = strArrM15634b[i10] + ";" + packageName;
            if (C3613b.f16513a) {
                C3613b.m15622a("mcode" + strArr[i10]);
            }
        }
        return strArr;
    }
}
