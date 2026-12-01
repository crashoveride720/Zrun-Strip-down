package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public abstract class yi5 implements in5, kn5 {

    /* JADX INFO: renamed from: b */
    public final int f60275b;

    /* JADX INFO: renamed from: d */
    public ln5 f60277d;

    /* JADX INFO: renamed from: e */
    public int f60278e;

    /* JADX INFO: renamed from: f */
    public oq5 f60279f;

    /* JADX INFO: renamed from: g */
    public zp1 f60280g;

    /* JADX INFO: renamed from: h */
    public int f60281h;

    /* JADX INFO: renamed from: i */
    public d06 f60282i;

    /* JADX INFO: renamed from: j */
    public lv5[] f60283j;

    /* JADX INFO: renamed from: k */
    public long f60284k;

    /* JADX INFO: renamed from: l */
    public long f60285l;

    /* JADX INFO: renamed from: n */
    public boolean f60287n;

    /* JADX INFO: renamed from: o */
    public boolean f60288o;

    /* JADX INFO: renamed from: q */
    public iy5 f60290q;

    /* JADX INFO: renamed from: s */
    public jn5 f60292s;

    /* JADX INFO: renamed from: a */
    public final Object f60274a = new Object();

    /* JADX INFO: renamed from: c */
    public final dm5 f60276c = new dm5();

    /* JADX INFO: renamed from: m */
    public long f60286m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: p */
    public AbstractC9653xv f60289p = AbstractC9653xv.f59903a;

    /* JADX INFO: renamed from: r */
    public long f60291r = -9223372036854775807L;

    public yi5(int i10) {
        this.f60275b = i10;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: A */
    public final boolean mo50774A() {
        return this.f60286m == Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: B */
    public final void mo50775B(ln5 ln5Var, lv5[] lv5VarArr, d06 d06Var, long j10, boolean z10, boolean z11, long j11, long j12, iy5 iy5Var) throws lj5 {
        g64.m49637h(this.f60281h == 0);
        this.f60277d = ln5Var;
        this.f60290q = iy5Var;
        this.f60281h = 1;
        mo45973b0(z10, z11);
        mo50792s(lv5VarArr, d06Var, j11, j12, iy5Var);
        m58256Z(j11, z10, true);
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: D */
    public final d06 mo50776D() {
        return this.f60282i;
    }

    /* JADX INFO: renamed from: E */
    public abstract void mo45939E(long j10, boolean z10, boolean z11) throws lj5;

    /* JADX INFO: renamed from: F */
    public void mo45941F() throws lj5 {
    }

    /* JADX INFO: renamed from: G */
    public void mo45943G() {
    }

    /* JADX INFO: renamed from: H */
    public abstract void mo45945H();

    /* JADX INFO: renamed from: I */
    public void mo45947I() {
    }

    /* JADX INFO: renamed from: J */
    public void mo45949J() {
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: J0 */
    public final long mo50777J0() {
        return this.f60286m;
    }

    /* JADX INFO: renamed from: K */
    public void mo56760K(AbstractC9653xv abstractC9653xv) {
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: K0 */
    public final void mo50778K0() {
        this.f60287n = true;
    }

    /* JADX INFO: renamed from: L */
    public final long m58242L() {
        return this.f60285l;
    }

    /* JADX INFO: renamed from: M */
    public final dm5 m58243M() {
        dm5 dm5Var = this.f60276c;
        dm5Var.f46059a = null;
        dm5Var.f46060b = null;
        return dm5Var;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: M0 */
    public final boolean mo50779M0() {
        return this.f60287n;
    }

    /* JADX INFO: renamed from: N */
    public final lv5[] m58244N() {
        lv5[] lv5VarArr = this.f60283j;
        lv5VarArr.getClass();
        return lv5VarArr;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: N0 */
    public final void mo50780N0() {
        g64.m49637h(this.f60281h == 2);
        this.f60281h = 1;
        mo45943G();
    }

    /* JADX INFO: renamed from: O */
    public final ln5 m58245O() {
        ln5 ln5Var = this.f60277d;
        ln5Var.getClass();
        return ln5Var;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: O0 */
    public final void mo50781O0() throws IOException {
        d06 d06Var = this.f60282i;
        d06Var.getClass();
        d06Var.mo47424j();
    }

    /* JADX INFO: renamed from: P */
    public final oq5 m58246P() {
        oq5 oq5Var = this.f60279f;
        oq5Var.getClass();
        return oq5Var;
    }

    /* JADX INFO: renamed from: Q */
    public final zp1 m58247Q() {
        zp1 zp1Var = this.f60280g;
        zp1Var.getClass();
        return zp1Var;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: Q0 */
    public final void mo50782Q0() {
        g64.m49637h(this.f60281h == 0);
        mo45949J();
    }

    /* JADX INFO: renamed from: R */
    public final AbstractC9653xv m58248R() {
        return this.f60289p;
    }

    /* JADX INFO: renamed from: S */
    public final iy5 m58249S() {
        return this.f60290q;
    }

    /* JADX INFO: renamed from: T */
    public final long m58250T() {
        return this.f60291r;
    }

    /* JADX INFO: renamed from: U */
    public final lj5 m58251U(Throwable th2, lv5 lv5Var, boolean z10, int i10) {
        int iMo47995g = 4;
        if (lv5Var != null && !this.f60288o) {
            this.f60288o = true;
            try {
                iMo47995g = mo47995g(lv5Var) & 7;
            } catch (lj5 unused) {
            } finally {
                this.f60288o = false;
            }
        }
        return lj5.m52322b(th2, mo45976c(), this.f60278e, lv5Var, iMo47995g, this.f60290q, z10, i10);
    }

    /* JADX INFO: renamed from: V */
    public final int m58252V(dm5 dm5Var, wi5 wi5Var, int i10) {
        d06 d06Var = this.f60282i;
        d06Var.getClass();
        int iMo47419b = d06Var.mo47419b(dm5Var, wi5Var, i10);
        if (iMo47419b == -4) {
            int i11 = i10 & 1;
            if (wi5Var.m54706b()) {
                if (i11 == 0) {
                    this.f60286m = Long.MIN_VALUE;
                }
                return this.f60287n ? -4 : -3;
            }
            long j10 = wi5Var.f59111e + this.f60284k;
            wi5Var.f59111e = j10;
            if (i11 == 0) {
                this.f60286m = Math.max(this.f60286m, j10);
                return -4;
            }
        } else if (iMo47419b == -5) {
            lv5 lv5Var = dm5Var.f46060b;
            lv5Var.getClass();
            long j11 = lv5Var.f52286u;
            if (j11 != Long.MAX_VALUE) {
                gt5 gt5VarM52485a = lv5Var.m52485a();
                gt5VarM52485a.m50032z0(j11 + this.f60284k);
                dm5Var.f46060b = gt5VarM52485a.m50013q();
                return -5;
            }
        }
        return iMo47419b;
    }

    /* JADX INFO: renamed from: W */
    public final int m58253W(long j10) {
        d06 d06Var = this.f60282i;
        d06Var.getClass();
        return d06Var.mo47418a(j10 - this.f60284k);
    }

    /* JADX INFO: renamed from: X */
    public final boolean m58254X() {
        if (mo50774A()) {
            return this.f60287n;
        }
        d06 d06Var = this.f60282i;
        d06Var.getClass();
        return d06Var.zzc();
    }

    /* JADX INFO: renamed from: Y */
    public final void m58255Y() {
        jn5 jn5Var;
        synchronized (this.f60274a) {
            jn5Var = this.f60292s;
        }
        if (jn5Var != null) {
            jn5Var.mo51441a(this);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m58256Z(long j10, boolean z10, boolean z11) throws lj5 {
        this.f60287n = false;
        this.f60285l = j10;
        this.f60286m = j10;
        if (!z11) {
            z11 = m58253W(j10) != 0;
        }
        mo45939E(j10, z10, z11);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m58257a0() {
        iy5 iy5Var;
        int iMo47405e;
        if (this.f60289p.m57992g() || (iy5Var = this.f60290q) == null || (iMo47405e = this.f60289p.mo47405e(iy5Var.f50140a)) == -1) {
            this.f60291r = -9223372036854775807L;
            return;
        }
        C9539ut c9539utMo47404d = this.f60289p.mo47404d(iMo47405e, new C9539ut(), false);
        this.f60291r = c9539utMo47404d.f58077d;
        int i10 = iy5Var.f50141b;
        if (i10 != -1) {
            this.f60291r = c9539utMo47404d.f58080g.m57438a(i10).f42434f[iy5Var.f50142c];
            return;
        }
        int i11 = iy5Var.f50144e;
        if (i11 != -1) {
            long j10 = c9539utMo47404d.f58080g.m57438a(i11).f42429a;
            this.f60291r = 0L;
        }
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: b */
    public final void mo50783b(long j10, boolean z10) throws lj5 {
        m58256Z(j10, false, z10);
    }

    /* JADX INFO: renamed from: b0 */
    public void mo45973b0(boolean z10, boolean z11) throws lj5 {
    }

    /* JADX INFO: renamed from: c0 */
    public abstract void mo45977c0(lv5[] lv5VarArr, long j10, long j11, iy5 iy5Var) throws lj5;

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: d */
    public final void mo50784d(int i10, oq5 oq5Var, zp1 zp1Var) {
        this.f60278e = i10;
        this.f60279f = oq5Var;
        this.f60280g = zp1Var;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: f */
    public final void mo50785f() {
        g64.m49637h(this.f60281h == 0);
        dm5 dm5Var = this.f60276c;
        dm5Var.f46059a = null;
        dm5Var.f46060b = null;
        mo45947I();
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: i */
    public final int mo50786i() {
        return this.f60281h;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: j */
    public im5 mo50787j() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.in5, com.google.android.gms.internal.ads.kn5
    /* JADX INFO: renamed from: k */
    public final int mo50788k() {
        return this.f60275b;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: l */
    public final void mo50789l() {
        g64.m49637h(this.f60281h == 1);
        dm5 dm5Var = this.f60276c;
        dm5Var.f46059a = null;
        dm5Var.f46060b = null;
        this.f60281h = 0;
        this.f60282i = null;
        this.f60283j = null;
        this.f60287n = false;
        mo45945H();
        this.f60290q = null;
        this.f60291r = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: m */
    public int mo51868m() throws lj5 {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: n */
    public final void mo50790n(AbstractC9653xv abstractC9653xv) {
        if (Objects.equals(this.f60289p, abstractC9653xv)) {
            return;
        }
        this.f60289p = abstractC9653xv;
        m58257a0();
        mo56760K(this.f60289p);
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: p */
    public final kn5 mo50791p() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: s */
    public final void mo50792s(lv5[] lv5VarArr, d06 d06Var, long j10, long j11, iy5 iy5Var) throws lj5 {
        g64.m49637h(!this.f60287n);
        this.f60282i = d06Var;
        this.f60290q = iy5Var;
        m58257a0();
        if (this.f60286m == Long.MIN_VALUE) {
            this.f60286m = j10;
        }
        this.f60283j = lv5VarArr;
        this.f60284k = j11;
        mo45977c0(lv5VarArr, j10, j11, iy5Var);
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: t */
    public final void mo50793t() throws lj5 {
        g64.m49637h(this.f60281h == 1);
        this.f60281h = 2;
        mo45941F();
    }

    @Override // com.google.android.gms.internal.ads.kn5
    /* JADX INFO: renamed from: w */
    public final void mo51869w() {
        synchronized (this.f60274a) {
            this.f60292s = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.kn5
    /* JADX INFO: renamed from: x */
    public final void mo51870x(jn5 jn5Var) {
        synchronized (this.f60274a) {
            this.f60292s = jn5Var;
        }
    }

    @Override // com.google.android.gms.internal.ads.dn5
    /* JADX INFO: renamed from: y */
    public void mo45991y(int i10, Object obj) throws lj5 {
    }
}
