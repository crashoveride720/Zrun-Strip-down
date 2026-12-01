package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class an4 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f42868a = new zm4();

    /* JADX INFO: renamed from: a */
    public static Cipher m46379a() {
        return (Cipher) f42868a.get();
    }

    /* JADX INFO: renamed from: b */
    public static SecretKey m46380b(byte[] bArr) throws GeneralSecurityException {
        y55.m58134a(bArr.length);
        return new SecretKeySpec(bArr, "AES");
    }

    /* JADX INFO: renamed from: c */
    public static AlgorithmParameterSpec m46381c(byte[] bArr, int i10, int i11) {
        fs4.m49440b();
        return new GCMParameterSpec(128, bArr, i10, 12);
    }
}
