package com.google.android.gms.internal.ads;

import java.util.Map;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class s31 implements z21 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21190o1 f56189a;

    public s31(InterfaceC21190o1 interfaceC21190o1) {
        this.f56189a = interfaceC21190o1;
    }

    @Override // com.google.android.gms.internal.ads.z21
    /* JADX INFO: renamed from: a */
    public final void mo46014a(Map map) {
        int iIntValue;
        String str = (String) map.get("default_queue_capacity");
        if (str == null || (iIntValue = Float.valueOf(str).intValue()) <= 0) {
            return;
        }
        this.f56189a.mo98934l(iIntValue);
    }
}
