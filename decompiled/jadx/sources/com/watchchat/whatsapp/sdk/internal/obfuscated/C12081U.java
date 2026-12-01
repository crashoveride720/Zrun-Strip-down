package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.security.auth.x500.X500Principal;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.U */
/* JADX INFO: loaded from: classes5.dex */
public final class C12081U {

    /* JADX INFO: renamed from: a */
    public final Context f69055a;

    /* JADX INFO: renamed from: b */
    public final String f69056b;

    public C12081U(String str, Context context) {
        if (context == null || str == null || str.isEmpty()) {
            C16412h0.m82600a("context and alias are required");
            throw null;
        }
        this.f69055a = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f69056b = str;
    }

    /* JADX INFO: renamed from: c */
    public static KeyStore m66472c() throws GeneralSecurityException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        try {
            keyStore.load(null);
            return keyStore;
        } catch (IOException e10) {
            throw new GeneralSecurityException("cannot open AndroidKeyStore", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m66474a(byte[] bArr) throws GeneralSecurityException {
        byte[] bArrDoFinal;
        if (bArr == null || bArr.length != 256) {
            C3558d.m15416a("invalid wrapped key length");
            return null;
        }
        synchronized (C12081U.class) {
            try {
                Key key = m66472c().getKey(this.f69056b, null);
                if (!(key instanceof PrivateKey) || !"RSA".equals(key.getAlgorithm())) {
                    throw new GeneralSecurityException("legacy AndroidKeyStore key is missing or invalid");
                }
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(2, (PrivateKey) key);
                bArrDoFinal = cipher.doFinal(bArr);
                if (bArrDoFinal.length != 32) {
                    Arrays.fill(bArrDoFinal, (byte) 0);
                    throw new GeneralSecurityException("invalid unwrapped key length");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrDoFinal;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m66476b(byte[] bArr) {
        byte[] bArrDoFinal;
        if (bArr.length != 32) {
            C16412h0.m82600a("expected a 256-bit data key");
            return null;
        }
        synchronized (C12081U.class) {
            try {
                if (!m66472c().containsAlias(this.f69056b)) {
                    m66475b();
                }
                Certificate certificate = m66472c().getCertificate(this.f69056b);
                if (certificate == null || !(certificate.getPublicKey() instanceof RSAPublicKey) || ((RSAPublicKey) certificate.getPublicKey()).getModulus().bitLength() != 2048) {
                    throw new GeneralSecurityException("legacy wrapping certificate is invalid");
                }
                PublicKey publicKey = certificate.getPublicKey();
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, publicKey);
                bArrDoFinal = cipher.doFinal(bArr);
                if (bArrDoFinal.length != 256) {
                    throw new GeneralSecurityException("legacy wrapped key has invalid length");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrDoFinal;
    }

    /* JADX INFO: renamed from: a */
    public final void m66473a() {
        synchronized (C12081U.class) {
            try {
                KeyStore keyStoreM66472c = m66472c();
                if (keyStoreM66472c.containsAlias(this.f69056b)) {
                    keyStoreM66472c.deleteEntry(this.f69056b);
                    if (m66472c().containsAlias(this.f69056b)) {
                        throw new GeneralSecurityException("cannot remove legacy AndroidKeyStore key");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m66475b() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (m66472c().containsAlias(this.f69056b)) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(1, 100);
        KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(this.f69055a).setAlias(this.f69056b).setSubject(new X500Principal("CN=WatchChat Legacy Key Wrap")).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).setKeySize(2048).build();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
        keyPairGenerator.generateKeyPair();
    }
}
