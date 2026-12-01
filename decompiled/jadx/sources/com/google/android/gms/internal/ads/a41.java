package com.google.android.gms.internal.ads;

import java.util.Map;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class a41 implements z21 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21190o1 f42567a;

    public a41(InterfaceC21190o1 interfaceC21190o1) {
        this.f42567a = interfaceC21190o1;
    }

    @Override // com.google.android.gms.internal.ads.z21
    /* JADX INFO: renamed from: a */
    public final void mo46014a(Map map) {
        int iIntValue;
        String str = (String) map.get("total_inflight_ad_limit");
        if (str == null || (iIntValue = Float.valueOf(str).intValue()) <= 0) {
            return;
        }
        this.f42567a.mo98929h(iIntValue);
    }
}
