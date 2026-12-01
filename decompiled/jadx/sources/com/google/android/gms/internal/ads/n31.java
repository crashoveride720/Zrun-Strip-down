package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class n31 implements z21 {
    @Override // com.google.android.gms.internal.ads.z21
    /* JADX INFO: renamed from: a */
    public final void mo46014a(Map map) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43949ic)).booleanValue() || map.isEmpty()) {
            return;
        }
        String str = (String) map.get("is_topics_ad_personalization_allowed");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C19070s.m92446l().m57519t().mo98936m0(Boolean.parseBoolean(str));
    }
}
