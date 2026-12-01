package com.efs.sdk.base.core.util.secure;

import com.efs.sdk.base.core.util.Log;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.efs.sdk.base.core.util.secure.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8322a {

    /* JADX INFO: renamed from: a */
    private static final IvParameterSpec f40251a = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* JADX INFO: renamed from: a */
    public static byte[] m44073a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr3[i10] = (byte) ((bArr[i10] ^ bArr2[i10 % bArr2.length]) ^ (i10 & 255));
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m44074b(byte[] bArr, String str) {
        try {
            SecretKeySpec secretKeySpecM44070a = m44070a(str);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpecM44070a, f40251a);
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e10) {
            Log.m44026e("efs.base", "aes encrypt error", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static SecretKeySpec m44070a(String str) {
        return new SecretKeySpec(str.getBytes(), "AES");
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m44071a(String str, String str2) {
        try {
            return m44074b(str.getBytes("UTF-8"), str2);
        } catch (UnsupportedEncodingException e10) {
            Log.m44026e("efs.base", "getBytes error", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m44072a(byte[] bArr, String str) {
        try {
            SecretKeySpec secretKeySpecM44070a = m44070a(str);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpecM44070a, f40251a);
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e10) {
            Log.m44026e("efs.base", "aes decrypt error", e10);
            return null;
        }
    }
}
