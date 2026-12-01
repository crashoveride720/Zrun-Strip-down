package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class dt2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f46169a;

    /* JADX INFO: renamed from: b */
    public final bi5 f46170b;

    /* JADX INFO: renamed from: c */
    public final bi5 f46171c;

    /* JADX INFO: renamed from: d */
    public final bi5 f46172d;

    public dt2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f46169a = bi5Var;
        this.f46170b = bi5Var2;
        this.f46171c = bi5Var3;
        this.f46172d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static dt2 m48355a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new dt2(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        lw2 lw2VarMo45900p = ((nw2) this.f46169a).mo45900p();
        br2 br2Var = (br2) this.f46170b.mo45900p();
        List list = (List) this.f46171c.mo45900p();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f46172d.mo45900p();
        if (list.contains("35")) {
            return new fv2(br2Var, ((Integer) C19327a0.m93451c().m58502d(b40.f43755Xd)).intValue(), scheduledExecutorService);
        }
        return new fv2(lw2VarMo45900p, ((Integer) C19327a0.m93451c().m58502d(b40.f43755Xd)).intValue(), scheduledExecutorService);
    }
}
