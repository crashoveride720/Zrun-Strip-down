package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class bh2 implements ef2 {

    /* JADX INFO: renamed from: a */
    public final Context f44462a;

    /* JADX INFO: renamed from: b */
    public final bz1 f44463b;

    /* JADX INFO: renamed from: c */
    public final qp1 f44464c;

    /* JADX INFO: renamed from: d */
    public final t53 f44465d;

    /* JADX INFO: renamed from: e */
    public final Executor f44466e;

    /* JADX INFO: renamed from: f */
    public final VersionInfoParcel f44467f;

    /* JADX INFO: renamed from: g */
    public final hb0 f44468g;

    /* JADX INFO: renamed from: h */
    public final boolean f44469h = ((Boolean) C19327a0.m93451c().m58502d(b40.f43395Ca)).booleanValue();

    /* JADX INFO: renamed from: i */
    public final ce2 f44470i;

    /* JADX INFO: renamed from: j */
    public final e22 f44471j;

    /* JADX INFO: renamed from: k */
    public final j22 f44472k;

    public bh2(Context context, VersionInfoParcel versionInfoParcel, t53 t53Var, Executor executor, qp1 qp1Var, bz1 bz1Var, hb0 hb0Var, ce2 ce2Var, e22 e22Var, j22 j22Var) {
        this.f44462a = context;
        this.f44465d = t53Var;
        this.f44464c = qp1Var;
        this.f44466e = executor;
        this.f44467f = versionInfoParcel;
        this.f44463b = bz1Var;
        this.f44468g = hb0Var;
        this.f44470i = ce2Var;
        this.f44471j = e22Var;
        this.f44472k = j22Var;
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46986a(final l53 l53Var, final z43 z43Var) {
        final fz1 fz1Var = new fz1();
        InterfaceFutureC16850n interfaceFutureC16850nM51318a = jf4.m51318a(null);
        pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.yg2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f60240a.m46988c(z43Var, l53Var, fz1Var, obj);
            }
        };
        Executor executor = this.f44466e;
        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(interfaceFutureC16850nM51318a, pe4Var, executor);
        interfaceFutureC16850nM51327j.mo245e(new Runnable(fz1Var) { // from class: com.google.android.gms.internal.ads.ah2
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
    public final /* synthetic */ InterfaceFutureC16850n m46988c(final z43 z43Var, l53 l53Var, fz1 fz1Var, Object obj) throws iw0 {
        s30 s30Var = b40.f43761Y2;
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f44471j.m48502f(s12.RENDERING_WEBVIEW_CREATION_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        bz1 bz1Var = this.f44463b;
        t53 t53Var = this.f44465d;
        final sv0 sv0VarM47411a = bz1Var.m47411a(t53Var.f56829f, z43Var, l53Var.f51866b.f51171b);
        sv0VarM47411a.mo54401C0(z43Var.f60737W);
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f44471j.m48502f(s12.RENDERING_WEBVIEW_CREATION_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        qq0 qq0Var = new qq0();
        qp1 qp1Var = this.f44464c;
        w91 w91Var = new w91(l53Var, z43Var, null);
        Context context = this.f44462a;
        VersionInfoParcel versionInfoParcel = this.f44467f;
        boolean z10 = this.f44469h;
        hb0 hb0Var = this.f44468g;
        final jo1 jo1VarMo54782d = qp1Var.mo54782d(w91Var, new mo1(new zg2(context, versionInfoParcel, qq0Var, z43Var, sv0VarM47411a, t53Var, z10, hb0Var, this.f44470i, this.f44472k), sv0VarM47411a));
        qq0Var.m54791c(jo1VarMo54782d);
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f44471j.m48502f(s12.RENDERING_AD_COMPONENT_CREATION_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        jo1VarMo54782d.mo47426d().m56994E0(new lf1() { // from class: com.google.android.gms.internal.ads.wg2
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
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() && jo1VarMo54782d.mo51447l().m57368a(true)) {
            strM53171a = mx0.m53171a(strM53171a, mx0.m53172b(z43Var));
        }
        az1 az1VarMo51446k = jo1VarMo54782d.mo51446k();
        hb0 hb0Var2 = true != z10 ? null : hb0Var;
        e22 e22Var = this.f44471j;
        az1VarMo51446k.m46734i(sv0VarM47411a, true, hb0Var2, e22Var);
        jo1VarMo54782d.mo51446k();
        return jf4.m51328k(az1.m46725j(sv0VarM47411a, e53Var.f46768b, strM53171a, e22Var, qp1Var.mo54781c()), new x54(this) { // from class: com.google.android.gms.internal.ads.xg2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj2) {
                sv0 sv0Var = sv0VarM47411a;
                if (z43Var.f60727M) {
                    sv0Var.mo54446r0();
                }
                jo1 jo1Var = jo1VarMo54782d;
                sv0Var.mo54422d();
                sv0Var.onPause();
                return jo1Var.mo51443h();
            }
        }, this.f44466e);
    }
}
