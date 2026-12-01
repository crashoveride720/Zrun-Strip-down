package com.google.android.gms.internal.ads;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class xn1 {

    /* JADX INFO: renamed from: a */
    public final m12 f59811a;

    /* JADX INFO: renamed from: b */
    public final m12 f59812b;

    /* JADX INFO: renamed from: c */
    public final wm1 f59813c;

    /* JADX INFO: renamed from: d */
    public Object f59814d;

    /* JADX INFO: renamed from: e */
    public Object f59815e;

    /* JADX INFO: renamed from: f */
    public int f59816f;

    public xn1(Object obj, Looper looper, Looper looper2, zp1 zp1Var, wm1 wm1Var) {
        this.f59811a = zp1Var.mo49555a(looper, null);
        this.f59812b = zp1Var.mo49555a(looper2, null);
        this.f59814d = obj;
        this.f59815e = obj;
        this.f59813c = wm1Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m57910a() {
        m12 m12Var = this.f59812b;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == m12Var.mo50595k()) {
            return this.f59814d;
        }
        g64.m49637h(looperMyLooper == this.f59811a.mo50595k());
        return this.f59815e;
    }

    /* JADX INFO: renamed from: b */
    public final void m57911b(x54 x54Var, final x54 x54Var2) {
        g64.m49637h(Looper.myLooper() == this.f59812b.mo50595k());
        this.f59816f++;
        m57913d(new Runnable() { // from class: com.google.android.gms.internal.ads.vl1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f58554a.m57914e(x54Var2);
            }
        });
        m57918i(x54Var.apply(this.f59814d));
    }

    /* JADX INFO: renamed from: c */
    public final void m57912c(final Object obj) {
        this.f59815e = obj;
        m57917h(new Runnable() { // from class: com.google.android.gms.internal.ads.tj1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f57040a.m57915f(obj);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m57913d(Runnable runnable) {
        m12 m12Var = this.f59811a;
        if (m12Var.mo50595k().getThread().isAlive()) {
            m12Var.mo50593i(runnable);
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m57914e(x54 x54Var) {
        final Object objApply = x54Var.apply(this.f59815e);
        this.f59815e = objApply;
        m57917h(new Runnable() { // from class: com.google.android.gms.internal.ads.uk1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f57979a.m57916g(objApply);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m57915f(Object obj) {
        if (this.f59816f == 0) {
            m57918i(obj);
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m57916g(Object obj) {
        int i10 = this.f59816f - 1;
        this.f59816f = i10;
        if (i10 == 0) {
            m57918i(obj);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m57917h(Runnable runnable) {
        m12 m12Var = this.f59812b;
        if (m12Var.mo50595k().getThread().isAlive()) {
            m12Var.mo50593i(runnable);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m57918i(Object obj) {
        Object obj2 = this.f59814d;
        this.f59814d = obj;
        if (obj2.equals(obj)) {
            return;
        }
        this.f59813c.mo55142a(obj2, obj);
    }
}
