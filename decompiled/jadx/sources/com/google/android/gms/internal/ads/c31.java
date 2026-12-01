package com.google.android.gms.internal.ads;

import java.util.Map;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class c31 implements z21 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21190o1 f45059a;

    public c31(InterfaceC21190o1 interfaceC21190o1) {
        this.f45059a = interfaceC21190o1;
    }

    @Override // com.google.android.gms.internal.ads.z21
    /* JADX INFO: renamed from: a */
    public final void mo46014a(Map map) {
        this.f45059a.mo98937n(Boolean.parseBoolean((String) map.get("content_url_opted_out")));
    }
}
