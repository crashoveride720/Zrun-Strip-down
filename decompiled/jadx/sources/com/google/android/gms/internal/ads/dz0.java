package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class dz0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f46272a;

    public dz0(bi5 bi5Var, bi5 bi5Var2) {
        this.f46272a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static dz0 m48445a(bi5 bi5Var, bi5 bi5Var2) {
        return new dz0(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setSingleton = ((Boolean) C19327a0.m93451c().m58502d(b40.f44190w2)).booleanValue() ? Collections.singleton(new ym1((z42) this.f46272a.mo45900p(), x83.m57770b())) : Collections.EMPTY_SET;
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}
