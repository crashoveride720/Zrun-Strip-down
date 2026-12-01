package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes4.dex */
public final class dy5 extends p06 {

    /* JADX INFO: renamed from: l */
    public final boolean f46264l;

    /* JADX INFO: renamed from: m */
    public final C9615wu f46265m;

    /* JADX INFO: renamed from: n */
    public final C9539ut f46266n;

    /* JADX INFO: renamed from: o */
    public by5 f46267o;

    /* JADX INFO: renamed from: p */
    public ay5 f46268p;

    /* JADX INFO: renamed from: q */
    public boolean f46269q;

    /* JADX INFO: renamed from: r */
    public boolean f46270r;

    /* JADX INFO: renamed from: s */
    public boolean f46271s;

    public dy5(ky5 ky5Var, boolean z10) {
        boolean z11;
        super(ky5Var);
        if (z10) {
            ky5Var.mo52076d();
            z11 = true;
        } else {
            z11 = false;
        }
        this.f46264l = z11;
        this.f46265m = new C9615wu();
        this.f46266n = new C9539ut();
        ky5Var.mo52075D();
        this.f46267o = by5.m47401p(ky5Var.mo46748r());
    }

    @Override // com.google.android.gms.internal.ads.p06
    /* JADX INFO: renamed from: H */
    public final void mo48438H() {
        if (this.f46264l) {
            return;
        }
        this.f46269q = true;
        m54479C(null, this.f54160k);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    @Override // com.google.android.gms.internal.ads.p06
    /* JADX INFO: renamed from: I */
    public final void mo48439I(AbstractC9653xv abstractC9653xv) {
        long jM46708e;
        iy5 iy5VarM50981a = null;
        if (this.f46270r) {
            this.f46267o = this.f46267o.m47407r(abstractC9653xv);
            ay5 ay5Var = this.f46268p;
            if (ay5Var != null) {
                m48444N(ay5Var.m46718o());
            }
        } else if (abstractC9653xv.m57992g()) {
            this.f46267o = this.f46271s ? this.f46267o.m47407r(abstractC9653xv) : by5.m47402q(abstractC9653xv, C9615wu.f59351o, by5.f44804e);
        } else {
            C9615wu c9615wu = this.f46265m;
            abstractC9653xv.mo47403b(0, c9615wu, 0L);
            Object obj = c9615wu.f59353a;
            ay5 ay5Var2 = this.f46268p;
            if (ay5Var2 != null) {
                jM46708e = ay5Var2.m46708e();
                this.f46267o.mo57868o(ay5Var2.f43108a.f50140a, this.f46266n);
                this.f46267o.mo47403b(0, c9615wu, 0L);
                if (jM46708e == 0) {
                    jM46708e = 0;
                }
            } else {
                jM46708e = 0;
            }
            Pair pairM57994m = abstractC9653xv.m57994m(c9615wu, this.f46266n, 0, jM46708e);
            Object obj2 = pairM57994m.first;
            long jLongValue = ((Long) pairM57994m.second).longValue();
            this.f46267o = this.f46271s ? this.f46267o.m47407r(abstractC9653xv) : by5.m47402q(abstractC9653xv, obj, obj2);
            ay5 ay5Var3 = this.f46268p;
            if (ay5Var3 != null && m48444N(jLongValue)) {
                iy5 iy5Var = ay5Var3.f43108a;
                iy5VarM50981a = iy5Var.m50981a(m48443M(iy5Var.f50140a));
            }
        }
        this.f46271s = true;
        this.f46270r = true;
        m50959t(this.f46267o);
        if (iy5VarM50981a != null) {
            ay5 ay5Var4 = this.f46268p;
            ay5Var4.getClass();
            ay5Var4.m46721r(iy5VarM50981a);
        }
    }

    @Override // com.google.android.gms.internal.ads.p06
    /* JADX INFO: renamed from: J */
    public final iy5 mo48440J(iy5 iy5Var) {
        Object objM47408s = this.f46267o.m47408s();
        Object obj = iy5Var.f50140a;
        if (objM47408s != null && this.f46267o.m47408s().equals(obj)) {
            obj = by5.f44804e;
        }
        return iy5Var.m50981a(obj);
    }

    /* JADX INFO: renamed from: K */
    public final AbstractC9653xv m48441K() {
        return this.f46267o;
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final ay5 mo46745l(iy5 iy5Var, InterfaceC9659y0 interfaceC9659y0, long j10) {
        ay5 ay5Var = new ay5(iy5Var, interfaceC9659y0, j10);
        ay5Var.m46720q(this.f54160k);
        if (this.f46270r) {
            ay5Var.m46721r(iy5Var.m50981a(m48443M(iy5Var.f50140a)));
            return ay5Var;
        }
        this.f46268p = ay5Var;
        if (!this.f46269q) {
            this.f46269q = true;
            m54479C(null, this.f54160k);
        }
        return ay5Var;
    }

    /* JADX INFO: renamed from: M */
    public final Object m48443M(Object obj) {
        return (this.f46267o.m47408s() == null || !obj.equals(by5.f44804e)) ? obj : this.f46267o.m47408s();
    }

    /* JADX INFO: renamed from: N */
    public final boolean m48444N(long j10) {
        ay5 ay5Var = this.f46268p;
        int iMo47405e = this.f46267o.mo47405e(ay5Var.f43108a.f50140a);
        if (iMo47405e == -1) {
            return false;
        }
        by5 by5Var = this.f46267o;
        C9539ut c9539ut = this.f46266n;
        by5Var.mo47404d(iMo47405e, c9539ut, false);
        long j11 = c9539ut.f58077d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        ay5Var.m46710g(j10);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.p06, com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: a */
    public final void mo46743a(gy5 gy5Var) {
        ((ay5) gy5Var).m46722s();
        if (gy5Var == this.f46268p) {
            this.f46268p = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: j */
    public final void mo46744j(C9332p9 c9332p9) {
        if (this.f46271s) {
            by5 by5Var = this.f46267o;
            this.f46267o = by5Var.m47407r(l06.m52112p(by5Var.f58804b, c9332p9));
        } else {
            this.f46267o = by5.m47401p(c9332p9);
        }
        this.f54160k.mo46744j(c9332p9);
    }

    @Override // com.google.android.gms.internal.ads.px5, com.google.android.gms.internal.ads.ix5
    /* JADX INFO: renamed from: s */
    public final void mo46749s() {
        this.f46270r = false;
        this.f46269q = false;
        super.mo46749s();
    }
}
