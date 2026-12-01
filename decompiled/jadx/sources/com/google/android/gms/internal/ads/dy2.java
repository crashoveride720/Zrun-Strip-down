package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class dy2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Executor f46257a;

    /* JADX INFO: renamed from: b */
    public final String f46258b;

    public dy2(op0 op0Var, Executor executor, String str, PackageInfo packageInfo, int i10) {
        this.f46257a = executor;
        this.f46258b = str;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceFutureC16850n m48431a(Throwable th2) {
        return jf4.m51318a(new ey2(this.f46258b));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        InterfaceFutureC16850n interfaceFutureC16850nM51318a = jf4.m51318a(this.f46258b);
        by2 by2Var = new x54() { // from class: com.google.android.gms.internal.ads.by2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return new ey2((String) obj);
            }
        };
        Executor executor = this.f46257a;
        return jf4.m51325h(jf4.m51328k(interfaceFutureC16850nM51318a, by2Var, executor), Throwable.class, new pe4() { // from class: com.google.android.gms.internal.ads.ay2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f43104a.m48431a((Throwable) obj);
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 41;
    }
}
