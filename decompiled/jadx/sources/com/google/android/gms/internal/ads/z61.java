package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class z61 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f60829a;

    /* JADX INFO: renamed from: b */
    public final bi5 f60830b;

    /* JADX INFO: renamed from: c */
    public final bi5 f60831c;

    /* JADX INFO: renamed from: d */
    public final bi5 f60832d;

    /* JADX INFO: renamed from: e */
    public final bi5 f60833e;

    /* JADX INFO: renamed from: f */
    public final bi5 f60834f;

    /* JADX INFO: renamed from: g */
    public final bi5 f60835g;

    /* JADX INFO: renamed from: h */
    public final bi5 f60836h;

    /* JADX INFO: renamed from: i */
    public final bi5 f60837i;

    /* JADX INFO: renamed from: j */
    public final bi5 f60838j;

    public z61(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7, bi5 bi5Var8, bi5 bi5Var9, bi5 bi5Var10) {
        this.f60829a = bi5Var;
        this.f60830b = bi5Var2;
        this.f60831c = bi5Var3;
        this.f60832d = bi5Var4;
        this.f60833e = bi5Var5;
        this.f60834f = bi5Var6;
        this.f60835g = bi5Var7;
        this.f60836h = bi5Var8;
        this.f60837i = bi5Var9;
        this.f60838j = bi5Var10;
    }

    /* JADX INFO: renamed from: b */
    public static z61 m58543b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7, bi5 bi5Var8, bi5 bi5Var9, bi5 bi5Var10) {
        return new z61(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7, bi5Var8, bi5Var9, bi5Var10);
    }

    /* JADX INFO: renamed from: c */
    public static y61 m58544c(e91 e91Var, Context context, a53 a53Var, View view, sv0 sv0Var, d91 d91Var, qs1 qs1Var, in1 in1Var, lh5 lh5Var, Executor executor) {
        return new y61(e91Var, context, a53Var, view, sv0Var, d91Var, qs1Var, in1Var, lh5Var, executor);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final y61 mo45900p() {
        return new y61(((rb1) this.f60829a).mo45900p(), (Context) this.f60830b.mo45900p(), ((g71) this.f60831c).m49650a(), ((e71) this.f60832d).m48583a(), ((u71) this.f60833e).m56435a(), ((h71) this.f60834f).m50191a(), ((lq1) this.f60835g).m52407a(), (in1) this.f60836h.mo45900p(), rh5.m55123b(this.f60837i), (Executor) this.f60838j.mo45900p());
    }
}
