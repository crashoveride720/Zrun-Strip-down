package com.google.android.gms.internal.ads;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class en5 {

    /* JADX INFO: renamed from: a */
    public final dn5 f47046a;

    /* JADX INFO: renamed from: b */
    public final cn5 f47047b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9653xv f47048c;

    /* JADX INFO: renamed from: d */
    public int f47049d;

    /* JADX INFO: renamed from: e */
    public Object f47050e;

    /* JADX INFO: renamed from: f */
    public final Looper f47051f;

    /* JADX INFO: renamed from: g */
    public final int f47052g;

    /* JADX INFO: renamed from: h */
    public boolean f47053h;

    /* JADX INFO: renamed from: i */
    public boolean f47054i;

    public en5(cn5 cn5Var, dn5 dn5Var, AbstractC9653xv abstractC9653xv, int i10, zp1 zp1Var, Looper looper) {
        this.f47047b = cn5Var;
        this.f47046a = dn5Var;
        this.f47048c = abstractC9653xv;
        this.f47051f = looper;
        this.f47052g = i10;
    }

    /* JADX INFO: renamed from: a */
    public final dn5 m48792a() {
        return this.f47046a;
    }

    /* JADX INFO: renamed from: b */
    public final en5 m48793b(int i10) {
        g64.m49637h(!this.f47053h);
        this.f47049d = i10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final int m48794c() {
        return this.f47049d;
    }

    /* JADX INFO: renamed from: d */
    public final en5 m48795d(Object obj) {
        g64.m49637h(!this.f47053h);
        this.f47050e = obj;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final Object m48796e() {
        return this.f47050e;
    }

    /* JADX INFO: renamed from: f */
    public final Looper m48797f() {
        return this.f47051f;
    }

    /* JADX INFO: renamed from: g */
    public final en5 m48798g() {
        g64.m49637h(!this.f47053h);
        this.f47053h = true;
        this.f47047b.mo47117d(this);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized boolean m48799h() {
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m48800i(boolean z10) {
        this.f47054i = z10 | this.f47054i;
        notifyAll();
    }
}
