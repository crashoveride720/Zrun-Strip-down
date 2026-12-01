package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ws2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f59294a;

    /* JADX INFO: renamed from: b */
    public final bi5 f59295b;

    /* JADX INFO: renamed from: c */
    public final bi5 f59296c;

    public ws2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f59294a = bi5Var2;
        this.f59295b = bi5Var3;
        this.f59296c = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static ws2 m57581a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new ws2(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        lu2 lu2VarM53622b = nu2.m53622b();
        br2 br2Var = (br2) this.f59294a.mo45900p();
        List list = (List) this.f59295b.mo45900p();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f59296c.mo45900p();
        if (list.contains("24")) {
            return new fv2(br2Var, ((Integer) C19327a0.m93451c().m58502d(b40.f43843ce)).intValue(), scheduledExecutorService);
        }
        return new fv2(lu2VarM53622b, ((Integer) C19327a0.m93451c().m58502d(b40.f43843ce)).intValue(), scheduledExecutorService);
    }
}
