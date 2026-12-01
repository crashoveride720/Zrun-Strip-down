package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class w71 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58951a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58952b;

    public w71(bi5 bi5Var, bi5 bi5Var2) {
        this.f58951a = bi5Var;
        this.f58952b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static w71 m57275a(bi5 bi5Var, bi5 bi5Var2) {
        return new w71(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((oq2) this.f58951a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f44184ve)).intValue(), (ScheduledExecutorService) this.f58952b.mo45900p());
    }
}
