package com.baidu.p051a;

import android.util.Base64;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.UnsupportedEncodingException;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: renamed from: com.baidu.a.d */
/* JADX INFO: loaded from: classes.dex */
final class C2888d {

    /* JADX INFO: renamed from: b */
    private static String f13627b = m12644a();

    /* JADX INFO: renamed from: a */
    private static Pattern f13626a = Pattern.compile("^((0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)\\.){3}(0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)$");

    /* JADX INFO: renamed from: a */
    private static String m12645a(String str, byte[] bArr) {
        try {
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            cipher.init(1, m12656h(str), new IvParameterSpec("01020304".getBytes()));
            return Base64.encodeToString(cipher.doFinal(bArr), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m12649b(String str, byte[] bArr) {
        try {
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            cipher.init(2, m12656h(str), new IvParameterSpec("01020304".getBytes()));
            return new String(cipher.doFinal(bArr));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m12651c(String str) {
        return Pattern.matches("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$", str);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m12652d(String str) {
        return Pattern.matches("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$", str);
    }

    /* JADX INFO: renamed from: e */
    public static String m12653e(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b10 : bArrDigest) {
                int i10 = b10 & 255;
                if (i10 < 16) {
                    sb2.append("0");
                }
                sb2.append(Integer.toHexString(i10));
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m12654f(String str) {
        return m12645a(f13627b, str.getBytes());
    }

    /* JADX INFO: renamed from: g */
    public static String m12655g(String str) {
        return m12649b(f13627b, Base64.decode(str, 0));
    }

    /* JADX INFO: renamed from: h */
    private static Key m12656h(String str) {
        return SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str.getBytes()));
    }

    /* JADX INFO: renamed from: a */
    private static String m12644a() {
        try {
            byte[] bArr = new byte[20];
            SecureRandom.getInstance("SHA1PRNG").nextBytes(bArr);
            return m12646a(bArr);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12650b(String str) {
        String strReplaceAll = str.replaceAll("[\\[\\]]", "");
        return m12651c(strReplaceAll) || m12652d(strReplaceAll);
    }

    /* JADX INFO: renamed from: a */
    private static String m12646a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b10 : bArr) {
            m12647a(stringBuffer, b10);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    private static void m12647a(StringBuffer stringBuffer, byte b10) {
        stringBuffer.append(CHexConver.f65630a.charAt((b10 >> 4) & 15));
        stringBuffer.append(CHexConver.f65630a.charAt(b10 & 15));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12648a(String str) {
        return f13626a.matcher(str).matches();
    }
}
