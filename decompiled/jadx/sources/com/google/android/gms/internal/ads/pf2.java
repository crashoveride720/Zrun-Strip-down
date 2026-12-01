package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class pf2 implements ef2 {

    /* JADX INFO: renamed from: a */
    public final j61 f54450a;

    /* JADX INFO: renamed from: b */
    public final bz1 f54451b;

    /* JADX INFO: renamed from: c */
    public final t53 f54452c;

    /* JADX INFO: renamed from: d */
    public final Executor f54453d;

    /* JADX INFO: renamed from: e */
    public final VersionInfoParcel f54454e;

    /* JADX INFO: renamed from: f */
    public final hb0 f54455f;

    /* JADX INFO: renamed from: g */
    public final boolean f54456g = ((Boolean) C19327a0.m93451c().m58502d(b40.f43395Ca)).booleanValue();

    /* JADX INFO: renamed from: h */
    public final ce2 f54457h;

    /* JADX INFO: renamed from: i */
    public final e22 f54458i;

    /* JADX INFO: renamed from: j */
    public final j22 f54459j;

    public pf2(j61 j61Var, Context context, Executor executor, bz1 bz1Var, t53 t53Var, VersionInfoParcel versionInfoParcel, hb0 hb0Var, ce2 ce2Var, e22 e22Var, j22 j22Var) {
        this.f54450a = j61Var;
        this.f54453d = executor;
        this.f54451b = bz1Var;
        this.f54452c = t53Var;
        this.f54454e = versionInfoParcel;
        this.f54455f = hb0Var;
        this.f54457h = ce2Var;
        this.f54458i = e22Var;
        this.f54459j = j22Var;
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46986a(final l53 l53Var, final z43 z43Var) {
        final fz1 fz1Var = new fz1();
        InterfaceFutureC16850n interfaceFutureC16850nM51318a = jf4.m51318a(null);
        pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.nf2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f53314a.m54250c(z43Var, l53Var, fz1Var, obj);
            }
        };
        Executor executor = this.f54453d;
        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(interfaceFutureC16850nM51318a, pe4Var, executor);
        interfaceFutureC16850nM51327j.mo245e(new Runnable(fz1Var) { // from class: com.google.android.gms.internal.ads.of2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
            }
        }, executor);
        return interfaceFutureC16850nM51327j;
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: b */
    public final boolean mo46987b(l53 l53Var, z43 z43Var) {
        e53 e53Var = z43Var.f60777s;
        return (e53Var == null || e53Var.f46767a == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m54250c(final z43 z43Var, l53 l53Var, fz1 fz1Var, Object obj) throws iw0 {
        s30 s30Var = b40.f43761Y2;
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f54458i.m48502f(s12.RENDERING_WEBVIEW_CREATION_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        bz1 bz1Var = this.f54451b;
        t53 t53Var = this.f54452c;
        final sv0 sv0VarM47411a = bz1Var.m47411a(t53Var.f56829f, z43Var, l53Var.f51866b.f51171b);
        sv0VarM47411a.mo54401C0(z43Var.f60737W);
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f54458i.m48502f(s12.RENDERING_WEBVIEW_CREATION_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        qq0 qq0Var = new qq0();
        j61 j61Var = this.f54450a;
        w91 w91Var = new w91(l53Var, z43Var, null);
        VersionInfoParcel versionInfoParcel = this.f54454e;
        boolean z10 = this.f54456g;
        hb0 hb0Var = this.f54455f;
        final g61 g61VarMo48453a = j61Var.mo48453a(w91Var, new mo1(new rf2(versionInfoParcel, qq0Var, z43Var, sv0VarM47411a, t53Var, z10, hb0Var, this.f54457h, this.f54459j), sv0VarM47411a), new h61(z43Var.f60742a0));
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f54458i.m48502f(s12.RENDERING_AD_COMPONENT_CREATION_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        az1 az1VarMo47430i = g61VarMo48453a.mo47430i();
        hb0 hb0Var2 = true == z10 ? hb0Var : null;
        e22 e22Var = this.f54458i;
        az1VarMo47430i.m46734i(sv0VarM47411a, false, hb0Var2, e22Var);
        qq0Var.m54791c(g61VarMo48453a);
        g61VarMo48453a.mo47426d().m56994E0(new lf1() { // from class: com.google.android.gms.internal.ads.lf2
            @Override // com.google.android.gms.internal.ads.lf1
            /* JADX INFO: renamed from: F */
            public final /* synthetic */ void mo46223F() {
                sv0 sv0Var = sv0VarM47411a;
                if (sv0Var.mo54418b0() != null) {
                    sv0Var.mo54418b0().mo48903N0();
                }
            }
        }, kq0.f51524h);
        e53 e53Var = z43Var.f60777s;
        String strM53171a = e53Var.f46767a;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() && g61VarMo48453a.mo47432k().m57368a(true)) {
            strM53171a = mx0.m53171a(strM53171a, mx0.m53172b(z43Var));
        }
        g61VarMo48453a.mo47430i();
        return jf4.m51328k(az1.m46725j(sv0VarM47411a, e53Var.f46768b, strM53171a, e22Var, j61Var.mo48456j()), new x54(this) { // from class: com.google.android.gms.internal.ads.mf2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj2) {
                sv0 sv0Var = sv0VarM47411a;
                if (z43Var.f60727M) {
                    sv0Var.mo54446r0();
                }
                g61 g61Var = g61VarMo48453a;
                sv0Var.mo54422d();
                sv0Var.onPause();
                return g61Var.mo47429h();
            }
        }, this.f54453d);
    }
}
