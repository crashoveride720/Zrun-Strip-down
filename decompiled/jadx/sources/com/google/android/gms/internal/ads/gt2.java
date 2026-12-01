package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class gt2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f48569a;

    /* JADX INFO: renamed from: b */
    public final bi5 f48570b;

    /* JADX INFO: renamed from: c */
    public final bi5 f48571c;

    /* JADX INFO: renamed from: d */
    public final bi5 f48572d;

    public gt2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f48569a = bi5Var;
        this.f48570b = bi5Var2;
        this.f48571c = bi5Var3;
        this.f48572d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static gt2 m49947a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new gt2(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        mx2 mx2VarMo45900p = ((nx2) this.f48569a).mo45900p();
        br2 br2Var = (br2) this.f48570b.mo45900p();
        List list = (List) this.f48571c.mo45900p();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f48572d.mo45900p();
        if (list.contains("39")) {
            return new fv2(br2Var, ((Integer) C19327a0.m93451c().m58502d(b40.f43704Ud)).intValue(), scheduledExecutorService);
        }
        return new fv2(mx2VarMo45900p, ((Integer) C19327a0.m93451c().m58502d(b40.f43704Ud)).intValue(), scheduledExecutorService);
    }
}
