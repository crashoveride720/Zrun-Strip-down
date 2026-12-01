package com.google.android.gms.internal.ads;

import com.umeng.ccg.C11902a;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class qa0 implements eb0 {
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        sv0 sv0Var = (sv0) obj;
        String str = (String) map.get(C11902a.f67838w);
        if ("pause".equals(str)) {
            sv0Var.mo54405S();
        } else if ("resume".equals(str)) {
            sv0Var.mo54408U();
        }
    }
}
