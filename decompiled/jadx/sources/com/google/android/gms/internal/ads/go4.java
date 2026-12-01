package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes4.dex */
public final class go4 implements zg4 {

    /* JADX INFO: renamed from: a */
    public final byte[] f48441a;

    /* JADX INFO: renamed from: b */
    public final int f48442b;

    /* JADX INFO: renamed from: c */
    public final nu4 f48443c;

    public go4(byte[] bArr, a65 a65Var, int i10) throws GeneralSecurityException {
        this.f48443c = n55.m53287b(lu4.m52471c(mu4.m53147b(bArr.length), c65.m47658a(bArr, eh4.m48731a())));
        this.f48441a = a65Var.m46049c();
        this.f48442b = i10;
    }

    /* JADX INFO: renamed from: b */
    public static zg4 m49814b(bm4 bm4Var) throws GeneralSecurityException {
        bm4Var.m47071f();
        bm4Var.m47071f();
        return new go4(bm4Var.m47070e().m47660c(eh4.m48731a()), bm4Var.mo46288c(), bm4Var.m47071f().m49787d());
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C3582i.m15514a("ciphertext is null");
            return null;
        }
        byte[] bArr3 = this.f48441a;
        int i10 = this.f48442b;
        int length = bArr.length;
        int length2 = bArr3.length;
        int i11 = i10 + length2;
        if (length < i11 + 28) {
            C3558d.m15416a("ciphertext too short");
            return null;
        }
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i11);
        byte[] bArr4 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr5 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int length3 = bArrCopyOfRange.length;
        if (length3 > 12 || length3 < 8) {
            C3558d.m15416a("invalid salt size");
            return null;
        }
        System.arraycopy(bArrCopyOfRange, 0, bArr4, 4, length3);
        System.arraycopy(bArrCopyOfRange, 0, bArr5, 4, length3);
        nu4 nu4Var = this.f48443c;
        byte[] bArr6 = new byte[32];
        System.arraycopy(nu4Var.mo52654a(bArr4, 16), 0, bArr6, 0, 16);
        System.arraycopy(nu4Var.mo52654a(bArr5, 16), 0, bArr6, 16, 16);
        if (!zo4.m58761a(2)) {
            C3558d.m15416a("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return null;
        }
        SecretKey secretKeyM46380b = an4.m46380b(bArr6);
        int i12 = i11 + 12;
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i11, i12);
        if (bArrCopyOfRange2.length != 12) {
            C3558d.m15416a("iv is wrong size");
            return null;
        }
        if (length < i11 + 28) {
            C3558d.m15416a("ciphertext too short");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecM46381c = an4.m46381c(bArrCopyOfRange2, 0, 12);
        Cipher cipherM46379a = an4.m46379a();
        cipherM46379a.init(2, secretKeyM46380b, algorithmParameterSpecM46381c);
        if (bArr2 != null && bArr2.length != 0) {
            cipherM46379a.updateAAD(bArr2);
        }
        return cipherM46379a.doFinal(bArr, i12, length - i12);
    }
}
