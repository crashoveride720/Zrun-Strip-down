package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class a23 implements o23 {

    /* JADX INFO: renamed from: a */
    public final j73 f42496a;

    /* JADX INFO: renamed from: b */
    public final Executor f42497b;

    /* JADX INFO: renamed from: c */
    public final ff4 f42498c = new x13(this);

    public a23(j73 j73Var, Executor executor) {
        this.f42496a = j73Var;
        this.f42497b = executor;
    }

    @Override // com.google.android.gms.internal.ads.o23
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceFutureC16850n mo45923a(p23 p23Var, n23 n23Var, Object obj) {
        return m45924b(p23Var, n23Var, null);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m45924b(p23 p23Var, n23 n23Var, final yd1 yd1Var) {
        j73 j73Var = this.f42496a;
        Executor executor = this.f42497b;
        return (ze4) jf4.m51324g((ze4) jf4.m51327j(ze4.m58686C(new k23(j73Var, yd1Var, executor).m51591a()), new pe4() { // from class: com.google.android.gms.internal.ads.y13
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f60032a.m45925c(yd1Var, (i23) obj);
            }
        }, executor), Exception.class, new w13(this), executor);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m45925c(yd1 yd1Var, i23 i23Var) {
        j73 j73Var = this.f42496a;
        t73 t73Var = i23Var.f49728b;
        zzcch zzcchVar = i23Var.f49727a;
        s73 s73VarMo51123d = j73Var.mo51123d(t73Var);
        if (s73VarMo51123d != null && zzcchVar != null) {
            jf4.m51336s(yd1Var.mo48457k().m53331f(zzcchVar), this.f42498c, this.f42497b);
        }
        return jf4.m51318a(new z13(t73Var, zzcchVar, s73VarMo51123d));
    }

    @Override // com.google.android.gms.internal.ads.o23
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ Object mo45926j() {
        return null;
    }
}
