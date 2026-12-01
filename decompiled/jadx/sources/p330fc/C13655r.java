package p330fc;

import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: fc.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C13655r {

    /* JADX INFO: renamed from: a */
    public final C13652o f76365a;

    /* JADX INFO: renamed from: b */
    public final int f76366b;

    /* JADX INFO: renamed from: c */
    public final long[] f76367c;

    /* JADX INFO: renamed from: d */
    public final int[] f76368d;

    /* JADX INFO: renamed from: e */
    public final int f76369e;

    /* JADX INFO: renamed from: f */
    public final long[] f76370f;

    /* JADX INFO: renamed from: g */
    public final int[] f76371g;

    /* JADX INFO: renamed from: h */
    public final long f76372h;

    public C13655r(C13652o c13652o, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        C15678a.m80389a(iArr.length == jArr2.length);
        C15678a.m80389a(jArr.length == jArr2.length);
        C15678a.m80389a(iArr2.length == jArr2.length);
        this.f76365a = c13652o;
        this.f76367c = jArr;
        this.f76368d = iArr;
        this.f76369e = i10;
        this.f76370f = jArr2;
        this.f76371g = iArr2;
        this.f76372h = j10;
        this.f76366b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m72873a(long j10) {
        for (int iM80632i = C15703m0.m80632i(this.f76370f, j10, true, false); iM80632i >= 0; iM80632i--) {
            if ((this.f76371g[iM80632i] & 1) != 0) {
                return iM80632i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public int m72874b(long j10) {
        for (int iM80624e = C15703m0.m80624e(this.f76370f, j10, true, false); iM80624e < this.f76370f.length; iM80624e++) {
            if ((this.f76371g[iM80624e] & 1) != 0) {
                return iM80624e;
            }
        }
        return -1;
    }
}
