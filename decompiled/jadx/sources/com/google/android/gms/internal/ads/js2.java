package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class js2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f50971a;

    /* JADX INFO: renamed from: b */
    public final bi5 f50972b;

    /* JADX INFO: renamed from: c */
    public final bi5 f50973c;

    /* JADX INFO: renamed from: d */
    public final bi5 f50974d;

    public js2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f50971a = bi5Var;
        this.f50972b = bi5Var2;
        this.f50973c = bi5Var3;
        this.f50974d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static js2 m51474a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new js2(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        jq2 jq2VarMo45900p = ((lq2) this.f50971a).mo45900p();
        br2 br2Var = (br2) this.f50972b.mo45900p();
        List list = (List) this.f50973c.mo45900p();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f50974d.mo45900p();
        if (list.contains("13")) {
            return new fv2(br2Var, ((Integer) C19327a0.m93451c().m58502d(b40.f43968je)).intValue(), scheduledExecutorService);
        }
        return new fv2(jq2VarMo45900p, ((Integer) C19327a0.m93451c().m58502d(b40.f43968je)).intValue(), scheduledExecutorService);
    }
}
