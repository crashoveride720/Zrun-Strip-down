package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class bv2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f44751a;

    /* JADX INFO: renamed from: b */
    public final n32 f44752b;

    public bv2(tf4 tf4Var, n32 n32Var) {
        this.f44751a = tf4Var;
        this.f44752b = n32Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ cv2 m47366a() {
        return new cv2(this.f44752b.m53258b());
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f44751a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.av2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f43075a.m47366a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 62;
    }
}
