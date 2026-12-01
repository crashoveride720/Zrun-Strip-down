package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ty2 implements ww2 {
    public ty2(lp0 lp0Var, tf4 tf4Var, String str) {
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        final InterfaceFutureC16850n interfaceFutureC16850nM51318a = jf4.m51318a(null);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43818b7)).booleanValue()) {
            interfaceFutureC16850nM51318a = jf4.m51318a(null);
        }
        final InterfaceFutureC16850n interfaceFutureC16850nM51318a2 = jf4.m51318a(null);
        return jf4.m51332o(interfaceFutureC16850nM51318a, interfaceFutureC16850nM51318a2).m50329a(new Callable() { // from class: com.google.android.gms.internal.ads.sy2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new uy2((String) interfaceFutureC16850nM51318a.get(), (String) interfaceFutureC16850nM51318a2.get());
            }
        }, kq0.f51517a);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 47;
    }
}
