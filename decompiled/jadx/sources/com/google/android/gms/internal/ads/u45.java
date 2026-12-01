package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class u45 implements zg4 {

    /* JADX INFO: renamed from: a */
    public final l55 f57773a;

    /* JADX INFO: renamed from: b */
    public final xh4 f57774b;

    /* JADX INFO: renamed from: c */
    public final int f57775c;

    /* JADX INFO: renamed from: d */
    public final byte[] f57776d;

    public u45(l55 l55Var, xh4 xh4Var, int i10, byte[] bArr) {
        this.f57773a = l55Var;
        this.f57774b = xh4Var;
        this.f57775c = i10;
        this.f57776d = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static zg4 m56417b(aj4 aj4Var) throws GeneralSecurityException {
        e45 e45Var = new e45(aj4Var.m46289e().m47660c(eh4.m48731a()), aj4Var.m46291g().m51376f());
        String strValueOf = String.valueOf(aj4Var.m46291g().m51378h());
        return new u45(e45Var, new q55(new p55("HMAC".concat(strValueOf), new SecretKeySpec(aj4Var.m46290f().m47660c(eh4.m48731a()), "HMAC")), aj4Var.m46291g().m51375e()), aj4Var.m46291g().m51375e(), aj4Var.mo46288c().m46049c());
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f57776d;
        int length = bArr.length;
        int i10 = this.f57775c;
        int length2 = bArr3.length;
        if (length < i10 + length2) {
            C3558d.m15416a("Decryption failed (ciphertext too short).");
            return null;
        }
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        int i11 = length - i10;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i11);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i11, length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrCopyOf = Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8);
        if (MessageDigest.isEqual(((q55) this.f57774b).m54597c(l45.m52143a(bArr2, bArrCopyOfRange, bArrCopyOf)), bArrCopyOfRange2)) {
            return this.f57773a.mo48524a(bArrCopyOfRange);
        }
        C3558d.m15416a("invalid MAC");
        return null;
    }
}
