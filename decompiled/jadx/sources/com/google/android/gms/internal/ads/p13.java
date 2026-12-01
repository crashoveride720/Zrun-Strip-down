package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class p13 implements o23 {

    /* JADX INFO: renamed from: a */
    public yd1 f54169a;

    /* JADX INFO: renamed from: b */
    public final Executor f54170b = ag4.m46226a();

    @Override // com.google.android.gms.internal.ads.o23
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceFutureC16850n mo45923a(p23 p23Var, n23 n23Var, Object obj) {
        return m54078c(p23Var, n23Var, null);
    }

    /* JADX INFO: renamed from: b */
    public final yd1 m54077b() {
        return this.f54169a;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n m54078c(p23 p23Var, n23 n23Var, yd1 yd1Var) {
        xd1 xd1VarMo45892a = n23Var.mo45892a(p23Var.f54180b);
        xd1VarMo45892a.mo48004l(new s23(true));
        yd1 yd1Var2 = (yd1) xd1VarMo45892a.mo47999H0();
        this.f54169a = yd1Var2;
        final na1 na1VarMo48457k = yd1Var2.mo48457k();
        final s73 s73Var = new s73();
        ze4 ze4VarM58686C = ze4.m58686C(na1VarMo48457k.m53327b());
        pe4 pe4Var = new pe4(this) { // from class: com.google.android.gms.internal.ads.o13
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                l53 l53Var = (l53) obj;
                s73Var.f56278b = l53Var;
                Iterator it = l53Var.f51866b.f51170a.iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    Iterator it2 = ((z43) it.next()).f60741a.iterator();
                    while (it2.hasNext()) {
                        if (!((String) it2.next()).contains("FirstPartyRenderer")) {
                            return jf4.m51318a(null);
                        }
                        z10 = true;
                    }
                }
                if (z10) {
                    return na1VarMo48457k.m53328c(jf4.m51318a(l53Var));
                }
                return jf4.m51318a(null);
            }
        };
        Executor executor = this.f54170b;
        return (ze4) jf4.m51328k((ze4) jf4.m51327j(ze4VarM58686C, pe4Var, executor), new x54() { // from class: com.google.android.gms.internal.ads.n13
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                s73 s73Var2 = s73Var;
                s73Var2.f56279c = (f91) obj;
                return s73Var2;
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.o23
    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object mo45926j() {
        return this.f54169a;
    }
}
