package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class oq1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54013a;

    public oq1(bi5 bi5Var) {
        this.f54013a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static oq1 m53975a(bi5 bi5Var) {
        return new oq1(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setSingleton = ((lq1) this.f54013a).m52407a().m54828d() != null ? Collections.singleton("banner") : Collections.EMPTY_SET;
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}
