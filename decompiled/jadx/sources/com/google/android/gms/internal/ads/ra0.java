package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ra0 implements eb0 {
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        sv0 sv0Var = (sv0) obj;
        if (map.containsKey("start")) {
            sv0Var.mo54418b0().mo48924l();
        } else if (map.containsKey("stop")) {
            sv0Var.mo54418b0().mo48917f();
        } else if (map.containsKey("cancel")) {
            sv0Var.mo54418b0().mo48906Q0();
        }
    }
}
