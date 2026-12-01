package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class z55 implements zg4 {

    /* JADX INFO: renamed from: a */
    public final ao4 f60819a;

    /* JADX INFO: renamed from: b */
    public final byte[] f60820b;

    public z55(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        this.f60819a = new ao4(bArr);
        this.f60820b = bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static zg4 m58527b(hm4 hm4Var) throws GeneralSecurityException {
        return new z55(hm4Var.m50393e().m47660c(eh4.m48731a()), hm4Var.mo46288c().m46049c());
    }

    /* JADX INFO: renamed from: c */
    private final byte[] m58528c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 40) {
            C3558d.m15416a("ciphertext too short");
            return null;
        }
        return this.f60819a.m58316b(ByteBuffer.wrap(bArr, 24, length - 24), Arrays.copyOf(bArr, 24), bArr2);
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f60820b;
        int length = bArr3.length;
        if (length == 0) {
            return m58528c(bArr, bArr2);
        }
        if (fs4.m49441c(bArr3, bArr)) {
            return m58528c(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
        C3558d.m15416a("Decryption failed (OutputPrefix mismatch).");
        return null;
    }
}
