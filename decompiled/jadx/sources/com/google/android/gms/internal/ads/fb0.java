package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.common.internal.C8690k;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class fb0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final t52 f47451a;

    public fb0(t52 t52Var) {
        C8690k.m45798j(t52Var, "The Inspector Manager must not be null");
        this.f47451a = t52Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        if (map == null || !map.containsKey("persistentData") || TextUtils.isEmpty((CharSequence) map.get("persistentData"))) {
            return;
        }
        this.f47451a.m56000k((String) map.get("persistentData"));
    }
}
