package com.google.android.gms.internal.ads;

import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes4.dex */
public final class dd4 implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final dd4 f45903c = new dd4(new long[0], 0, 0);

    /* JADX INFO: renamed from: a */
    public final long[] f45904a;

    /* JADX INFO: renamed from: b */
    public final int f45905b;

    public dd4(long[] jArr, int i10, int i11) {
        this.f45904a = jArr;
        this.f45905b = i11;
    }

    /* JADX INFO: renamed from: a */
    public static cd4 m48184a(int i10) {
        return new cd4(i10);
    }

    /* JADX INFO: renamed from: b */
    public final int m48186b() {
        return this.f45905b;
    }

    /* JADX INFO: renamed from: c */
    public final long m48187c(int i10) {
        g64.m49641l(i10, this.f45905b, "index");
        return this.f45904a[i10];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dd4)) {
            return false;
        }
        dd4 dd4Var = (dd4) obj;
        int i10 = this.f45905b;
        if (i10 != dd4Var.f45905b) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (m48187c(i11) != dd4Var.m48187c(i11)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (int i10 = 0; i10 < this.f45905b; i10++) {
            iHashCode = (iHashCode * 31) + Long.hashCode(this.f45904a[i10]);
        }
        return iHashCode;
    }

    public final String toString() {
        int i10 = this.f45905b;
        if (i10 == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder(i10 * 5);
        sb2.append('[');
        long[] jArr = this.f45904a;
        sb2.append(jArr[0]);
        for (int i11 = 1; i11 < i10; i11++) {
            sb2.append(", ");
            sb2.append(jArr[i11]);
        }
        sb2.append(']');
        return sb2.toString();
    }

    public /* synthetic */ dd4(long[] jArr, int i10, int i11, byte[] bArr) {
        this(jArr, 0, i11);
    }
}
