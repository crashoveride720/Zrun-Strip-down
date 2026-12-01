package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class h12 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f49059a;

    /* JADX INFO: renamed from: b */
    public final bi5 f49060b;

    /* JADX INFO: renamed from: c */
    public final bi5 f49061c;

    public h12(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f49059a = bi5Var;
        this.f49060b = bi5Var2;
        this.f49061c = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static h12 m50145a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new h12(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setSingleton;
        final String strM51551a = ((jz2) this.f49059a).m51551a();
        Context contextM56801a = ((uy0) this.f49060b).m56801a();
        tf4 tf4VarM57770b = x83.m57770b();
        Map mapMo45900p = ((wh5) this.f49061c).mo45900p();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44104r6)).booleanValue()) {
            C9396qz c9396qz = new C9396qz(new C9582vz(contextM56801a));
            c9396qz.m54891b(new InterfaceC9359pz() { // from class: com.google.android.gms.internal.ads.i12
                @Override // com.google.android.gms.internal.ads.InterfaceC9359pz
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46920a(y20 y20Var) {
                    y20Var.m58083K(strM51551a);
                }
            });
            setSingleton = Collections.singleton(new ym1(new k12(c9396qz, mapMo45900p), tf4VarM57770b));
        } else {
            setSingleton = Collections.EMPTY_SET;
        }
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}
