package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class m45 implements zg4 {

    /* JADX INFO: renamed from: a */
    public final xn4 f52435a;

    /* JADX INFO: renamed from: b */
    public final byte[] f52436b;

    public m45(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        this.f52435a = new xn4(bArr);
        this.f52436b = bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static zg4 m52650b(lk4 lk4Var) throws GeneralSecurityException {
        return new m45(lk4Var.m52343e().m47660c(eh4.m48731a()), lk4Var.mo46288c().m46049c());
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f52436b;
        int length = bArr3.length;
        if (length == 0) {
            return m52651c(bArr, bArr2);
        }
        if (fs4.m49441c(bArr3, bArr)) {
            return m52651c(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
        C3558d.m15416a("Decryption failed (OutputPrefix mismatch).");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m52651c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 28) {
            C3558d.m15416a("ciphertext too short");
            return null;
        }
        return this.f52435a.m58316b(ByteBuffer.wrap(bArr, 12, length - 12), Arrays.copyOf(bArr, 12), bArr2);
    }
}
