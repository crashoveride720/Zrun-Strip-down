package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ss2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f56566a;

    /* JADX INFO: renamed from: b */
    public final bi5 f56567b;

    /* JADX INFO: renamed from: c */
    public final bi5 f56568c;

    /* JADX INFO: renamed from: d */
    public final bi5 f56569d;

    public ss2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f56566a = bi5Var;
        this.f56567b = bi5Var2;
        this.f56568c = bi5Var3;
        this.f56569d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static ss2 m55812a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new ss2(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        cu2 cu2VarMo45900p = ((eu2) this.f56566a).mo45900p();
        br2 br2Var = (br2) this.f56567b.mo45900p();
        List list = (List) this.f56568c.mo45900p();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f56569d.mo45900p();
        if (list.contains("60")) {
            return new fv2(br2Var, ((Integer) C19327a0.m93451c().m58502d(b40.f43535Ke)).intValue(), scheduledExecutorService);
        }
        return new fv2(cu2VarMo45900p, ((Integer) C19327a0.m93451c().m58502d(b40.f43535Ke)).intValue(), scheduledExecutorService);
    }
}
