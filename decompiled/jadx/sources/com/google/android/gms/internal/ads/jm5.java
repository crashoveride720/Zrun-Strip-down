package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class jm5 {

    /* JADX INFO: renamed from: a */
    public final gy5 f50900a;

    /* JADX INFO: renamed from: b */
    public final Object f50901b;

    /* JADX INFO: renamed from: c */
    public final d06[] f50902c;

    /* JADX INFO: renamed from: d */
    public boolean f50903d;

    /* JADX INFO: renamed from: e */
    public boolean f50904e;

    /* JADX INFO: renamed from: f */
    public boolean f50905f;

    /* JADX INFO: renamed from: g */
    public km5 f50906g;

    /* JADX INFO: renamed from: h */
    public final boolean[] f50907h;

    /* JADX INFO: renamed from: i */
    public final boolean[] f50908i;

    /* JADX INFO: renamed from: j */
    public final kn5[] f50909j;

    /* JADX INFO: renamed from: k */
    public final AbstractC9510u0 f50910k;

    /* JADX INFO: renamed from: l */
    public final ym5 f50911l;

    /* JADX INFO: renamed from: m */
    public jm5 f50912m;

    /* JADX INFO: renamed from: n */
    public n06 f50913n;

    /* JADX INFO: renamed from: o */
    public C9547v0 f50914o;

    /* JADX INFO: renamed from: p */
    public long f50915p;

    public jm5(kn5[] kn5VarArr, long j10, AbstractC9510u0 abstractC9510u0, InterfaceC9659y0 interfaceC9659y0, ym5 ym5Var, km5 km5Var, C9547v0 c9547v0, long j11, boolean z10) {
        this.f50909j = kn5VarArr;
        this.f50915p = j10;
        this.f50910k = abstractC9510u0;
        this.f50911l = ym5Var;
        iy5 iy5Var = km5Var.f51484a;
        this.f50901b = iy5Var.f50140a;
        this.f50906g = km5Var;
        this.f50913n = n06.f53059d;
        this.f50914o = c9547v0;
        this.f50902c = new d06[2];
        this.f50907h = new boolean[2];
        this.f50908i = new boolean[2];
        this.f50900a = ym5Var.m58296e(iy5Var, interfaceC9659y0, km5Var.f51485b);
    }

    /* JADX INFO: renamed from: a */
    public final long m51411a() {
        return this.f50915p;
    }

    /* JADX INFO: renamed from: b */
    public final void m51412b(long j10) {
        this.f50915p = j10;
    }

    /* JADX INFO: renamed from: c */
    public final long m51413c() {
        return this.f50906g.f51485b + this.f50915p;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m51414d() {
        if (this.f50904e) {
            return !this.f50905f || this.f50900a.mo46719p() == Long.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m51415e() {
        if (this.f50904e) {
            return m51414d() || m51416f() - this.f50906g.f51485b >= -9223372036854775807L;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final long m51416f() {
        if (!this.f50904e) {
            return this.f50906g.f51485b;
        }
        long jMo46719p = this.f50905f ? this.f50900a.mo46719p() : Long.MIN_VALUE;
        return jMo46719p == Long.MIN_VALUE ? this.f50906g.f51488e : jMo46719p;
    }

    /* JADX INFO: renamed from: g */
    public final long m51417g() {
        if (this.f50904e) {
            return this.f50900a.zzc();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: h */
    public final void m51418h(float f10, AbstractC9653xv abstractC9653xv, boolean z10) throws lj5 {
        this.f50904e = true;
        this.f50913n = this.f50900a.mo46703O0();
        C9547v0 c9547v0M51421k = m51421k(f10, abstractC9653xv, z10);
        km5 km5Var = this.f50906g;
        long jMax = km5Var.f51485b;
        long j10 = km5Var.f51488e;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jM51422l = m51422l(c9547v0M51421k, jMax, false);
        long j11 = this.f50915p;
        km5 km5Var2 = this.f50906g;
        this.f50915p = j11 + (km5Var2.f51485b - jM51422l);
        this.f50906g = km5Var2.m51864a(jM51422l, km5Var2.f51486c);
    }

    /* JADX INFO: renamed from: i */
    public final void m51419i(long j10) {
        g64.m49637h(m51434x());
        if (this.f50904e) {
            this.f50900a.mo46704a(j10 - this.f50915p);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m51420j(hm5 hm5Var) {
        g64.m49637h(m51434x());
        this.f50900a.mo46706c(hm5Var);
    }

    /* JADX INFO: renamed from: k */
    public final C9547v0 m51421k(float f10, AbstractC9653xv abstractC9653xv, boolean z10) throws lj5 {
        n06 n06Var = this.f50913n;
        iy5 iy5Var = this.f50906g.f51484a;
        AbstractC9510u0 abstractC9510u0 = this.f50910k;
        kn5[] kn5VarArr = this.f50909j;
        C9547v0 c9547v0Mo54905i = abstractC9510u0.mo54905i(kn5VarArr, n06Var, iy5Var, abstractC9653xv);
        for (int i10 = 0; i10 < c9547v0Mo54905i.f58260a; i10++) {
            boolean zM56813a = c9547v0Mo54905i.m56813a(i10);
            InterfaceC9248n0[] interfaceC9248n0Arr = c9547v0Mo54905i.f58262c;
            boolean z11 = true;
            if (zM56813a) {
                if (interfaceC9248n0Arr[i10] == null) {
                    kn5VarArr[i10].mo50788k();
                    z11 = false;
                }
                g64.m49637h(z11);
            } else {
                g64.m49637h(interfaceC9248n0Arr[i10] == null);
            }
        }
        for (InterfaceC9248n0 interfaceC9248n0 : c9547v0Mo54905i.f58262c) {
        }
        return c9547v0Mo54905i;
    }

    /* JADX INFO: renamed from: l */
    public final long m51422l(C9547v0 c9547v0, long j10, boolean z10) {
        return m51423m(c9547v0, j10, false, new boolean[2]);
    }

    /* JADX INFO: renamed from: m */
    public final long m51423m(C9547v0 c9547v0, long j10, boolean z10, boolean[] zArr) {
        kn5[] kn5VarArr;
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= c9547v0.f58260a) {
                break;
            }
            boolean[] zArr2 = this.f50908i;
            if (z10 || !c9547v0.m56814b(this.f50914o, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        int i11 = 0;
        while (true) {
            kn5VarArr = this.f50909j;
            if (i11 >= 2) {
                break;
            }
            kn5VarArr[i11].mo50788k();
            i11++;
        }
        m51433w();
        this.f50914o = c9547v0;
        m51432v();
        gy5 gy5Var = this.f50900a;
        InterfaceC9248n0[] interfaceC9248n0Arr = c9547v0.f58262c;
        boolean[] zArr3 = this.f50908i;
        d06[] d06VarArr = this.f50902c;
        long jMo46716m = gy5Var.mo46716m(interfaceC9248n0Arr, zArr3, d06VarArr, zArr, j10);
        for (int i12 = 0; i12 < 2; i12++) {
            kn5VarArr[i12].mo50788k();
        }
        this.f50905f = false;
        for (int i13 = 0; i13 < 2; i13++) {
            if (d06VarArr[i13] != null) {
                g64.m49637h(c9547v0.m56813a(i13));
                kn5VarArr[i13].mo50788k();
                this.f50905f = true;
            } else {
                g64.m49637h(interfaceC9248n0Arr[i13] == null);
            }
        }
        return jMo46716m;
    }

    /* JADX INFO: renamed from: n */
    public final void m51424n() {
        m51433w();
        try {
            this.f50911l.m58297f(this.f50900a);
        } catch (RuntimeException e10) {
            t82.m56038f("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m51425o(jm5 jm5Var) {
        if (jm5Var == this.f50912m) {
            return;
        }
        m51433w();
        this.f50912m = jm5Var;
        m51432v();
    }

    /* JADX INFO: renamed from: p */
    public final jm5 m51426p() {
        return this.f50912m;
    }

    /* JADX INFO: renamed from: q */
    public final n06 m51427q() {
        return this.f50913n;
    }

    /* JADX INFO: renamed from: r */
    public final C9547v0 m51428r() {
        return this.f50914o;
    }

    /* JADX INFO: renamed from: s */
    public final void m51429s(fy5 fy5Var, long j10) {
        this.f50903d = true;
        this.f50900a.mo46707d(fy5Var, j10);
    }

    /* JADX INFO: renamed from: t */
    public final void m51430t(int i10) {
        this.f50907h[i10] = true;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m51431u(int i10) {
        return this.f50907h[i10];
    }

    /* JADX INFO: renamed from: v */
    public final void m51432v() {
        if (!m51434x()) {
            return;
        }
        int i10 = 0;
        while (true) {
            C9547v0 c9547v0 = this.f50914o;
            if (i10 >= c9547v0.f58260a) {
                return;
            }
            c9547v0.m56813a(i10);
            InterfaceC9248n0 interfaceC9248n0 = this.f50914o.f58262c[i10];
            i10++;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m51433w() {
        if (!m51434x()) {
            return;
        }
        int i10 = 0;
        while (true) {
            C9547v0 c9547v0 = this.f50914o;
            if (i10 >= c9547v0.f58260a) {
                return;
            }
            c9547v0.m56813a(i10);
            InterfaceC9248n0 interfaceC9248n0 = this.f50914o.f58262c[i10];
            i10++;
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m51434x() {
        return this.f50912m == null;
    }
}
