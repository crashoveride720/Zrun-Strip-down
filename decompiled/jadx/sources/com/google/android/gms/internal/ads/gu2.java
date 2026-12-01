package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class gu2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f48625a;

    /* JADX INFO: renamed from: b */
    public final t52 f48626b;

    public gu2(tf4 tf4Var, t52 t52Var) {
        this.f48625a = tf4Var;
        this.f48626b = t52Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hu2 m50045a() {
        t52 t52Var = this.f48626b;
        return new hu2(t52Var.m55997h(), t52Var.m55994e(), C19070s.m92453s().m99022k(), t52Var.m56007r(), t52Var.m56003n());
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f48625a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.fu2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f47746a.m50045a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 23;
    }
}
