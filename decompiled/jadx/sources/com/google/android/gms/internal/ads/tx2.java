package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class tx2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f57437a;

    /* JADX INFO: renamed from: b */
    public final bi5 f57438b;

    /* JADX INFO: renamed from: c */
    public final bi5 f57439c;

    /* JADX INFO: renamed from: d */
    public final bi5 f57440d;

    /* JADX INFO: renamed from: e */
    public final bi5 f57441e;

    /* JADX INFO: renamed from: f */
    public final bi5 f57442f;

    public tx2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f57437a = bi5Var;
        this.f57438b = bi5Var2;
        this.f57439c = bi5Var4;
        this.f57440d = bi5Var5;
        this.f57441e = bi5Var6;
        this.f57442f = bi5Var7;
    }

    /* JADX INFO: renamed from: a */
    public static tx2 m56347a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new tx2(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new rx2(((oy0) this.f57437a).mo45900p(), ((uy0) this.f57438b).m56801a(), x83.m57770b(), (ScheduledExecutorService) this.f57439c.mo45900p(), ((df2) this.f57440d).mo45900p(), ((he1) this.f57441e).m50317a(), ((lz0) this.f57442f).m52554a());
    }
}
