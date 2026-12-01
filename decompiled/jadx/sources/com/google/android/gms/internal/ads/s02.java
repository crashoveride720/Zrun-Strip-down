package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class s02 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f56087a;

    public s02(bi5 bi5Var, bi5 bi5Var2) {
        this.f56087a = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static s02 m55386a(bi5 bi5Var, bi5 bi5Var2) {
        return new s02(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        tf4 tf4VarM57770b = x83.m57770b();
        Set setSingleton = ((Boolean) C19327a0.m93451c().m58502d(b40.f44104r6)).booleanValue() ? Collections.singleton(new ym1(((n12) this.f56087a).mo45900p(), tf4VarM57770b)) : Collections.EMPTY_SET;
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}
