package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C8764a {

    /* JADX INFO: renamed from: a */
    public final long f42429a;

    /* JADX INFO: renamed from: b */
    public final int f42430b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public final Uri[] f42431c;

    /* JADX INFO: renamed from: d */
    public final C9332p9[] f42432d;

    /* JADX INFO: renamed from: e */
    public final int[] f42433e;

    /* JADX INFO: renamed from: f */
    public final long[] f42434f;

    /* JADX INFO: renamed from: g */
    public final String[] f42435g;

    /* JADX INFO: renamed from: h */
    public final C9200lq[] f42436h;

    /* JADX INFO: renamed from: i */
    public final long f42437i;

    /* JADX INFO: renamed from: j */
    public final boolean f42438j;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
    }

    public C8764a(long j10, int i10, int i11, int[] iArr, C9332p9[] c9332p9Arr, long[] jArr, long j11, boolean z10, String[] strArr, C9200lq[] c9200lqArr, boolean z11) {
        Uri uri;
        int length = iArr.length;
        int length2 = c9332p9Arr.length;
        int i12 = 0;
        g64.m49630a(length == length2);
        g64.m49630a(length == c9200lqArr.length);
        this.f42429a = 0L;
        this.f42430b = i10;
        this.f42433e = iArr;
        this.f42432d = c9332p9Arr;
        this.f42434f = jArr;
        this.f42437i = 0L;
        this.f42438j = false;
        this.f42431c = new Uri[length2];
        while (true) {
            Uri[] uriArr = this.f42431c;
            if (i12 >= uriArr.length) {
                this.f42435g = strArr;
                this.f42436h = c9200lqArr;
                return;
            }
            C9332p9 c9332p9 = c9332p9Arr[i12];
            if (c9332p9 == null) {
                uri = null;
            } else {
                C9216m5 c9216m5 = c9332p9.f54286b;
                c9216m5.getClass();
                uri = c9216m5.f52437a;
            }
            uriArr[i12] = uri;
            i12++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m45879a(int i10) {
        int i11;
        int i12 = i10 + 1;
        while (true) {
            int[] iArr = this.f42433e;
            if (i12 >= iArr.length || (i11 = iArr[i12]) == 0 || i11 == 1) {
                break;
            }
            i12++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public final C8764a m45880b(int i10) {
        int[] iArr = this.f42433e;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = this.f42434f;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        C9332p9[] c9332p9Arr = (C9332p9[]) Arrays.copyOf(this.f42432d, 0);
        String[] strArr = (String[]) Arrays.copyOf(this.f42435g, 0);
        C9200lq[] c9200lqArr = this.f42436h;
        return new C8764a(0L, 0, -1, iArrCopyOf, c9332p9Arr, jArrCopyOf, 0L, false, strArr, (C9200lq[]) Arrays.copyOf(c9200lqArr, Math.max(0, c9200lqArr.length)), false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8764a.class == obj.getClass()) {
            C8764a c8764a = (C8764a) obj;
            if (this.f42430b == c8764a.f42430b && Arrays.equals(this.f42432d, c8764a.f42432d) && Arrays.equals(this.f42433e, c8764a.f42433e) && Arrays.equals(this.f42434f, c8764a.f42434f) && Arrays.equals(this.f42435g, c8764a.f42435g) && Arrays.equals(this.f42436h, c8764a.f42436h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((this.f42430b * 31) - 1) * 961) + Arrays.hashCode(this.f42432d)) * 31) + Arrays.hashCode(this.f42433e)) * 31) + Arrays.hashCode(this.f42434f)) * 29791) + Arrays.hashCode(this.f42435g)) * 31) + Arrays.hashCode(this.f42436h)) * 31;
    }

    public C8764a(long j10) {
        this(0L, -1, -1, new int[0], new C9332p9[0], new long[0], 0L, false, new String[0], new C9200lq[0], false);
    }
}
