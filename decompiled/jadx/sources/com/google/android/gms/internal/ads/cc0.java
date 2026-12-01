package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.C8690k;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class cc0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final t52 f45249a;

    public cc0(t52 t52Var) {
        C8690k.m45798j(t52Var, "The Inspector Manager must not be null");
        this.f45249a = t52Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        if (map == null || !map.containsKey("extras")) {
            return;
        }
        long j10 = Long.MAX_VALUE;
        if (map.containsKey("expires")) {
            try {
                j10 = Long.parseLong((String) map.get("expires"));
            } catch (NumberFormatException unused) {
            }
        }
        this.f45249a.m55999j((String) map.get("extras"), j10);
    }
}
