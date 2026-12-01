package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class wr3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f59280a;

    /* JADX INFO: renamed from: b */
    public final bi5 f59281b;

    /* JADX INFO: renamed from: c */
    public final bi5 f59282c;

    /* JADX INFO: renamed from: d */
    public final bi5 f59283d;

    /* JADX INFO: renamed from: e */
    public final bi5 f59284e;

    public wr3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f59280a = bi5Var;
        this.f59281b = bi5Var2;
        this.f59282c = bi5Var3;
        this.f59283d = bi5Var4;
        this.f59284e = bi5Var5;
    }

    /* JADX INFO: renamed from: a */
    public static wr3 m57578a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        return new wr3(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        Context context = (Context) this.f59280a.mo45900p();
        yq3 yq3Var = (yq3) this.f59281b.mo45900p();
        ExecutorService executorService = (ExecutorService) this.f59282c.mo45900p();
        qq3 qq3Var = (qq3) this.f59283d.mo45900p();
        np3 np3Var = (np3) this.f59284e.mo45900p();
        return new as3(context, yq3Var, executorService, qq3Var, new Random(), np3Var.m53546D0().m51458f0(), np3Var.m53546D0().m51460h0(), np3Var.m53546D0().m51461i0(), np3Var.m53546D0().m51459g0(), np3Var.m53544B0(), np3Var.m53579u0(), np3Var.m53577s0() - 1);
    }
}
