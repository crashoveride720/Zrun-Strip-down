package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
import java.util.Arrays;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class ec4 {

    /* JADX INFO: renamed from: a */
    public final String f46871a;

    /* JADX INFO: renamed from: b */
    public final char[] f46872b;

    /* JADX INFO: renamed from: c */
    public final int f46873c;

    /* JADX INFO: renamed from: d */
    public final int f46874d;

    /* JADX INFO: renamed from: e */
    public final int f46875e;

    /* JADX INFO: renamed from: f */
    public final int f46876f;

    /* JADX INFO: renamed from: g */
    public final byte[] f46877g;

    /* JADX INFO: renamed from: h */
    public final boolean[] f46878h;

    /* JADX INFO: renamed from: i */
    public final boolean f46879i;

    public ec4(String str, char[] cArr, byte[] bArr, boolean z10) {
        this.f46871a = str;
        cArr.getClass();
        this.f46872b = cArr;
        try {
            int length = cArr.length;
            int iM57813a = xc4.m57813a(length, RoundingMode.UNNECESSARY);
            this.f46874d = iM57813a;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iM57813a);
            int i10 = 1 << (3 - iNumberOfTrailingZeros);
            this.f46875e = i10;
            this.f46876f = iM57813a >> iNumberOfTrailingZeros;
            this.f46873c = length - 1;
            this.f46877g = bArr;
            boolean[] zArr = new boolean[i10];
            for (int i11 = 0; i11 < this.f46876f; i11++) {
                zArr[xc4.m57814b(i11 * 8, this.f46874d, RoundingMode.CEILING)] = true;
            }
            this.f46878h = zArr;
            this.f46879i = z10;
        } catch (ArithmeticException e10) {
            int length2 = cArr.length;
            StringBuilder sb2 = new StringBuilder(String.valueOf(length2).length() + 24);
            sb2.append("Illegal alphabet length ");
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final char m48651a(int i10) {
        return this.f46872b[i10];
    }

    /* JADX INFO: renamed from: b */
    public final boolean m48652b(int i10) {
        return this.f46878h[i10 % this.f46875e];
    }

    /* JADX INFO: renamed from: c */
    public final int m48653c(char c10) throws hc4 {
        if (c10 > 127) {
            throw new hc4("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c10))));
        }
        byte b10 = this.f46877g[c10];
        if (b10 != -1) {
            return b10;
        }
        if (c10 <= ' ' || c10 == 127) {
            throw new hc4("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c10))));
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(c10).length() + 24);
        sb2.append("Unrecognized character: ");
        sb2.append(c10);
        throw new hc4(sb2.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX INFO: renamed from: d */
    public final ec4 m48654d() {
        boolean z10;
        int i10 = 0;
        while (true) {
            char[] cArr = this.f46872b;
            int length = cArr.length;
            if (i10 >= length) {
                return this;
            }
            if (o54.m53738d(cArr[i10])) {
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z10 = false;
                        break;
                    }
                    if (o54.m53737c(cArr[i11])) {
                        z10 = true;
                        break;
                    }
                    i11++;
                }
                g64.m49638i(!z10, "Cannot call lowerCase() on a mixed-case alphabet");
                char[] cArr2 = new char[cArr.length];
                for (int i12 = 0; i12 < cArr.length; i12++) {
                    char c10 = cArr[i12];
                    if (o54.m53738d(c10)) {
                        c10 ^= 32;
                    }
                    cArr2[i12] = (char) c10;
                }
                ec4 ec4Var = new ec4(this.f46871a.concat(".lowerCase()"), cArr2);
                if (!this.f46879i || ec4Var.f46879i) {
                    return ec4Var;
                }
                byte[] bArr = ec4Var.f46877g;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                for (int i13 = 65; i13 <= 90; i13++) {
                    int i14 = i13 | 32;
                    byte b10 = bArr[i13];
                    byte b11 = bArr[i14];
                    if (b10 == -1) {
                        bArrCopyOf[i13] = b11;
                    } else {
                        char c11 = (char) i13;
                        char c12 = (char) i14;
                        if (b11 != -1) {
                            C18248r0.m88772a(y64.m58148d("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c11), Character.valueOf(c12)));
                            return null;
                        }
                        bArrCopyOf[i14] = b10;
                    }
                }
                return new ec4(ec4Var.f46871a.concat(".ignoreCase()"), ec4Var.f46872b, bArrCopyOf, true);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m48655e(char c10) {
        byte[] bArr = this.f46877g;
        return bArr.length > 61 && bArr[61] != -1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ec4) {
            ec4 ec4Var = (ec4) obj;
            if (this.f46879i == ec4Var.f46879i && Arrays.equals(this.f46872b, ec4Var.f46872b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ char[] m48656f() {
        return this.f46872b;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f46872b) + (true != this.f46879i ? 1237 : 1231);
    }

    public final String toString() {
        return this.f46871a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ec4(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i10 = 0; i10 < cArr.length; i10++) {
            char c10 = cArr[i10];
            boolean z10 = true;
            g64.m49632c(c10 < 128, "Non-ASCII character: %s", c10);
            if (bArr[c10] != -1) {
                z10 = false;
            }
            g64.m49632c(z10, "Duplicate character: %s", c10);
            bArr[c10] = (byte) i10;
        }
        this(str, cArr, bArr, false);
    }
}
