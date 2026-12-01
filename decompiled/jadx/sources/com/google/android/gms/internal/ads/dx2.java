package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class dx2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Context f46252a;

    /* JADX INFO: renamed from: b */
    public final tf4 f46253b;

    public dx2(Context context, tf4 tf4Var) {
        this.f46252a = context;
        this.f46253b = tf4Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ex2 m48418a() {
        Context context = this.f46252a;
        return new ex2(m30.m52606c(context), m30.m52607d(context));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return ((Boolean) w50.f58913b.m53280e()).booleanValue() ? this.f46253b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.cx2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f45579a.m48418a();
            }
        }) : jf4.m51318a(new ex2(-1, -1));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 59;
    }
}
