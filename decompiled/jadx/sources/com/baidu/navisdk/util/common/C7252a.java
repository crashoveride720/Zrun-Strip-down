package com.baidu.navisdk.util.common;

import android.util.Base64;
import com.iflytek.sparkchain.utils.DataUtil;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7252a {

    /* JADX INFO: renamed from: a */
    private static String f34674a = "7777889654578967";

    /* JADX INFO: renamed from: a */
    public static String m37976a(String str, String str2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
        cipher.init(2, secretKeySpec, new IvParameterSpec(f34674a.getBytes()));
        return new String(cipher.doFinal(m37978a(str2)), DataUtil.UTF8);
    }

    /* JADX INFO: renamed from: b */
    public static String m37979b(String str, String str2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
        cipher.init(1, secretKeySpec, new IvParameterSpec(f34674a.getBytes()));
        return m37977a(cipher.doFinal(str2.getBytes(DataUtil.UTF8)));
    }

    /* JADX INFO: renamed from: a */
    public static String m37977a(byte[] bArr) {
        return new String(Base64.encode(bArr, 0));
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m37978a(String str) {
        return Base64.decode(str.getBytes(), 0);
    }
}
