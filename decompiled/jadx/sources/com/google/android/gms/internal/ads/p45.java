package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3007c0;
import com.baidu.p055ar.C3050d0;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class p45 implements hi4 {

    /* JADX INFO: renamed from: a */
    public final byte[] f54213a;

    /* JADX INFO: renamed from: b */
    public final byte[] f54214b;

    /* JADX INFO: renamed from: c */
    public final byte[] f54215c;

    public /* synthetic */ p45(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (!zo4.m58761a(1)) {
            C3007c0.m13286a(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
            throw null;
        }
        if (bArr.length != 32) {
            C3050d0.m13405a("Given public key's length is not %s.", new Object[]{32});
            throw null;
        }
        this.f54213a = (byte[]) bArr.clone();
        this.f54214b = bArr2;
        this.f54215c = bArr3;
        kp4.m51877d();
    }

    @Override // com.google.android.gms.internal.ads.hi4
    /* JADX INFO: renamed from: a */
    public final void mo46813a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f54214b;
        int length = bArr3.length;
        if (length == 0 && this.f54215c.length == 0) {
            m54110b(bArr, bArr2);
            return;
        }
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Invalid signature (output prefix mismatch)");
            return;
        }
        byte[] bArr4 = this.f54215c;
        if (bArr4.length != 0) {
            bArr2 = l45.m52143a(bArr2, bArr4);
        }
        m54110b(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
    }

    /* JADX INFO: renamed from: b */
    public final void m54110b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length != 64) {
            throw new GeneralSecurityException(String.format("The length of the signature is not %s.", 64));
        }
        if (kp4.m51876c(bArr2, bArr, this.f54213a)) {
            return;
        }
        C3558d.m15416a("Signature check failed.");
    }
}
