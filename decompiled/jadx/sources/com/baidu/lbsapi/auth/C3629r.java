package com.baidu.lbsapi.auth;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.security.SecureRandom;
import javax.crypto.Cipher;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C3629r {

    /* JADX INFO: renamed from: a */
    private static KeyPair f16558a;

    /* JADX INFO: renamed from: a */
    public static String m15666a(String str) {
        if (!TextUtils.isEmpty(str) && f16558a != null) {
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, f16558a.getPrivate());
                Charset charset = StandardCharsets.UTF_8;
                return C3614c.m15625a(cipher.doFinal(str.getBytes(charset)), charset.name());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m15669b(String str) {
        if (!TextUtils.isEmpty(str) && f16558a != null) {
            try {
                byte[] bArrM15626a = C3614c.m15626a(str.getBytes(StandardCharsets.UTF_8));
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(2, f16558a.getPrivate());
                return cipher.doFinal(bArrM15626a);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m15668b() {
        PublicKey publicKey;
        KeyPair keyPair = f16558a;
        if (keyPair == null || (publicKey = keyPair.getPublic()) == null) {
            return null;
        }
        try {
            return C3614c.m15625a(publicKey.getEncoded(), StandardCharsets.UTF_8.name());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static KeyPair m15667a() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048, new SecureRandom());
            if (f16558a == null) {
                f16558a = keyPairGenerator.generateKeyPair();
            }
            return f16558a;
        } catch (Exception unused) {
            return null;
        }
    }
}
