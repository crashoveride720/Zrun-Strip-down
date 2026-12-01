package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Map;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class u90 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final v90 f57834a;

    public u90(v90 v90Var) {
        this.f57834a = v90Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        String str = (String) map.get("name");
        if (str != null) {
            this.f57834a.mo46297c0(str, (String) map.get("info"));
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("App event with no name parameter.");
        }
    }
}
