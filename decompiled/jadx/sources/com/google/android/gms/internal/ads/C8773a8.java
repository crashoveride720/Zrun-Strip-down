package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.a8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8773a8 {

    /* JADX INFO: renamed from: a */
    public final C9703z7 f42613a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9293o7 f42614b;

    /* JADX INFO: renamed from: c */
    public final int f42615c;

    /* JADX INFO: renamed from: d */
    public final int f42616d;

    /* JADX INFO: renamed from: e */
    public final long f42617e;

    /* JADX INFO: renamed from: f */
    public final boolean f42618f;

    /* JADX INFO: renamed from: g */
    public int f42619g;

    /* JADX INFO: renamed from: h */
    public int f42620h;

    /* JADX INFO: renamed from: i */
    public int f42621i;

    /* JADX INFO: renamed from: j */
    public int f42622j;

    /* JADX INFO: renamed from: k */
    public int f42623k;

    /* JADX INFO: renamed from: l */
    public int f42624l;

    /* JADX INFO: renamed from: m */
    public long f42625m;

    /* JADX INFO: renamed from: n */
    public long[] f42626n;

    /* JADX INFO: renamed from: o */
    public int[] f42627o;

    public C8773a8(int i10, C9703z7 c9703z7, InterfaceC9293o7 interfaceC9293o7, boolean z10) {
        this.f42613a = c9703z7;
        this.f42618f = z10;
        int iM58551b = c9703z7.m58551b();
        boolean z11 = true;
        if (iM58551b != 1) {
            if (iM58551b == 2) {
                iM58551b = 2;
            } else {
                z11 = false;
            }
        }
        g64.m49630a(z11);
        int i11 = (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48);
        this.f42615c = (iM58551b == 2 ? 1667497984 : 1651965952) | i11;
        this.f42617e = c9703z7.m58552c();
        this.f42614b = interfaceC9293o7;
        this.f42616d = iM58551b == 2 ? i11 | 1650720768 : -1;
        this.f42625m = -1L;
        this.f42626n = new long[512];
        this.f42627o = new int[512];
        this.f42619g = c9703z7.f60848d;
    }

    /* JADX INFO: renamed from: a */
    public final void m46057a(long j10, boolean z10) {
        if (this.f42625m == -1) {
            this.f42625m = j10;
        }
        if (z10 || this.f42618f) {
            if (this.f42624l == this.f42627o.length) {
                long[] jArr = this.f42626n;
                this.f42626n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.f42627o;
                this.f42627o = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.f42626n;
            int i10 = this.f42624l;
            jArr2[i10] = j10;
            this.f42627o[i10] = this.f42623k;
            this.f42624l = i10 + 1;
        }
        this.f42623k++;
    }

    /* JADX INFO: renamed from: b */
    public final void m46058b() {
        int i10;
        this.f42626n = Arrays.copyOf(this.f42626n, this.f42624l);
        this.f42627o = Arrays.copyOf(this.f42627o, this.f42624l);
        if (!this.f42618f || this.f42613a.f60850f == 0 || (i10 = this.f42624l) <= 0) {
            return;
        }
        this.f42619g = i10;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m46059c(int i10) {
        return this.f42615c == i10 || this.f42616d == i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m46060d(int i10) {
        this.f42620h = i10;
        this.f42621i = i10;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m46061e(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        int i10 = this.f42621i;
        InterfaceC9293o7 interfaceC9293o7 = this.f42614b;
        int iMo49522d = i10 - interfaceC9293o7.mo49522d(interfaceC8845c6, i10, false);
        this.f42621i = iMo49522d;
        boolean z10 = iMo49522d == 0;
        if (z10) {
            if (this.f42620h > 0) {
                interfaceC9293o7.mo47479e(m46064h(this.f42622j), (this.f42618f || Arrays.binarySearch(this.f42627o, this.f42622j) >= 0) ? 1 : 0, this.f42620h, 0, null);
            }
            this.f42622j++;
        }
        return z10;
    }

    /* JADX INFO: renamed from: f */
    public final void m46062f(long j10) {
        if (this.f42624l == 0) {
            this.f42622j = 0;
        } else {
            this.f42622j = this.f42627o[m93.m52694O(this.f42626n, j10, true, true)];
        }
    }

    /* JADX INFO: renamed from: g */
    public final C8846c7 m46063g(long j10) {
        if (this.f42624l == 0) {
            C8958f7 c8958f7 = new C8958f7(0L, this.f42625m);
            return new C8846c7(c8958f7, c8958f7);
        }
        int iM46064h = (int) (j10 / m46064h(1));
        int iM52693N = m93.m52693N(this.f42627o, iM46064h, true, true);
        if (this.f42627o[iM52693N] == iM46064h) {
            C8958f7 c8958f7M46065i = m46065i(iM52693N);
            return new C8846c7(c8958f7M46065i, c8958f7M46065i);
        }
        C8958f7 c8958f7M46065i2 = m46065i(iM52693N);
        int i10 = iM52693N + 1;
        return i10 < this.f42626n.length ? new C8846c7(c8958f7M46065i2, m46065i(i10)) : new C8846c7(c8958f7M46065i2, c8958f7M46065i2);
    }

    /* JADX INFO: renamed from: h */
    public final long m46064h(int i10) {
        return (this.f42617e * ((long) i10)) / ((long) this.f42619g);
    }

    /* JADX INFO: renamed from: i */
    public final C8958f7 m46065i(int i10) {
        return new C8958f7(((long) this.f42627o[i10]) * m46064h(1), this.f42626n[i10]);
    }
}
