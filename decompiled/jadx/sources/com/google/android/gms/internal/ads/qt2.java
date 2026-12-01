package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class qt2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Context f55160a;

    /* JADX INFO: renamed from: b */
    public final tf4 f55161b;

    public qt2(tf4 tf4Var, Context context) {
        this.f55161b = tf4Var;
        this.f55160a = context;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rt2 m54842a() {
        C19070s.m92441g();
        return new rt2(C21148d2.m98823f0(this.f55160a));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f55161b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.pt2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f54644a.m54842a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 57;
    }
}
