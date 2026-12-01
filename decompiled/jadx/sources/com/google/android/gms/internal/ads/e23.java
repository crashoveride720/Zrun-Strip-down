package com.google.android.gms.internal.ads;

import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class e23 implements o23 {

    /* JADX INFO: renamed from: a */
    public final o23 f46702a;

    /* JADX INFO: renamed from: b */
    public yd1 f46703b;

    public e23(o23 o23Var) {
        this.f46702a = o23Var;
    }

    @Override // com.google.android.gms.internal.ads.o23
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceFutureC16850n mo45923a(p23 p23Var, n23 n23Var, Object obj) {
        return m48507c(p23Var, n23Var, null);
    }

    @Override // com.google.android.gms.internal.ads.o23
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final synchronized yd1 mo45926j() {
        return this.f46703b;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized InterfaceFutureC16850n m48507c(p23 p23Var, n23 n23Var, yd1 yd1Var) {
        zzcch zzcchVar;
        this.f46703b = yd1Var;
        if (yd1Var == null || (zzcchVar = p23Var.f54179a) == null) {
            return ((d23) this.f46702a).m48019c(p23Var, n23Var, yd1Var);
        }
        na1 na1VarMo48457k = yd1Var.mo48457k();
        return na1VarMo48457k.m53328c(na1VarMo48457k.m53326a(jf4.m51318a(zzcchVar)));
    }
}
