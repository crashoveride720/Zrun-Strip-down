package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p061a.C3554l;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class su4 implements nu4 {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal f56612d = new qu4();

    /* JADX INFO: renamed from: a */
    public final SecretKey f56613a;

    /* JADX INFO: renamed from: b */
    public final byte[] f56614b;

    /* JADX INFO: renamed from: c */
    public final byte[] f56615c;

    public su4(byte[] bArr) throws GeneralSecurityException {
        y55.m58134a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f56613a = secretKeySpec;
        Cipher cipherM55849c = m55849c();
        cipherM55849c.init(1, secretKeySpec);
        byte[] bArrM57591a = wt4.m57591a(cipherM55849c.doFinal(new byte[16]));
        this.f56614b = bArrM57591a;
        this.f56615c = wt4.m57591a(bArrM57591a);
    }

    /* JADX INFO: renamed from: b */
    public static nu4 m55848b(lu4 lu4Var) throws GeneralSecurityException {
        return new su4(lu4Var.m52472d().m47660c(eh4.m48731a()));
    }

    /* JADX INFO: renamed from: c */
    public static Cipher m55849c() throws GeneralSecurityException {
        if (zo4.m58761a(1)) {
            return (Cipher) f56612d.get();
        }
        C3558d.m15416a("Can not use AES-CMAC in FIPS-mode.");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static void m55850d(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3) {
        for (int i11 = 0; i11 < 16; i11++) {
            bArr3[i11] = (byte) (bArr[i11] ^ bArr2[i11 + i10]);
        }
    }

    @Override // com.google.android.gms.internal.ads.nu4
    /* JADX INFO: renamed from: a */
    public final byte[] mo52654a(byte[] bArr, int i10) throws GeneralSecurityException {
        byte[] bArrM52144b;
        if (i10 > 16) {
            C3554l.m15398a("outputLength too large, max is 16 bytes");
            return null;
        }
        SecretKey secretKey = this.f56613a;
        Cipher cipherM55849c = m55849c();
        cipherM55849c.init(1, secretKey);
        int length = bArr.length;
        int i11 = length != 0 ? 1 + ((length - 1) >> 4) : 1;
        int i12 = i11 - 1;
        int i13 = i12 * 16;
        if (i11 * 16 == length) {
            bArrM52144b = l45.m52144b(bArr, i13, this.f56614b, 0, 16);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, length);
            int length2 = bArrCopyOfRange.length;
            if (length2 >= 16) {
                C16412h0.m82600a("x must be smaller than a block.");
                return null;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[length2] = -128;
            byte[] bArr2 = this.f56615c;
            if (bArrCopyOf.length != 16) {
                C16412h0.m82600a("The lengths of x and y should match.");
                return null;
            }
            bArrM52144b = l45.m52144b(bArrCopyOf, 0, bArr2, 0, 16);
        }
        byte[] bArr3 = new byte[16];
        byte[] bArr4 = new byte[16];
        for (int i14 = 0; i14 < i12; i14++) {
            m55850d(bArr3, bArr, i14 * 16, bArr4);
            if (cipherM55849c.doFinal(bArr4, 0, 16, bArr3) != 16) {
                C18248r0.m88772a("Cipher didn't write full block");
                return null;
            }
        }
        m55850d(bArr3, bArrM52144b, 0, bArr4);
        if (cipherM55849c.doFinal(bArr4, 0, 16, bArr3) == 16) {
            return i10 == 16 ? bArr3 : Arrays.copyOf(bArr3, i10);
        }
        C18248r0.m88772a("Cipher didn't write full block");
        return null;
    }
}
