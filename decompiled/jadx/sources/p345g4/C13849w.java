package p345g4;

import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: g4.w */
/* JADX INFO: loaded from: classes.dex */
public final class C13849w {

    /* JADX INFO: renamed from: a */
    public final C13846t f77020a;

    /* JADX INFO: renamed from: b */
    public final int f77021b;

    /* JADX INFO: renamed from: c */
    public final long[] f77022c;

    /* JADX INFO: renamed from: d */
    public final int[] f77023d;

    /* JADX INFO: renamed from: e */
    public final int f77024e;

    /* JADX INFO: renamed from: f */
    public final long[] f77025f;

    /* JADX INFO: renamed from: g */
    public final int[] f77026g;

    /* JADX INFO: renamed from: h */
    public final long f77027h;

    public C13849w(C13846t c13846t, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        C18598a.m90012a(iArr.length == jArr2.length);
        C18598a.m90012a(jArr.length == jArr2.length);
        C18598a.m90012a(iArr2.length == jArr2.length);
        this.f77020a = c13846t;
        this.f77022c = jArr;
        this.f77023d = iArr;
        this.f77024e = i10;
        this.f77025f = jArr2;
        this.f77026g = iArr2;
        this.f77027h = j10;
        this.f77021b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m73542a(long j10) {
        for (int iM90420g = C18643w0.m90420g(this.f77025f, j10, true, false); iM90420g >= 0; iM90420g--) {
            if ((this.f77026g[iM90420g] & 1) != 0) {
                return iM90420g;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public int m73543b(long j10) {
        for (int iM90411d = C18643w0.m90411d(this.f77025f, j10, true, false); iM90411d < this.f77025f.length; iM90411d++) {
            if ((this.f77026g[iM90411d] & 1) != 0) {
                return iM90411d;
            }
        }
        return -1;
    }
}
