package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class ly2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f52335a;

    public ly2(C8986fz c8986fz, tf4 tf4Var, Context context) {
        this.f52335a = tf4Var;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f52335a.submit(new Callable(this) { // from class: com.google.android.gms.internal.ads.ky2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new my2(new JSONObject());
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 45;
    }
}
