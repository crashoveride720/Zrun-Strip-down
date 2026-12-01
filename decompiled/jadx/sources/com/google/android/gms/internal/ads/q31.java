package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Map;
import p657ud.C19070s;
import p781zd.C21145d;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class q31 implements z21 {

    /* JADX INFO: renamed from: a */
    public final Context f54787a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21190o1 f54788b = C19070s.m92446l().m57519t();

    public q31(Context context) {
        this.f54787a = context;
    }

    @Override // com.google.android.gms.internal.ads.z21
    /* JADX INFO: renamed from: a */
    public final void mo46014a(Map map) {
        String str;
        if (map.isEmpty() || (str = (String) map.get("gad_idless")) == null) {
            return;
        }
        InterfaceC21190o1 interfaceC21190o1 = this.f54788b;
        boolean z10 = Boolean.parseBoolean(str);
        interfaceC21190o1.mo98919V0(z10);
        if (z10) {
            C21145d.m98793a(this.f54787a);
        }
    }
}
