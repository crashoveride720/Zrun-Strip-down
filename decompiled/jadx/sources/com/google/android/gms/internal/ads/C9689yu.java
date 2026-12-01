package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.reflect.InvocationTargetException;
import p680vd.C19327a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9689yu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public final View f60504h;

    public C9689yu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11, View view) {
        super(c9203lt, "VzDqK2Qhy8m7H6PB3RHMrYQm7t7BOqRME2wj8aNqSR2BjSd40n1j7ifz58mO7qiY", "hfynBEe6dOlNQP0Wi5l4Y33EmMRACcuQi8Wz4tphvls=", c9497to, i10, 57);
        this.f60504h = view;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        View view = this.f60504h;
        if (view != null) {
            Boolean bool = (Boolean) C19327a0.m93451c().m58502d(b40.f44246z4);
            Boolean bool2 = (Boolean) C19327a0.m93451c().m58502d(b40.f43584Nc);
            C9353pt c9353pt = new C9353pt((String) this.f44744e.invoke(null, view, this.f44740a.m52443b().getResources().getDisplayMetrics(), bool, bool2));
            C9498tp c9498tpM56662f0 = C9535up.m56662f0();
            c9498tpM56662f0.m56312B(c9353pt.f54637b.longValue());
            c9498tpM56662f0.m56313C(c9353pt.f54638c.longValue());
            c9498tpM56662f0.m56314D(c9353pt.f54639d.longValue());
            if (bool2.booleanValue()) {
                c9498tpM56662f0.m56311A(c9353pt.f54641f.longValue());
            }
            if (bool.booleanValue()) {
                c9498tpM56662f0.m56315E(c9353pt.f54640e.longValue());
            }
            this.f44743d.m56244P((C9535up) c9498tpM56662f0.m48133v());
        }
    }
}
