package com.baidu.p057b.p060c.p064d;

import java.math.BigInteger;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;

/* JADX INFO: renamed from: com.baidu.b.c.d.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3562b {

    /* JADX INFO: renamed from: a */
    public static final SecureRandom f16405a = new SecureRandom();

    /* JADX INFO: renamed from: a */
    private static byte[] m15424a(BigInteger bigInteger, int i10) {
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i10) {
            return byteArray;
        }
        if (length == i10 + 1 && byteArray[0] == 0) {
            byte[] bArr = new byte[i10];
            System.arraycopy(byteArray, 1, bArr, 0, i10);
            return bArr;
        }
        if (length >= i10) {
            return null;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(byteArray, 0, bArr2, i10 - length, length);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    private static BigInteger m15423a(byte[] bArr, BigInteger bigInteger) throws BadPaddingException {
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        if (bigInteger2.compareTo(bigInteger) < 0) {
            return bigInteger2;
        }
        throw new BadPaddingException("Message is larger than modulus");
    }

    /* JADX INFO: renamed from: a */
    public static int m15422a(BigInteger bigInteger) {
        return (bigInteger.bitLength() + 7) >> 3;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m15425a(byte[] bArr, int i10, int i11) {
        if (i10 == 0 && i11 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m15426a(byte[] bArr, InterfaceC3564d interfaceC3564d) throws BadPaddingException {
        return m15427a(bArr, interfaceC3564d.mo15434a(), interfaceC3564d.mo15435b());
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m15427a(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) throws BadPaddingException {
        return m15424a(m15423a(bArr, bigInteger).modPow(bigInteger2, bigInteger), m15422a(bigInteger));
    }
}
