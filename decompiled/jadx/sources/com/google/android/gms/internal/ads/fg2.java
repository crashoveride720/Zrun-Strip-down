package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19475y2;
import p781zd.C21206u;

/* JADX INFO: loaded from: classes4.dex */
public final class fg2 implements ef2 {

    /* JADX INFO: renamed from: a */
    public final b81 f47557a;

    /* JADX INFO: renamed from: b */
    public final Context f47558b;

    /* JADX INFO: renamed from: c */
    public final bz1 f47559c;

    /* JADX INFO: renamed from: d */
    public final t53 f47560d;

    /* JADX INFO: renamed from: e */
    public final Executor f47561e;

    /* JADX INFO: renamed from: f */
    public final x54 f47562f;

    /* JADX INFO: renamed from: g */
    public final e22 f47563g;

    public fg2(b81 b81Var, Context context, Executor executor, bz1 bz1Var, t53 t53Var, x54 x54Var, e22 e22Var) {
        this.f47558b = context;
        this.f47557a = b81Var;
        this.f47561e = executor;
        this.f47559c = bz1Var;
        this.f47560d = t53Var;
        this.f47562f = x54Var;
        this.f47563g = e22Var;
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46986a(final l53 l53Var, final z43 z43Var) {
        return jf4.m51327j(jf4.m51318a(null), new pe4() { // from class: com.google.android.gms.internal.ads.eg2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f46939a.m49254c(l53Var, z43Var, obj);
            }
        }, this.f47561e);
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: b */
    public final boolean mo46987b(l53 l53Var, z43 z43Var) {
        e53 e53Var = z43Var.f60777s;
        return (e53Var == null || e53Var.f46767a == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m49254c(l53 l53Var, z43 z43Var, Object obj) throws iw0 {
        s30 s30Var = b40.f43761Y2;
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f47563g.m48502f(s12.RENDERING_WEBVIEW_CREATION_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        Context context = this.f47558b;
        zzr zzrVarM58525a = z53.m58525a(context, z43Var.f60781u);
        final sv0 sv0VarM47411a = this.f47559c.m47411a(zzrVarM58525a, z43Var, l53Var.f51866b.f51171b);
        sv0VarM47411a.mo54401C0(z43Var.f60737W);
        View viewM55002a = (((Boolean) C19327a0.m93451c().m58502d(b40.f44017m9)).booleanValue() && z43Var.f60754g0) ? r81.m55002a(context, sv0VarM47411a.mo54455y(), z43Var) : new ez1(context, sv0VarM47411a.mo54455y(), (C21206u) this.f47562f.apply(z43Var));
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f47563g.m48502f(s12.RENDERING_WEBVIEW_CREATION_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        b81 b81Var = this.f47557a;
        final w61 w61VarMo46870e = b81Var.mo46870e(new w91(l53Var, z43Var, null), new c71(viewM55002a, sv0VarM47411a, new d91() { // from class: com.google.android.gms.internal.ads.zf2
            @Override // com.google.android.gms.internal.ads.d91
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC19475y2 mo48119k() {
                return sv0VarM47411a.mo50849H0();
            }
        }, z53.m58526b(zzrVarM58525a)));
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f47563g.m48502f(s12.RENDERING_AD_COMPONENT_CREATION_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        az1 az1VarMo50131i = w61VarMo46870e.mo50131i();
        e22 e22Var = this.f47563g;
        az1VarMo50131i.m46734i(sv0VarM47411a, false, null, e22Var);
        jf1 jf1VarMo47426d = w61VarMo46870e.mo47426d();
        lf1 lf1Var = new lf1() { // from class: com.google.android.gms.internal.ads.ag2
            @Override // com.google.android.gms.internal.ads.lf1
            /* JADX INFO: renamed from: F */
            public final /* synthetic */ void mo46223F() {
                sv0 sv0Var = sv0VarM47411a;
                if (sv0Var.mo54418b0() != null) {
                    sv0Var.mo54418b0().mo48903N0();
                }
            }
        };
        tf4 tf4Var = kq0.f51524h;
        jf1VarMo47426d.m56994E0(lf1Var, tf4Var);
        e53 e53Var = z43Var.f60777s;
        String strM53171a = e53Var.f46767a;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() && w61VarMo46870e.mo50134l().m57368a(true)) {
            strM53171a = mx0.m53171a(strM53171a, mx0.m53172b(z43Var));
        }
        w61VarMo46870e.mo50131i();
        InterfaceFutureC16850n interfaceFutureC16850nM46725j = az1.m46725j(sv0VarM47411a, e53Var.f46768b, strM53171a, e22Var, b81Var.mo46869d());
        if (z43Var.f60727M) {
            interfaceFutureC16850nM46725j.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.yf2
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    sv0VarM47411a.mo54446r0();
                }
            }, this.f47561e);
        }
        interfaceFutureC16850nM46725j.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.cg2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f45304a.m49255d(sv0VarM47411a);
            }
        }, this.f47561e);
        return jf4.m51328k(interfaceFutureC16850nM46725j, new x54() { // from class: com.google.android.gms.internal.ads.dg2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj2) {
                return w61VarMo46870e.mo50130h();
            }
        }, tf4Var);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m49255d(sv0 sv0Var) {
        sv0Var.mo54422d();
        t53 t53Var = this.f47560d;
        bx0 bx0VarMo50849H0 = sv0Var.mo50849H0();
        zzfw zzfwVar = t53Var.f56824a;
        if (zzfwVar != null && bx0VarMo50849H0 != null) {
            bx0VarMo50849H0.m47377b6(zzfwVar);
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43831c2)).booleanValue() || sv0Var.isAttachedToWindow()) {
            return;
        }
        sv0Var.onPause();
        sv0Var.mo54399A0(true);
    }
}
