package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class t45 {
    /* JADX INFO: renamed from: a */
    public static byte[] m55984a(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2;
        int i10;
        int length = bArr.length;
        if ((length & 1) != 0 || length == 0 || length > 132) {
            C3558d.m15416a("Invalid IEEE_P1363 encoding");
            return null;
        }
        int i11 = length >> 1;
        byte[] bArrM55986c = m55986c(Arrays.copyOf(bArr, i11));
        byte[] bArrM55986c2 = m55986c(Arrays.copyOfRange(bArr, i11, length));
        int length2 = bArrM55986c.length;
        int length3 = bArrM55986c2.length;
        int i12 = length2 + 4 + length3;
        if (i12 >= 128) {
            bArr2 = new byte[i12 + 3];
            bArr2[0] = 48;
            bArr2[1] = -127;
            bArr2[2] = (byte) i12;
            i10 = 3;
        } else {
            bArr2 = new byte[i12 + 2];
            bArr2[0] = 48;
            bArr2[1] = (byte) i12;
            i10 = 2;
        }
        int i13 = i10 + 1;
        bArr2[i10] = 2;
        int i14 = i10 + 2;
        bArr2[i13] = (byte) length2;
        System.arraycopy(bArrM55986c, 0, bArr2, i14, length2);
        int i15 = i14 + length2;
        bArr2[i15] = 2;
        bArr2[i15 + 1] = (byte) length3;
        System.arraycopy(bArrM55986c2, 0, bArr2, i15 + 2, length3);
        return bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static ECParameterSpec m55985b(r45 r45Var) throws NoSuchAlgorithmException {
        int iOrdinal = r45Var.ordinal();
        if (iOrdinal == 0) {
            return pp4.f54589a;
        }
        if (iOrdinal == 1) {
            return pp4.f54590b;
        }
        if (iOrdinal == 2) {
            return pp4.f54591c;
        }
        throw new NoSuchAlgorithmException("curve not implemented:".concat(r45Var.toString()));
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m55986c(byte[] bArr) {
        int length;
        int i10 = 0;
        while (true) {
            length = bArr.length;
            if (i10 >= length || bArr[i10] != 0) {
                break;
            }
            i10++;
        }
        if (i10 == length) {
            i10 = length - 1;
        }
        int i11 = (bArr[i10] & 128) == 128 ? 1 : 0;
        int i12 = length - i10;
        byte[] bArr2 = new byte[i12 + i11];
        System.arraycopy(bArr, i10, bArr2, i11, i12);
        return bArr2;
    }
}
