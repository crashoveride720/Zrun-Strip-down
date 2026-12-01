package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import p614rp.C18227h;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.t */
/* JADX INFO: loaded from: classes3.dex */
final class C8451t extends C8446o {

    /* JADX INFO: renamed from: f */
    final transient byte[][] f41154f;

    /* JADX INFO: renamed from: g */
    final transient int[] f41155g;

    public C8451t(C8443l c8443l, int i10) {
        super(null);
        C8455x.m44710a(c8443l.f41133b, 0L, i10);
        C8449r c8449r = c8443l.f41132a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            int i14 = c8449r.f41147c;
            int i15 = c8449r.f41146b;
            if (i14 == i15) {
                C18227h.m88594a("s.limit == s.pos");
                throw null;
            }
            i12 += i14 - i15;
            i13++;
            c8449r = c8449r.f41150f;
        }
        this.f41154f = new byte[i13][];
        this.f41155g = new int[i13 * 2];
        C8449r c8449r2 = c8443l.f41132a;
        int i16 = 0;
        while (i11 < i10) {
            byte[][] bArr = this.f41154f;
            bArr[i16] = c8449r2.f41145a;
            int i17 = c8449r2.f41147c;
            int i18 = c8449r2.f41146b;
            i11 += i17 - i18;
            if (i11 > i10) {
                i11 = i10;
            }
            int[] iArr = this.f41155g;
            iArr[i16] = i11;
            iArr[bArr.length + i16] = i18;
            c8449r2.f41148d = true;
            i16++;
            c8449r2 = c8449r2.f41150f;
        }
    }

    /* JADX INFO: renamed from: b */
    private int m44707b(int i10) {
        int iBinarySearch = Arrays.binarySearch(this.f41155g, 0, this.f41154f.length, i10 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    /* JADX INFO: renamed from: e */
    private C8446o m44708e() {
        return new C8446o(mo44691d());
    }

    private Object writeReplace() {
        return m44708e();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    /* JADX INFO: renamed from: a */
    public boolean mo44688a(int i10, byte[] bArr, int i11, int i12) {
        if (i10 < 0 || i10 > mo44690c() - i12 || i11 < 0 || i11 > bArr.length - i12) {
            return false;
        }
        int iM44707b = m44707b(i10);
        while (i12 > 0) {
            int i13 = iM44707b == 0 ? 0 : this.f41155g[iM44707b - 1];
            int iMin = Math.min(i12, ((this.f41155g[iM44707b] - i13) + i13) - i10);
            int[] iArr = this.f41155g;
            byte[][] bArr2 = this.f41154f;
            if (!C8455x.m44711a(bArr2[iM44707b], (i10 - i13) + iArr[bArr2.length + iM44707b], bArr, i11, iMin)) {
                return false;
            }
            i10 += iMin;
            i11 += iMin;
            i12 -= iMin;
            iM44707b++;
        }
        return true;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    /* JADX INFO: renamed from: c */
    public int mo44690c() {
        return this.f41155g[this.f41154f.length - 1];
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    /* JADX INFO: renamed from: d */
    public byte[] mo44691d() {
        int[] iArr = this.f41155g;
        byte[][] bArr = this.f41154f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr2 = this.f41155g;
            int i12 = iArr2[length + i10];
            int i13 = iArr2[i10];
            System.arraycopy(this.f41154f[i10], i12, bArr2, i11, i13 - i11);
            i10++;
            i11 = i13;
        }
        return bArr2;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8446o) {
            C8446o c8446o = (C8446o) obj;
            if (c8446o.mo44690c() == mo44690c() && mo44687a(0, c8446o, 0, mo44690c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    public int hashCode() {
        int i10 = this.f41137d;
        if (i10 != 0) {
            return i10;
        }
        int length = this.f41154f.length;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i11 < length) {
            byte[] bArr = this.f41154f[i11];
            int[] iArr = this.f41155g;
            int i14 = iArr[length + i11];
            int i15 = iArr[i11];
            int i16 = (i15 - i13) + i14;
            while (i14 < i16) {
                i12 = (i12 * 31) + bArr[i14];
                i14++;
            }
            i11++;
            i13 = i15;
        }
        this.f41137d = i12;
        return i12;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    public String toString() {
        return m44708e().toString();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    /* JADX INFO: renamed from: b */
    public String mo44689b() {
        return m44708e().mo44689b();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    /* JADX INFO: renamed from: a */
    public C8446o mo44685a(int i10, int i11) {
        return m44708e().mo44685a(i10, i11);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    /* JADX INFO: renamed from: a */
    public byte mo44683a(int i10) {
        C8455x.m44710a(this.f41155g[this.f41154f.length - 1], i10, 1L);
        int iM44707b = m44707b(i10);
        int i11 = iM44707b == 0 ? 0 : this.f41155g[iM44707b - 1];
        int[] iArr = this.f41155g;
        byte[][] bArr = this.f41154f;
        return bArr[iM44707b][(i10 - i11) + iArr[bArr.length + iM44707b]];
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    /* JADX INFO: renamed from: a */
    public boolean mo44687a(int i10, C8446o c8446o, int i11, int i12) {
        if (i10 < 0 || i10 > mo44690c() - i12) {
            return false;
        }
        int iM44707b = m44707b(i10);
        while (i12 > 0) {
            int i13 = iM44707b == 0 ? 0 : this.f41155g[iM44707b - 1];
            int iMin = Math.min(i12, ((this.f41155g[iM44707b] - i13) + i13) - i10);
            int[] iArr = this.f41155g;
            byte[][] bArr = this.f41154f;
            if (!c8446o.mo44688a(i11, bArr[iM44707b], (i10 - i13) + iArr[bArr.length + iM44707b], iMin)) {
                return false;
            }
            i10 += iMin;
            i11 += iMin;
            i12 -= iMin;
            iM44707b++;
        }
        return true;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8446o
    /* JADX INFO: renamed from: a */
    public String mo44686a() {
        return m44708e().mo44686a();
    }
}
