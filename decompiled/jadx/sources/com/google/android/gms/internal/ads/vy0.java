package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class vy0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final ny0 f58806a;

    public vy0(ny0 ny0Var) {
        this.f58806a = ny0Var;
    }

    /* JADX INFO: renamed from: b */
    public static vy0 m57194b(ny0 ny0Var) {
        return new vy0(ny0Var);
    }

    /* JADX INFO: renamed from: c */
    public static WeakReference m57195c(ny0 ny0Var) {
        WeakReference weakReferenceM53659c = ny0Var.m53659c();
        ai5.m46273b(weakReferenceM53659c);
        return weakReferenceM53659c;
    }

    /* JADX INFO: renamed from: a */
    public final WeakReference m57196a() {
        return m57195c(this.f58806a);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        return m57195c(this.f58806a);
    }
}
