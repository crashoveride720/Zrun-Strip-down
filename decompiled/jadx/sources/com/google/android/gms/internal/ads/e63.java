package com.google.android.gms.internal.ads;

import ae.C0195o;
import com.umeng.analytics.pro.C11807bt;
import java.util.Map;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class e63 {
    /* JADX INFO: renamed from: a */
    public static eb0 m48569a(final qd2 qd2Var, final nd3 nd3Var, final r41 r41Var, final gn1 gn1Var) {
        return new eb0() { // from class: com.google.android.gms.internal.ads.d63
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                sv0 sv0Var = (sv0) obj;
                db0.m48146c(map, gn1Var);
                String str = (String) map.get(C11807bt.f67030aN);
                if (str == null) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("URL missing from click GMSG.");
                } else {
                    qd2 qd2Var2 = qd2Var;
                    nd3 nd3Var2 = nd3Var;
                    jf4.m51336s(db0.m48144a(sv0Var, str), new b63(sv0Var, r41Var, nd3Var2, qd2Var2), kq0.f51517a);
                }
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static eb0 m48570b(final qd2 qd2Var, final nd3 nd3Var) {
        return new eb0() { // from class: com.google.android.gms.internal.ads.c63
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                jv0 jv0Var = (jv0) obj;
                String str = (String) map.get(C11807bt.f67030aN);
                if (str == null) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("URL missing from httpTrack GMSG.");
                    return;
                }
                z43 z43VarMo51491A = jv0Var.mo51491A();
                if (z43VarMo51491A != null && !z43VarMo51491A.f60758i0) {
                    nd3Var.m53395b(str, z43VarMo51491A.f60788x0, null, null);
                    return;
                }
                c53 c53VarMo47972f0 = ((cx0) jv0Var).mo47972f0();
                if (c53VarMo47972f0 != null) {
                    qd2Var.m54671j(new sd2(C19070s.m92449o().mo89628b(), c53VarMo47972f0.f45117b, str, 2));
                } else {
                    C19070s.m92446l().m57511l(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler");
                }
            }
        };
    }
}
