package com.google.android.gms.internal.ads;

import java.util.Map;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class e31 implements z21 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21190o1 f46707a;

    public e31(InterfaceC21190o1 interfaceC21190o1) {
        this.f46707a = interfaceC21190o1;
    }

    @Override // com.google.android.gms.internal.ads.z21
    /* JADX INFO: renamed from: a */
    public final void mo46014a(Map map) {
        this.f46707a.mo98920a(Boolean.parseBoolean((String) map.get("content_vertical_opted_out")));
    }
}
