package com.google.android.gms.internal.ads;

import ae.C0195o;
import com.umeng.ccg.C11902a;
import java.util.Map;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class it0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final ht0 f50054a;

    public it0(ht0 ht0Var) {
        this.f50054a = ht0Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        String str = (String) map.get(C11902a.f67838w);
        if (str == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Action missing from video GMSG.");
        } else if (str.equals("src")) {
            String str2 = (String) map.get("src");
            if (str2 != null) {
                this.f50054a.mo49451h(str2);
            } else {
                int i11 = C21183m1.f102850b;
                C0195o.m907f("src missing from video GMSG.");
            }
        }
    }
}
