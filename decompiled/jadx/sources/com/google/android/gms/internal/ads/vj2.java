package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class vj2 implements ef2 {

    /* JADX INFO: renamed from: a */
    public final Context f58506a;

    /* JADX INFO: renamed from: b */
    public final bz1 f58507b;

    /* JADX INFO: renamed from: c */
    public final ky1 f58508c;

    /* JADX INFO: renamed from: d */
    public final t53 f58509d;

    /* JADX INFO: renamed from: e */
    public final Executor f58510e;

    /* JADX INFO: renamed from: f */
    public final VersionInfoParcel f58511f;

    /* JADX INFO: renamed from: g */
    public final hb0 f58512g;

    /* JADX INFO: renamed from: h */
    public final boolean f58513h = ((Boolean) C19327a0.m93451c().m58502d(b40.f43395Ca)).booleanValue();

    /* JADX INFO: renamed from: i */
    public final ce2 f58514i;

    /* JADX INFO: renamed from: j */
    public final e22 f58515j;

    /* JADX INFO: renamed from: k */
    public final j22 f58516k;

    public vj2(Context context, VersionInfoParcel versionInfoParcel, t53 t53Var, Executor executor, ky1 ky1Var, bz1 bz1Var, hb0 hb0Var, ce2 ce2Var, e22 e22Var, j22 j22Var) {
        this.f58506a = context;
        this.f58509d = t53Var;
        this.f58508c = ky1Var;
        this.f58510e = executor;
        this.f58511f = versionInfoParcel;
        this.f58507b = bz1Var;
        this.f58512g = hb0Var;
        this.f58514i = ce2Var;
        this.f58515j = e22Var;
        this.f58516k = j22Var;
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46986a(final l53 l53Var, final z43 z43Var) {
        final fz1 fz1Var = new fz1();
        InterfaceFutureC16850n interfaceFutureC16850nM51318a = jf4.m51318a(null);
        pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.uj2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f57966a.m56991c(z43Var, l53Var, fz1Var, obj);
            }
        };
        Executor executor = this.f58510e;
        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(interfaceFutureC16850nM51318a, pe4Var, executor);
        interfaceFutureC16850nM51327j.mo245e(new Runnable(fz1Var) { // from class: com.google.android.gms.internal.ads.oj2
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
    public final /* synthetic */ InterfaceFutureC16850n m56991c(final z43 z43Var, l53 l53Var, fz1 fz1Var, Object obj) throws iw0 {
        s30 s30Var = b40.f43761Y2;
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f58515j.m48502f(s12.RENDERING_WEBVIEW_CREATION_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        bz1 bz1Var = this.f58507b;
        t53 t53Var = this.f58509d;
        final sv0 sv0VarM47411a = bz1Var.m47411a(t53Var.f56829f, z43Var, l53Var.f51866b.f51171b);
        sv0VarM47411a.mo54401C0(z43Var.f60737W);
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f58515j.m48502f(s12.RENDERING_WEBVIEW_CREATION_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        qq0 qq0Var = new qq0();
        ky1 ky1Var = this.f58508c;
        w91 w91Var = new w91(l53Var, z43Var, null);
        Context context = this.f58506a;
        VersionInfoParcel versionInfoParcel = this.f58511f;
        hb0 hb0Var = this.f58512g;
        boolean z10 = this.f58513h;
        ce2 ce2Var = this.f58514i;
        e22 e22Var = this.f58515j;
        final fy1 fy1VarMo49539a = ky1Var.mo49539a(w91Var, new gy1(new rj2(context, bz1Var, t53Var, versionInfoParcel, z43Var, qq0Var, sv0VarM47411a, hb0Var, z10, ce2Var, e22Var, this.f58516k), sv0VarM47411a));
        qq0Var.m54791c(fy1VarMo49539a);
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            e22Var.m48502f(s12.RENDERING_AD_COMPONENT_CREATION_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        ac0.m46162b(sv0VarM47411a, fy1VarMo49539a.mo48477k());
        fy1VarMo49539a.mo47426d().m56994E0(new lf1() { // from class: com.google.android.gms.internal.ads.sj2
            @Override // com.google.android.gms.internal.ads.lf1
            /* JADX INFO: renamed from: F */
            public final /* synthetic */ void mo46223F() {
                sv0 sv0Var = sv0VarM47411a;
                if (sv0Var.mo54418b0() != null) {
                    sv0Var.mo54418b0().mo48903N0();
                }
            }
        }, kq0.f51524h);
        fy1VarMo49539a.mo48478l().m46734i(sv0VarM47411a, true, true != z10 ? null : hb0Var, e22Var);
        e53 e53Var = z43Var.f60777s;
        String strM53171a = e53Var.f46767a;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() && fy1VarMo49539a.mo48481o().m57368a(true)) {
            strM53171a = mx0.m53171a(strM53171a, mx0.m53172b(z43Var));
        }
        fy1VarMo49539a.mo48478l();
        return jf4.m51328k(az1.m46725j(sv0VarM47411a, e53Var.f46768b, strM53171a, e22Var, ky1Var.mo48456j()), new x54(this) { // from class: com.google.android.gms.internal.ads.tj2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj2) {
                sv0 sv0Var = sv0VarM47411a;
                if (z43Var.f60727M) {
                    sv0Var.mo54446r0();
                }
                fy1 fy1Var = fy1VarMo49539a;
                sv0Var.mo54422d();
                sv0Var.onPause();
                return fy1Var.mo48474h();
            }
        }, this.f58510e);
    }
}
