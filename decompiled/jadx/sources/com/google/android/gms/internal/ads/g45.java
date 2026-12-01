package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class g45 implements zg4 {

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal f48129e = new f45();

    /* JADX INFO: renamed from: a */
    public final byte[] f48130a;

    /* JADX INFO: renamed from: b */
    public final nu4 f48131b;

    /* JADX INFO: renamed from: c */
    public final SecretKeySpec f48132c;

    /* JADX INFO: renamed from: d */
    public final int f48133d;

    public g45(byte[] bArr, int i10, byte[] bArr2) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Can not use AES-EAX in FIPS-mode.");
            throw null;
        }
        if (i10 != 12 && i10 != 16) {
            C16412h0.m82600a("IV size should be either 12 or 16 bytes");
            throw null;
        }
        this.f48133d = i10;
        int length = bArr.length;
        y55.m58134a(length);
        this.f48132c = new SecretKeySpec(bArr, "AES");
        this.f48131b = n55.m53287b(lu4.m52471c(mu4.m53147b(length), c65.m47658a(bArr, eh4.m48731a())));
        this.f48130a = bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static zg4 m49594b(lj4 lj4Var) throws GeneralSecurityException {
        if (zo4.m58761a(1)) {
            lj4Var.m52320f();
            return new g45(lj4Var.m52319e().m47660c(eh4.m48731a()), lj4Var.m52320f().m55134d(), lj4Var.mo46288c().m46049c());
        }
        C3558d.m15416a("Can not use AES-EAX in FIPS-mode.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f48130a;
        int length = bArr.length;
        int length2 = bArr3.length;
        int i10 = this.f48133d;
        int i11 = ((length - length2) - i10) - 16;
        if (i11 < 0) {
            C3558d.m15416a("ciphertext too short");
            return null;
        }
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArrM49595c = m49595c(0, bArr, length2, i10);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrM49595c2 = m49595c(1, bArr2, 0, bArr2.length);
        byte[] bArrM49595c3 = m49595c(2, bArr, length2 + i10, i11);
        int i12 = length - 16;
        byte b10 = 0;
        for (int i13 = 0; i13 < 16; i13++) {
            b10 = (byte) (b10 | (((bArr[i12 + i13] ^ bArrM49595c2[i13]) ^ bArrM49595c[i13]) ^ bArrM49595c3[i13]));
        }
        if (b10 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = (Cipher) f48129e.get();
        cipher.init(1, this.f48132c, new IvParameterSpec(bArrM49595c));
        return cipher.doFinal(bArr, bArr3.length + i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m49595c(int i10, byte[] bArr, int i11, int i12) throws GeneralSecurityException {
        byte[] bArr2 = new byte[i12 + 16];
        bArr2[15] = (byte) i10;
        System.arraycopy(bArr, i11, bArr2, 16, i12);
        return this.f48131b.mo52654a(bArr2, 16);
    }
}
