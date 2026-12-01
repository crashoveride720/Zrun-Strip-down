package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ms2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f52821a;

    public ms2(bi5 bi5Var, bi5 bi5Var2) {
        this.f52821a = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ms2 m53107a(bi5 bi5Var, bi5 bi5Var2) {
        return new ms2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        w94 w94VarM57299q;
        dr2 dr2VarM49429b = fr2.m49429b();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f52821a.mo45900p();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44031n5)).booleanValue()) {
            w94VarM57299q = w94.m57300r(new fv2(dr2VarM49429b, ((Integer) C19327a0.m93451c().m58502d(b40.f44049o5)).intValue(), scheduledExecutorService));
        } else {
            w94VarM57299q = w94.m57299q();
        }
        ai5.m46273b(w94VarM57299q);
        return w94VarM57299q;
    }
}
