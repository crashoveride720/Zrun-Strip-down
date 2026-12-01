package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class mt2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f52848a;

    public mt2(tf4 tf4Var) {
        this.f52848a = tf4Var;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f52848a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.lt2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new nt2(C19070s.m92453s().m99020i(), C19070s.m92453s().m99024m());
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 20;
    }
}
