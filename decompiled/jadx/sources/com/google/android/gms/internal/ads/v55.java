package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class v55 implements hi4 {

    /* JADX INFO: renamed from: a */
    public final RSAPublicKey f58340a;

    /* JADX INFO: renamed from: b */
    public final j55 f58341b;

    /* JADX INFO: renamed from: c */
    public final j55 f58342c;

    /* JADX INFO: renamed from: d */
    public final int f58343d;

    /* JADX INFO: renamed from: e */
    public final byte[] f58344e;

    /* JADX INFO: renamed from: f */
    public final byte[] f58345f;

    public /* synthetic */ v55(RSAPublicKey rSAPublicKey, j55 j55Var, j55 j55Var2, int i10, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (ap4.m46402a()) {
            C3558d.m15416a("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        y55.m58135b(j55Var);
        if (!j55Var.equals(j55Var2)) {
            C3558d.m15416a("sigHash and mgf1Hash must be the same");
            throw null;
        }
        y55.m58136c(rSAPublicKey.getModulus().bitLength());
        y55.m58137d(rSAPublicKey.getPublicExponent());
        this.f58340a = rSAPublicKey;
        this.f58341b = j55Var;
        this.f58342c = j55Var2;
        this.f58343d = i10;
        this.f58344e = bArr;
        this.f58345f = bArr2;
    }

    /* JADX INFO: renamed from: b */
    private final void m56845b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        RSAPublicKey rSAPublicKey = this.f58340a;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = modulus.bitLength() + 7;
        int iBitLength2 = modulus.bitLength() + 6;
        if (iBitLength / 8 != bArr.length) {
            C3558d.m15416a("invalid signature's length");
            return;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            C3558d.m15416a("signature out of range");
            return;
        }
        byte[] bArrM47882b = cp4.m47882b(bigInteger.modPow(publicExponent, modulus), iBitLength2 / 8);
        int iBitLength3 = modulus.bitLength() - 1;
        j55 j55Var = this.f58341b;
        y55.m58135b(j55Var);
        z45 z45Var = z45.f60798e;
        MessageDigest messageDigest = (MessageDigest) z45Var.m58517b(x55.m57728b(j55Var));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.f58345f;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] bArrDigest = messageDigest.digest();
        int digestLength = messageDigest.getDigestLength();
        int length = bArrM47882b.length;
        int i10 = this.f58343d;
        if (length < digestLength + i10 + 2) {
            C3558d.m15416a("inconsistent");
            return;
        }
        if (bArrM47882b[length - 1] != -68) {
            C3558d.m15416a("inconsistent");
            return;
        }
        int i11 = length - digestLength;
        int i12 = i11 - 1;
        byte[] bArrCopyOf = Arrays.copyOf(bArrM47882b, i12);
        int length2 = bArrCopyOf.length;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM47882b, length2, length2 + digestLength);
        int i13 = 0;
        while (true) {
            long j10 = (((long) length) * 8) - ((long) iBitLength3);
            if (i13 < j10) {
                if (((bArrCopyOf[i13 / 8] >> (7 - (i13 % 8))) & 1) != 0) {
                    C3558d.m15416a("inconsistent");
                    return;
                }
                i13++;
            } else {
                MessageDigest messageDigest2 = (MessageDigest) z45Var.m58517b(x55.m57728b(this.f58342c));
                int digestLength2 = messageDigest2.getDigestLength();
                byte[] bArr4 = new byte[i12];
                int i14 = 0;
                int i15 = 0;
                while (i14 <= (i11 - 2) / digestLength2) {
                    messageDigest2.reset();
                    messageDigest2.update(bArrCopyOfRange);
                    int i16 = i10;
                    messageDigest2.update(cp4.m47882b(BigInteger.valueOf(i14), 4));
                    byte[] bArrDigest2 = messageDigest2.digest();
                    int length3 = bArrDigest2.length;
                    System.arraycopy(bArrDigest2, 0, bArr4, i15, Math.min(length3, i12 - i15));
                    i15 += length3;
                    i14++;
                    i10 = i16;
                    messageDigest2 = messageDigest2;
                }
                int i17 = i10;
                byte[] bArr5 = new byte[i12];
                for (int i18 = 0; i18 < i12; i18++) {
                    bArr5[i18] = (byte) (bArr4[i18] ^ bArrCopyOf[i18]);
                }
                for (int i19 = 0; i19 <= j10; i19++) {
                    int i20 = i19 / 8;
                    bArr5[i20] = (byte) ((~(1 << (7 - (i19 % 8)))) & bArr5[i20]);
                }
                int i21 = 0;
                while (true) {
                    int i22 = (i11 - i17) - 2;
                    if (i21 >= i22) {
                        if (bArr5[i22] != 1) {
                            C3558d.m15416a("inconsistent");
                            return;
                        }
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr5, i12 - i17, i12);
                        int i23 = digestLength + 8;
                        byte[] bArr6 = new byte[i23 + i17];
                        System.arraycopy(bArrDigest, 0, bArr6, 8, bArrDigest.length);
                        System.arraycopy(bArrCopyOfRange2, 0, bArr6, i23, bArrCopyOfRange2.length);
                        if (MessageDigest.isEqual(messageDigest.digest(bArr6), bArrCopyOfRange)) {
                            return;
                        }
                        C3558d.m15416a("inconsistent");
                        return;
                    }
                    if (bArr5[i21] != 0) {
                        C3558d.m15416a("inconsistent");
                        return;
                    }
                    i21++;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.hi4
    /* JADX INFO: renamed from: a */
    public final void mo46813a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f58344e;
        int length = bArr3.length;
        if (length == 0) {
            m56845b(bArr, bArr2);
        } else if (fs4.m49441c(bArr3, bArr)) {
            m56845b(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        } else {
            C3558d.m15416a("Invalid signature (output prefix mismatch)");
        }
    }
}
