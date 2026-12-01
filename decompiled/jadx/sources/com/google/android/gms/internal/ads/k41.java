package com.google.android.gms.internal.ads;

import ae.C0202v;
import java.util.Objects;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class k41 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ nd3 f51146a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f51147b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0202v f51148c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ r41 f51149d;

    public k41(r41 r41Var, nd3 nd3Var, String str, C0202v c0202v) {
        this.f51146a = nd3Var;
        this.f51147b = str;
        this.f51148c = c0202v;
        Objects.requireNonNull(r41Var);
        this.f51149d = r41Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(final Throwable th2) {
        final nd3 nd3Var = this.f51146a;
        final String str = this.f51147b;
        final C0202v c0202v = this.f51148c;
        this.f51149d.m54959j().submit(new Runnable() { // from class: com.google.android.gms.internal.ads.j41
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43859dc)).booleanValue();
                Throwable th3 = th2;
                k41 k41Var = this.f50618a;
                if (zBooleanValue) {
                    r41 r41Var = k41Var.f51149d;
                    cl0 cl0VarM46325e = al0.m46325e(r41Var.m54958i());
                    r41Var.f55348i = cl0VarM46325e;
                    cl0VarM46325e.mo46331b(th3, "AttributionReporting.registerSourceAndPingClickUrl");
                } else {
                    r41 r41Var2 = k41Var.f51149d;
                    cl0 cl0VarM46323c = al0.m46323c(r41Var2.m54958i());
                    r41Var2.f55347h = cl0VarM46323c;
                    cl0VarM46323c.mo46331b(th3, "AttributionReportingSampled.registerSourceAndPingClickUrl");
                }
                C0202v c0202v2 = c0202v;
                nd3Var.m53395b(str, c0202v2, null, null);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        final nd3 nd3Var = this.f51146a;
        final String str = (String) obj;
        final C0202v c0202v = this.f51148c;
        this.f51149d.m54959j().submit(new Runnable() { // from class: com.google.android.gms.internal.ads.i41
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                nd3Var.m53395b(str, c0202v, null, null);
            }
        });
    }
}
