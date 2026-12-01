package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class az2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f43140a;

    public az2(hk0 hk0Var, ScheduledExecutorService scheduledExecutorService, Context context) {
        this.f43140a = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return jf4.m51328k(jf4.m51326i(jf4.m51318a(new Bundle()), ((Long) C19327a0.m93451c().m58502d(b40.f44139t5)).longValue(), TimeUnit.MILLISECONDS, this.f43140a), new x54() { // from class: com.google.android.gms.internal.ads.zy2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return new bz2((Bundle) obj);
            }
        }, kq0.f51517a);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 49;
    }
}
