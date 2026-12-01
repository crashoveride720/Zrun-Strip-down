package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class sp2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Executor f56538a;

    /* JADX INFO: renamed from: b */
    public final wp0 f56539b;

    public sp2(Executor executor, wp0 wp0Var) {
        this.f56538a = executor;
        this.f56539b = wp0Var;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43797a4)).booleanValue()) {
            return jf4.m51318a(new tp2(null));
        }
        wp0 wp0Var = this.f56539b;
        return jf4.m51328k(wp0Var.m57521v(), new x54() { // from class: com.google.android.gms.internal.ads.rp2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                ArrayList arrayList = (ArrayList) obj;
                if (true == arrayList.isEmpty()) {
                    arrayList = null;
                }
                return new tp2(arrayList);
            }
        }, this.f56538a);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 10;
    }
}
