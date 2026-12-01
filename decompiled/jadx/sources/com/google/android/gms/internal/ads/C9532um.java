package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.um */
/* JADX INFO: loaded from: classes4.dex */
public final class C9532um {

    /* JADX INFO: renamed from: b */
    public static final C9532um f58010b = new C9532um(new byte[0]);

    /* JADX INFO: renamed from: c */
    public static final Comparator f58011c = new C9495tm();

    /* JADX INFO: renamed from: a */
    public final byte[] f58012a;

    public C9532um(byte[] bArr) {
        this.f58012a = bArr;
    }

    /* JADX INFO: renamed from: e */
    public static C9532um m56627e(byte[] bArr) {
        return new C9532um(m56630h(bArr, 0, bArr.length));
    }

    /* JADX INFO: renamed from: f */
    public static C9532um m56628f(String str) {
        return m56627e(str.getBytes(Charset.forName(C9457sm.m55742a("Hn2H4l0="))));
    }

    /* JADX INFO: renamed from: g */
    public static int m56629g(byte b10) {
        int[] iArr = {2107654819, 15074090, 1957914693, -2142502098, -1902504939, -100121615, 100669, 1835342733, 837626799};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        return b10 & ((iArr[7] % 837626799) ^ (i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15)));
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m56630h(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m56631a() {
        byte[] bArr = this.f58012a;
        int length = bArr.length;
        return length == 0 ? new byte[0] : m56630h(bArr, 0, length);
    }

    /* JADX INFO: renamed from: b */
    public final byte m56632b(int i10) {
        int i11 = ((((~2106914653) & 587408197) | 1537377410) + ((2106914653 & 536945509) | 443419704)) - 2137956065;
        int i12 = 2013725218 % 1633938701;
        int i13 = ((((~1287859999) & 62941354) | 437464817) + ((1287859999 & 1639989262) | 1644309956)) - 2060977796;
        int i14 = 1442767057 % 63299708;
        byte[] bArr = this.f58012a;
        int length = bArr.length;
        if (((length - (i10 + 1)) | i10) >= 0) {
            return bArr[i10];
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + (i11 ^ i12));
            sb2.append(C9457sm.m55742a("Akelqh1fajntGgo="));
            sb2.append(i10);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + (i13 ^ i14) + String.valueOf(length).length());
        String strM55742a = C9457sm.m55742a("Akelqh1faDmxRUSK1T9GeQ==");
        String strM55742a2 = C9457sm.m55742a("Zwk=");
        sb3.append(strM55742a);
        sb3.append(i10);
        sb3.append(strM55742a2);
        sb3.append(length);
        throw new ArrayIndexOutOfBoundsException(sb3.toString());
    }

    /* JADX INFO: renamed from: c */
    public final String m56633c() {
        Charset charsetForName = Charset.forName(C9457sm.m55742a("Hn2H4l0="));
        byte[] bArr = this.f58012a;
        return new String(bArr, 0, bArr.length, charsetForName);
    }

    /* JADX INFO: renamed from: d */
    public final C9532um m56634d(C9532um c9532um) {
        byte[] bArr = c9532um.f58012a;
        int length = bArr.length;
        byte[] bArr2 = this.f58012a;
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length2 + length];
        System.arraycopy(bArr2, 0, bArr3, 0, length2);
        System.arraycopy(bArr, 0, bArr3, length2, length);
        return m56627e(bArr3);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9532um) {
            return Arrays.equals(this.f58012a, ((C9532um) obj).f58012a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(Arrays.hashCode(this.f58012a));
    }

    public final String toString() {
        int[] iArr = {936621968, 262671172, 1099388327, 506341952, 1363551406, -1491858486, 110389885, 989492335, 981766422};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        String string = Arrays.toString(this.f58012a);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + ((i17 % 981766422) ^ i18));
        sb2.append(C9457sm.m55742a("CVC1qiQNJHikW0iU1TIPZA=="));
        sb2.append(string);
        sb2.append(C9457sm.m55742a("Ng=="));
        return sb2.toString();
    }
}
