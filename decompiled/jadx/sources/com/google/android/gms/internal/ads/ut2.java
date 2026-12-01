package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import p370he.C14272g1;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class ut2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f58089a;

    /* JADX INFO: renamed from: b */
    public final t53 f58090b;

    public ut2(tf4 tf4Var, t53 t53Var) {
        this.f58089a = tf4Var;
        this.f58090b = t53Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ wt2 m56709a() {
        return new wt2("requester_type_2".equals(C14272g1.m74998c(this.f58090b.f56827d)));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f58089a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.tt2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f57382a.m56709a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 21;
    }
}
