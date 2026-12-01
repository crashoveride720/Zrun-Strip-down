package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class dr2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f46140a;

    public dr2(tf4 tf4Var) {
        this.f46140a = tf4Var;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f46140a.submit(new Callable(this) { // from class: com.google.android.gms.internal.ads.cr2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new er2(C19070s.m92449o().mo89628b() - C19070s.m92446l().m57519t().mo98911L0().m55207b());
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 55;
    }
}
