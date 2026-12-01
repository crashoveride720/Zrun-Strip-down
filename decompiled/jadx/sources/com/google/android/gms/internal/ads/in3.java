package com.google.android.gms.internal.ads;

import android.content.Context;
import no.InterfaceC16556a;
import p003a2.C0066a;
import p024b2.C1463g;
import p024b2.InterfaceC1462f;

/* JADX INFO: loaded from: classes4.dex */
public final class in3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f49977a;

    public in3(bi5 bi5Var, bi5 bi5Var2) {
        this.f49977a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static in3 m50773a(bi5 bi5Var, bi5 bi5Var2) {
        return new in3(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        final Context contextM55921a = ((sy0) this.f49977a).m55921a();
        mn3 mn3VarM57641b = wy0.m57641b();
        contextM55921a.getClass();
        mn3VarM57641b.getClass();
        InterfaceC1462f interfaceC1462fM7759b = C1463g.m7759b(C1463g.f6738a, gn3.f48424a, null, null, mn3VarM57641b.mo52981k(), new InterfaceC16556a() { // from class: com.google.android.gms.internal.ads.hn3
            @Override // no.InterfaceC16556a
            public final /* synthetic */ Object invoke() {
                return C0066a.m272a(contextM55921a, "ad_quality_data.pb");
            }
        }, 6, null);
        ai5.m46273b(interfaceC1462fM7759b);
        return interfaceC1462fM7759b;
    }
}
