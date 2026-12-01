package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public final class zr4 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f61247a = new yr4();

    /* JADX INFO: renamed from: a */
    public static byte[] m58786a(int i10) {
        byte[] bArr = new byte[i10];
        ((SecureRandom) f61247a.get()).nextBytes(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ SecureRandom m58787b() {
        SecureRandom secureRandomM58788c = m58788c();
        secureRandomM58788c.nextLong();
        return secureRandomM58788c;
    }

    /* JADX INFO: renamed from: c */
    public static SecureRandom m58788c() {
        Provider providerM48309a = dp4.m48309a();
        if (providerM48309a != null) {
            try {
                return SecureRandom.getInstance("SHA1PRNG", providerM48309a);
            } catch (GeneralSecurityException unused) {
            }
        }
        Provider provider = null;
        try {
            provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
        } catch (Throwable unused2) {
        }
        if (provider != null) {
            try {
                return SecureRandom.getInstance("SHA1PRNG", provider);
            } catch (GeneralSecurityException unused3) {
            }
        }
        return new SecureRandom();
    }
}
