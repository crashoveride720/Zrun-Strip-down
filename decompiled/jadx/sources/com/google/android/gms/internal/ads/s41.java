package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class s41 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f56196a;

    /* JADX INFO: renamed from: b */
    public final bi5 f56197b;

    /* JADX INFO: renamed from: c */
    public final bi5 f56198c;

    /* JADX INFO: renamed from: d */
    public final bi5 f56199d;

    /* JADX INFO: renamed from: e */
    public final bi5 f56200e;

    /* JADX INFO: renamed from: f */
    public final bi5 f56201f;

    public s41(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f56196a = bi5Var;
        this.f56197b = bi5Var2;
        this.f56198c = bi5Var3;
        this.f56199d = bi5Var4;
        this.f56200e = bi5Var6;
        this.f56201f = bi5Var7;
    }

    /* JADX INFO: renamed from: a */
    public static s41 m55441a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new s41(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new r41(((uy0) this.f56196a).m56801a(), ((oy0) this.f56197b).mo45900p(), (ze2) this.f56198c.mo45900p(), (gz1) this.f56199d.mo45900p(), x83.m57770b(), (tf4) this.f56200e.mo45900p(), (ScheduledExecutorService) this.f56201f.mo45900p());
    }
}
