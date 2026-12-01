package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class a33 implements mn2 {

    /* JADX INFO: renamed from: a */
    public final Context f42553a;

    /* JADX INFO: renamed from: b */
    public final Executor f42554b;

    /* JADX INFO: renamed from: c */
    public final ly0 f42555c;

    /* JADX INFO: renamed from: d */
    public final vm2 f42556d;

    /* JADX INFO: renamed from: e */
    public final c43 f42557e;

    /* JADX INFO: renamed from: f */
    public x40 f42558f;

    /* JADX INFO: renamed from: g */
    public final kb3 f42559g;

    /* JADX INFO: renamed from: h */
    public final s53 f42560h;

    /* JADX INFO: renamed from: i */
    public InterfaceFutureC16850n f42561i;

    public a33(Context context, Executor executor, ly0 ly0Var, vm2 vm2Var, c43 c43Var, s53 s53Var) {
        this.f42553a = context;
        this.f42554b = executor;
        this.f42555c = ly0Var;
        this.f42556d = vm2Var;
        this.f42560h = s53Var;
        this.f42557e = c43Var;
        this.f42559g = ly0Var.mo46761G();
    }

    @Override // com.google.android.gms.internal.ads.mn2
    /* JADX INFO: renamed from: a */
    public final boolean mo45996a(zzm zzmVar, String str, kn2 kn2Var, ln2 ln2Var) {
        qp1 qp1VarMo54351k;
        hb3 hb3VarMo54781c;
        if (str == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Ad unit ID should not be null for interstitial ad.");
            this.f42554b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.z23
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f60670a.m45998c();
                }
            });
            return false;
        }
        if (mo46004p()) {
            return false;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44083q3)).booleanValue()) {
            C19466x.m93624c();
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue() && zzmVar.zzf) {
            this.f42555c.mo46760F().m55993d(true);
        }
        zzr zzrVar = ((t23) kn2Var).f56763a;
        Bundle bundleM56400a = u12.m56400a(new Pair(s12.PUBLIC_API_CALL.m55406a(), Long.valueOf(zzmVar.zzz)), new Pair(s12.DYNAMITE_ENTER.m55406a(), Long.valueOf(C19070s.m92449o().mo89628b())));
        s53 s53Var = this.f42560h;
        s53Var.m55459J(str);
        s53Var.m55455F(zzrVar);
        s53Var.m55450A(zzmVar);
        s53Var.m55474Y(bundleM56400a);
        Context context = this.f42553a;
        t53 t53VarM55478b = s53Var.m55478b();
        xa3 xa3VarM57781d = xa3.m57781d(context, gb3.m49678g(t53VarM55478b), 4, zzmVar);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43530K9)).booleanValue()) {
            pp1 pp1VarMo46782u = this.f42555c.mo46782u();
            zd1 zd1Var = new zd1();
            zd1Var.m58620a(context);
            zd1Var.m58621b(t53VarM55478b);
            pp1VarMo46782u.mo54350j(zd1Var.m58624e());
            wk1 wk1Var = new wk1();
            vm2 vm2Var = this.f42556d;
            Executor executor = this.f42554b;
            wk1Var.m57463p(vm2Var, executor);
            wk1Var.m57455h(vm2Var, executor);
            pp1VarMo46782u.mo54348c(wk1Var.m57464q());
            pp1VarMo46782u.mo54349i(new zk2(this.f42558f));
            qp1VarMo54351k = pp1VarMo46782u.mo54351k();
        } else {
            wk1 wk1Var2 = new wk1();
            c43 c43Var = this.f42557e;
            if (c43Var != null) {
                Executor executor2 = this.f42554b;
                wk1Var2.m57451d(c43Var, executor2);
                wk1Var2.m57452e(c43Var, executor2);
                wk1Var2.m57453f(c43Var, executor2);
            }
            pp1 pp1VarMo46782u2 = this.f42555c.mo46782u();
            zd1 zd1Var2 = new zd1();
            zd1Var2.m58620a(context);
            zd1Var2.m58621b(t53VarM55478b);
            pp1VarMo46782u2.mo54350j(zd1Var2.m58624e());
            vm2 vm2Var2 = this.f42556d;
            Executor executor3 = this.f42554b;
            wk1Var2.m57463p(vm2Var2, executor3);
            wk1Var2.m57451d(vm2Var2, executor3);
            wk1Var2.m57452e(vm2Var2, executor3);
            wk1Var2.m57453f(vm2Var2, executor3);
            wk1Var2.m57456i(vm2Var2, executor3);
            wk1Var2.m57457j(vm2Var2, executor3);
            wk1Var2.m57455h(vm2Var2, executor3);
            wk1Var2.m57461n(vm2Var2, executor3);
            wk1Var2.m57454g(vm2Var2, executor3);
            pp1VarMo46782u2.mo54348c(wk1Var2.m57464q());
            pp1VarMo46782u2.mo54349i(new zk2(this.f42558f));
            qp1VarMo54351k = pp1VarMo46782u2.mo54351k();
        }
        qp1 qp1Var = qp1VarMo54351k;
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            hb3VarMo54781c = qp1Var.mo54781c();
            hb3VarMo54781c.m50297i(4);
            hb3VarMo54781c.m50291c(zzmVar.zzp);
            hb3VarMo54781c.m50292d(zzmVar.zzm);
        } else {
            hb3VarMo54781c = null;
        }
        hb3 hb3Var = hb3VarMo54781c;
        na1 na1VarMo54780b = qp1Var.mo54780b();
        InterfaceFutureC16850n interfaceFutureC16850nM53328c = na1VarMo54780b.m53328c(na1VarMo54780b.m53327b());
        this.f42561i = interfaceFutureC16850nM53328c;
        jf4.m51336s(interfaceFutureC16850nM53328c, new y23(this, ln2Var, hb3Var, xa3VarM57781d, qp1Var), this.f42554b);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m45997b(x40 x40Var) {
        this.f42558f = x40Var;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m45998c() {
        this.f42556d.mo47630q(w63.m57261d(6, null, null));
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Executor m45999d() {
        return this.f42554b;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ vm2 m46000e() {
        return this.f42556d;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ c43 m46001f() {
        return this.f42557e;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ kb3 m46002g() {
        return this.f42559g;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m46003h(InterfaceFutureC16850n interfaceFutureC16850n) {
        this.f42561i = null;
    }

    @Override // com.google.android.gms.internal.ads.mn2
    /* JADX INFO: renamed from: p */
    public final boolean mo46004p() {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f42561i;
        return (interfaceFutureC16850n == null || interfaceFutureC16850n.isDone()) ? false : true;
    }
}
