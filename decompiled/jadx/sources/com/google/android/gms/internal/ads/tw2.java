package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import p781zd.C21145d;

/* JADX INFO: loaded from: classes4.dex */
public final class tw2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f57433a;

    /* JADX INFO: renamed from: b */
    public final Context f57434b;

    public tw2(tf4 tf4Var, Context context) {
        this.f57433a = tf4Var;
        this.f57434b = context;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rw2 m56345a() {
        return new rw2(C21145d.m98794b(this.f57434b, (String) C19327a0.m93451c().m58502d(b40.f44069p7)));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f57433a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.sw2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f56668a.m56345a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 37;
    }
}
