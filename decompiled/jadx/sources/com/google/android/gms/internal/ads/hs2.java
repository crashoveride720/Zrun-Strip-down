package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class hs2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f49458a;

    /* JADX INFO: renamed from: b */
    public final bi5 f49459b;

    /* JADX INFO: renamed from: c */
    public final bi5 f49460c;

    /* JADX INFO: renamed from: d */
    public final bi5 f49461d;

    public hs2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f49458a = bi5Var;
        this.f49459b = bi5Var2;
        this.f49460c = bi5Var3;
        this.f49461d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static hs2 m50431a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new hs2(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        sp2 sp2VarMo45900p = ((up2) this.f49458a).mo45900p();
        br2 br2Var = (br2) this.f49459b.mo45900p();
        List list = (List) this.f49460c.mo45900p();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f49461d.mo45900p();
        if (list.contains("10")) {
            return new fv2(br2Var, ((Integer) C19327a0.m93451c().m58502d(b40.f43807ae)).intValue(), scheduledExecutorService);
        }
        return new fv2(sp2VarMo45900p, ((Integer) C19327a0.m93451c().m58502d(b40.f43807ae)).intValue(), scheduledExecutorService);
    }
}
