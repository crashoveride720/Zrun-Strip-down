package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes4.dex */
public final class h45 implements zg4 {

    /* JADX INFO: renamed from: a */
    public final SecretKey f49092a;

    /* JADX INFO: renamed from: b */
    public final byte[] f49093b;

    public h45(byte[] bArr, a65 a65Var) throws GeneralSecurityException {
        if (!zo4.m58761a(2)) {
            C3558d.m15416a("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        this.f49092a = an4.m46380b(bArr);
        this.f49093b = a65Var.m46049c();
    }

    /* JADX INFO: renamed from: b */
    public static zg4 m50166b(tj4 tj4Var) throws GeneralSecurityException {
        tj4Var.m56163f();
        tj4Var.m56163f();
        return new h45(tj4Var.m56162e().m47660c(eh4.m48731a()), tj4Var.mo46288c());
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C3582i.m15514a("ciphertext is null");
            return null;
        }
        byte[] bArr3 = this.f49093b;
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
        AlgorithmParameterSpec algorithmParameterSpecM46381c = an4.m46381c(bArr, length2, 12);
        SecretKey secretKey = this.f49092a;
        Cipher cipherM46379a = an4.m46379a();
        cipherM46379a.init(2, secretKey, algorithmParameterSpecM46381c);
        if (bArr2 != null && bArr2.length != 0) {
            cipherM46379a.updateAAD(bArr2);
        }
        return cipherM46379a.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }
}
