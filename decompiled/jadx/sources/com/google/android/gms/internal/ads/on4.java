package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import com.baidu.p057b.p060c.p061a.C3553k;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class on4 implements zg4 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f53984d = k55.m51663a("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");

    /* JADX INFO: renamed from: e */
    public static final byte[] f53985e = k55.m51663a("070000004041424344454647");

    /* JADX INFO: renamed from: f */
    public static final byte[] f53986f = k55.m51663a("a0784d7a4716f3feb4f64e7f4b39bf04");

    /* JADX INFO: renamed from: a */
    public final SecretKey f53987a;

    /* JADX INFO: renamed from: b */
    public final byte[] f53988b;

    /* JADX INFO: renamed from: c */
    public final Provider f53989c;

    public on4(byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            C3553k.m15397a("The key length in bytes must be 32.");
            throw null;
        }
        this.f53987a = new SecretKeySpec(bArr, "ChaCha20");
        this.f53988b = bArr2;
        this.f53989c = provider;
    }

    /* JADX INFO: renamed from: b */
    public static zg4 m53946b(lk4 lk4Var) throws GeneralSecurityException {
        return new on4(lk4Var.m52343e().m47660c(eh4.m48731a()), lk4Var.mo46288c().m46049c(), m53947c().getProvider());
    }

    /* JADX INFO: renamed from: c */
    public static Cipher m53947c() throws GeneralSecurityException {
        Cipher cipher = (Cipher) z45.f60795b.m58517b("ChaCha20-Poly1305");
        if (m53949e(cipher)) {
            return cipher;
        }
        C3558d.m15416a("JCE does not support algorithm: ChaCha20-Poly1305");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m53948d() {
        try {
            m53947c();
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m53949e(Cipher cipher) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f53985e);
            byte[] bArr = f53984d;
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            byte[] bArr2 = f53986f;
            if (cipher.doFinal(bArr2).length != 0) {
                return false;
            }
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            return cipher.doFinal(bArr2).length == 0;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C3582i.m15514a("ciphertext is null");
            return null;
        }
        byte[] bArr3 = this.f53988b;
        int length = bArr.length;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            C3558d.m15416a("ciphertext too short");
            return null;
        }
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArr4 = new byte[12];
        System.arraycopy(bArr, length2, bArr4, 0, 12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        Provider provider = this.f53989c;
        SecretKey secretKey = this.f53987a;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", provider);
        cipher.init(2, secretKey, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }
}
