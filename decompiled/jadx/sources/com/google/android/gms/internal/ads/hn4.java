package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class hn4 implements zg4 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f49361d = k55.m51663a("7a806c");

    /* JADX INFO: renamed from: e */
    public static final byte[] f49362e = k55.m51663a("46bb91c3c5");

    /* JADX INFO: renamed from: f */
    public static final byte[] f49363f = k55.m51663a("36864200e0eaf5284d884a0e77d31646");

    /* JADX INFO: renamed from: g */
    public static final byte[] f49364g = k55.m51663a("bae8e37fc83441b16034566b");

    /* JADX INFO: renamed from: h */
    public static final byte[] f49365h = k55.m51663a("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* JADX INFO: renamed from: a */
    public final gn4 f49366a;

    /* JADX INFO: renamed from: b */
    public final SecretKey f49367b;

    /* JADX INFO: renamed from: c */
    public final byte[] f49368c;

    public hn4(byte[] bArr, byte[] bArr2, gn4 gn4Var) throws GeneralSecurityException {
        this.f49368c = bArr2;
        y55.m58134a(bArr.length);
        this.f49367b = new SecretKeySpec(bArr, "AES");
        this.f49366a = gn4Var;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m50397b(Cipher cipher) {
        try {
            byte[] bArr = f49364g;
            cipher.init(2, new SecretKeySpec(f49363f, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(f49362e);
            byte[] bArr2 = f49365h;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), f49361d);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static zg4 m50398c(ck4 ck4Var, gn4 gn4Var) throws GeneralSecurityException {
        if (m50397b((Cipher) gn4Var.mo49800k())) {
            return new hn4(ck4Var.m47821e().m47660c(eh4.m48731a()), ck4Var.mo46288c().m46049c(), gn4Var);
        }
        C18248r0.m88772a("Cipher does not implement AES GCM SIV.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f49368c;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            C3558d.m15416a("ciphertext too short");
            return null;
        }
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        Cipher cipher = (Cipher) this.f49366a.mo49800k();
        cipher.init(2, this.f49367b, new GCMParameterSpec(128, bArr, length2, 12));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }
}
