package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class r55 implements hi4 {

    /* JADX INFO: renamed from: a */
    public final RSAPublicKey f55374a;

    /* JADX INFO: renamed from: b */
    public final j55 f55375b;

    /* JADX INFO: renamed from: c */
    public final byte[] f55376c;

    /* JADX INFO: renamed from: d */
    public final byte[] f55377d;

    public /* synthetic */ r55(RSAPublicKey rSAPublicKey, j55 j55Var, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (ap4.m46402a()) {
            C3558d.m15416a("Conscrypt is not available, and we cannot use Java Implementation of RSA-PKCS1.5 in FIPS-mode.");
            throw null;
        }
        y55.m58135b(j55Var);
        y55.m58136c(rSAPublicKey.getModulus().bitLength());
        y55.m58137d(rSAPublicKey.getPublicExponent());
        this.f55374a = rSAPublicKey;
        this.f55375b = j55Var;
        this.f55376c = bArr;
        this.f55377d = bArr2;
    }

    /* JADX INFO: renamed from: b */
    private final void m54970b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrM51663a;
        int i10;
        RSAPublicKey rSAPublicKey = this.f55374a;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        if (iBitLength != bArr.length) {
            C3558d.m15416a("invalid signature's length");
            return;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            C3558d.m15416a("signature out of range");
            return;
        }
        byte[] bArrM47882b = cp4.m47882b(bigInteger.modPow(publicExponent, modulus), iBitLength);
        j55 j55Var = this.f55375b;
        y55.m58135b(j55Var);
        MessageDigest messageDigest = (MessageDigest) z45.f60798e.m58517b(x55.m57728b(j55Var));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.f55377d;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] bArrDigest = messageDigest.digest();
        int iOrdinal = j55Var.ordinal();
        int i11 = 2;
        if (iOrdinal == 2) {
            bArrM51663a = k55.m51663a("3031300d060960864801650304020105000420");
        } else if (iOrdinal == 3) {
            bArrM51663a = k55.m51663a("3041300d060960864801650304020205000430");
        } else {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("Unsupported hash ".concat(j55Var.toString()));
            }
            bArrM51663a = k55.m51663a("3051300d060960864801650304020305000440");
        }
        int length = bArrM51663a.length + bArrDigest.length;
        if (iBitLength < length + 11) {
            C3558d.m15416a("intended encoded message length too short");
            return;
        }
        byte[] bArr4 = new byte[iBitLength];
        bArr4[0] = 0;
        bArr4[1] = 1;
        int i12 = 0;
        while (true) {
            i10 = i11 + 1;
            if (i12 >= (iBitLength - length) - 3) {
                break;
            }
            bArr4[i11] = -1;
            i12++;
            i11 = i10;
        }
        bArr4[i11] = 0;
        int length2 = bArrM51663a.length;
        System.arraycopy(bArrM51663a, 0, bArr4, i10, length2);
        System.arraycopy(bArrDigest, 0, bArr4, i10 + length2, bArrDigest.length);
        if (MessageDigest.isEqual(bArrM47882b, bArr4)) {
            return;
        }
        C3558d.m15416a("invalid signature");
    }

    @Override // com.google.android.gms.internal.ads.hi4
    /* JADX INFO: renamed from: a */
    public final void mo46813a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f55376c;
        int length = bArr3.length;
        if (length == 0) {
            m54970b(bArr, bArr2);
        } else if (fs4.m49441c(bArr3, bArr)) {
            m54970b(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        } else {
            C3558d.m15416a("Invalid signature (output prefix mismatch)");
        }
    }
}
