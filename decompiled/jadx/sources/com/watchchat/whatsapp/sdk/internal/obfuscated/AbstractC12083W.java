package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.security.keystore.KeyGenParameterSpec;
import com.baidu.p055ar.C2923a0;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.W */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12083W {
    /* JADX INFO: renamed from: a */
    public static byte[] m66479a(String str, byte[] bArr, byte[] bArr2) throws GeneralSecurityException, IOException {
        if (bArr == null || bArr.length <= 28) {
            C2923a0.m12816a("invalid AndroidKeyStore ciphertext size");
            return null;
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey(str, null);
        if (key == null) {
            C3558d.m15416a("AndroidKeyStore AES key is missing");
            return null;
        }
        if (!(key instanceof SecretKey) || !"AES".equalsIgnoreCase(key.getAlgorithm())) {
            C3558d.m15416a("AndroidKeyStore AES alias is invalid");
            return null;
        }
        cipher.init(2, (SecretKey) key, new GCMParameterSpec(128, bArr, 0, 12));
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m66480b(String str, byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        SecretKey secretKeyGenerateKey;
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        synchronized (AbstractC12083W.class) {
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                Key key = keyStore.getKey(str, null);
                if (key == null) {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
                    secretKeyGenerateKey = keyGenerator.generateKey();
                } else {
                    if (!(key instanceof SecretKey) || !"AES".equalsIgnoreCase(key.getAlgorithm())) {
                        throw new GeneralSecurityException("AndroidKeyStore AES alias is invalid");
                    }
                    secretKeyGenerateKey = (SecretKey) key;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        cipher.init(1, secretKeyGenerateKey);
        byte[] iv = cipher.getIV();
        if (iv == null || iv.length != 12) {
            C2923a0.m12816a("invalid AndroidKeyStore IV");
            return null;
        }
        cipher.updateAAD(bArr2);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] bArr3 = new byte[bArrDoFinal.length + 12];
        System.arraycopy(iv, 0, bArr3, 0, 12);
        System.arraycopy(bArrDoFinal, 0, bArr3, 12, bArrDoFinal.length);
        return bArr3;
    }
}
