package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Map;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class bx1 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final u80 f44779a;

    /* JADX INFO: renamed from: b */
    public final px1 f44780b;

    /* JADX INFO: renamed from: c */
    public final lh5 f44781c;

    public bx1(qs1 qs1Var, gs1 gs1Var, px1 px1Var, lh5 lh5Var) {
        this.f44779a = qs1Var.m54831g(gs1Var.m49925s());
        this.f44780b = px1Var;
        this.f44781c = lh5Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        String str = (String) map.get("asset");
        try {
            this.f44779a.mo53762h3((k80) this.f44781c.m52294p(), str);
        } catch (RemoteException e10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 40);
            sb2.append("Failed to call onCustomClick for asset ");
            sb2.append(str);
            sb2.append(".");
            String string = sb2.toString();
            int i10 = C21183m1.f102850b;
            C0195o.m908g(string, e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m47386b() {
        if (this.f44779a == null) {
            return;
        }
        this.f44780b.m54462d("/nativeAdCustomClick", this);
    }
}
