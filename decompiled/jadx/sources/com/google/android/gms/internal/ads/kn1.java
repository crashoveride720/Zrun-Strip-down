package com.google.android.gms.internal.ads;

import ae.C0202v;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class kn1 {

    /* JADX INFO: renamed from: a */
    public final List f51493a;

    /* JADX INFO: renamed from: b */
    public final nd3 f51494b;

    /* JADX INFO: renamed from: c */
    public final C0202v f51495c;

    /* JADX INFO: renamed from: d */
    public boolean f51496d;

    public kn1(z43 z43Var, nd3 nd3Var) {
        this.f51493a = z43Var.f60771p;
        this.f51494b = nd3Var;
        this.f51495c = z43Var.f60788x0;
    }

    /* JADX INFO: renamed from: a */
    public final void m51866a() {
        if (this.f51496d) {
            return;
        }
        this.f51494b.m53394a(this.f51493a, this.f51495c);
        this.f51496d = true;
    }
}
