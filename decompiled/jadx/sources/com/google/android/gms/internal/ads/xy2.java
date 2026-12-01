package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class xy2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f59967a;

    /* JADX INFO: renamed from: b */
    public final List f59968b;

    public xy2(l30 l30Var, tf4 tf4Var, List list) {
        this.f59967a = tf4Var;
        this.f59968b = list;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f59967a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.wy2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new yy2(this.f59423a.f59968b);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 48;
    }
}
