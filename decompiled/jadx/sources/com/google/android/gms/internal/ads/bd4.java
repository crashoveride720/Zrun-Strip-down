package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Arrays;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes4.dex */
public final class bd4 implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final bd4 f44407c = new bd4(new int[0], 0, 0);

    /* JADX INFO: renamed from: a */
    public final int[] f44408a;

    /* JADX INFO: renamed from: b */
    public final int f44409b;

    public bd4(int[] iArr, int i10, int i11) {
        this.f44408a = iArr;
        this.f44409b = i11;
    }

    /* JADX INFO: renamed from: a */
    public static bd4 m46921a() {
        return f44407c;
    }

    /* JADX INFO: renamed from: b */
    public static bd4 m46922b(int i10, int i11, int i12) {
        return new bd4(new int[]{0, 2, 1}, 0, 3);
    }

    /* JADX INFO: renamed from: c */
    public static bd4 m46923c(int i10, int i11, int i12, int i13, int i14) {
        return new bd4(new int[]{0, 2, 1, 3, 4}, 0, 5);
    }

    /* JADX INFO: renamed from: d */
    public static bd4 m46924d(int i10, int i11, int i12, int i13, int i14, int i15) {
        return new bd4(new int[]{0, 2, 1, 5, 3, 4}, 0, 6);
    }

    /* JADX INFO: renamed from: e */
    public static bd4 m46925e(int i10, int... iArr) {
        int length = iArr.length;
        int i11 = length + 1;
        int[] iArr2 = new int[i11];
        iArr2[0] = 0;
        System.arraycopy(iArr, 0, iArr2, 1, length);
        return new bd4(iArr2, 0, i11);
    }

    /* JADX INFO: renamed from: f */
    public static bd4 m46926f(int[] iArr) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        return new bd4(iArrCopyOf, 0, iArrCopyOf.length);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bd4)) {
            return false;
        }
        bd4 bd4Var = (bd4) obj;
        int i10 = this.f44409b;
        if (i10 != bd4Var.f44409b) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (m46928h(i11) != bd4Var.m46928h(i11)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final int m46927g() {
        return this.f44409b;
    }

    /* JADX INFO: renamed from: h */
    public final int m46928h(int i10) {
        g64.m49641l(i10, this.f44409b, "index");
        return this.f44408a[i10];
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (int i10 = 0; i10 < this.f44409b; i10++) {
            iHashCode = (iHashCode * 31) + Integer.hashCode(this.f44408a[i10]);
        }
        return iHashCode;
    }

    public final String toString() {
        int i10 = this.f44409b;
        if (i10 == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder(i10 * 5);
        sb2.append('[');
        int[] iArr = this.f44408a;
        sb2.append(iArr[0]);
        for (int i11 = 1; i11 < i10; i11++) {
            sb2.append(", ");
            sb2.append(iArr[i11]);
        }
        sb2.append(']');
        return sb2.toString();
    }
}
