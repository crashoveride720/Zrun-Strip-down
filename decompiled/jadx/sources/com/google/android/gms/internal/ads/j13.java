package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p680vd.InterfaceC19353e0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class j13 implements mn2 {

    /* JADX INFO: renamed from: a */
    public final Context f50575a;

    /* JADX INFO: renamed from: b */
    public final Executor f50576b;

    /* JADX INFO: renamed from: c */
    public final ly0 f50577c;

    /* JADX INFO: renamed from: d */
    public final vm2 f50578d;

    /* JADX INFO: renamed from: e */
    public final zm2 f50579e;

    /* JADX INFO: renamed from: f */
    public final ViewGroup f50580f;

    /* JADX INFO: renamed from: g */
    public x40 f50581g;

    /* JADX INFO: renamed from: h */
    public final vh1 f50582h;

    /* JADX INFO: renamed from: i */
    public final kb3 f50583i;

    /* JADX INFO: renamed from: j */
    public final ck1 f50584j;

    /* JADX INFO: renamed from: k */
    public final s53 f50585k;

    /* JADX INFO: renamed from: l */
    public InterfaceFutureC16850n f50586l;

    /* JADX INFO: renamed from: m */
    public boolean f50587m;

    /* JADX INFO: renamed from: n */
    public zze f50588n;

    /* JADX INFO: renamed from: o */
    public ln2 f50589o;

    public j13(Context context, Executor executor, zzr zzrVar, ly0 ly0Var, vm2 vm2Var, zm2 zm2Var, s53 s53Var, ck1 ck1Var) {
        this.f50575a = context;
        this.f50576b = executor;
        this.f50577c = ly0Var;
        this.f50578d = vm2Var;
        this.f50579e = zm2Var;
        this.f50585k = s53Var;
        this.f50582h = ly0Var.mo46773l();
        this.f50583i = ly0Var.mo46761G();
        this.f50580f = new FrameLayout(context);
        this.f50584j = ck1Var;
        s53Var.m55455F(zzrVar);
        this.f50587m = true;
        this.f50588n = null;
        this.f50589o = null;
    }

    @Override // com.google.android.gms.internal.ads.mn2
    /* JADX INFO: renamed from: a */
    public final boolean mo45996a(zzm zzmVar, String str, kn2 kn2Var, ln2 ln2Var) throws RemoteException {
        b81 b81VarMo46069k;
        if (str == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Ad unit ID should not be null for banner ad.");
            this.f50576b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.h13
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f49062a.m51071k();
                }
            });
            return false;
        }
        if (!mo46004p()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44083q3)).booleanValue()) {
                C19466x.m93624c();
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue() && zzmVar.zzf) {
                this.f50577c.mo46760F().m55993d(true);
            }
            Bundle bundleM56400a = u12.m56400a(new Pair(s12.PUBLIC_API_CALL.m55406a(), Long.valueOf(zzmVar.zzz)), new Pair(s12.DYNAMITE_ENTER.m55406a(), Long.valueOf(C19070s.m92449o().mo89628b())));
            s53 s53Var = this.f50585k;
            s53Var.m55459J(str);
            s53Var.m55450A(zzmVar);
            s53Var.m55474Y(bundleM56400a);
            Context context = this.f50575a;
            t53 t53VarM55478b = s53Var.m55478b();
            xa3 xa3VarM57781d = xa3.m57781d(context, gb3.m49678g(t53VarM55478b), 3, zzmVar);
            hb3 hb3VarMo46869d = null;
            if (!((Boolean) k60.f51184f.m53280e()).booleanValue() || !s53Var.m55458I().zzk) {
                boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43496I9)).booleanValue();
                ly0 ly0Var = this.f50577c;
                if (zBooleanValue) {
                    a81 a81VarMo46778q = ly0Var.mo46778q();
                    zd1 zd1Var = new zd1();
                    zd1Var.m58620a(context);
                    zd1Var.m58621b(t53VarM55478b);
                    a81VarMo46778q.mo46074r(zd1Var.m58624e());
                    wk1 wk1Var = new wk1();
                    vm2 vm2Var = this.f50578d;
                    Executor executor = this.f50576b;
                    wk1Var.m57463p(vm2Var, executor);
                    wk1Var.m57455h(vm2Var, executor);
                    a81VarMo46778q.mo46071o(wk1Var.m57464q());
                    a81VarMo46778q.mo46073q(new zk2(this.f50581g));
                    a81VarMo46778q.mo46072p(new iq1(qs1.f55137h, null));
                    a81VarMo46778q.mo46068g(new x81(this.f50582h, this.f50584j));
                    a81VarMo46778q.mo46067e(new s61(this.f50580f));
                    b81VarMo46069k = a81VarMo46778q.mo47999H0();
                } else {
                    a81 a81VarMo46778q2 = ly0Var.mo46778q();
                    zd1 zd1Var2 = new zd1();
                    zd1Var2.m58620a(context);
                    zd1Var2.m58621b(t53VarM55478b);
                    a81VarMo46778q2.mo46074r(zd1Var2.m58624e());
                    wk1 wk1Var2 = new wk1();
                    vm2 vm2Var2 = this.f50578d;
                    Executor executor2 = this.f50576b;
                    wk1Var2.m57463p(vm2Var2, executor2);
                    wk1Var2.m57456i(vm2Var2, executor2);
                    wk1Var2.m57456i(this.f50579e, executor2);
                    wk1Var2.m57457j(vm2Var2, executor2);
                    wk1Var2.m57458k(vm2Var2, executor2);
                    wk1Var2.m57451d(vm2Var2, executor2);
                    wk1Var2.m57452e(vm2Var2, executor2);
                    wk1Var2.m57453f(vm2Var2, executor2);
                    wk1Var2.m57455h(vm2Var2, executor2);
                    wk1Var2.m57461n(vm2Var2, executor2);
                    a81VarMo46778q2.mo46071o(wk1Var2.m57464q());
                    a81VarMo46778q2.mo46073q(new zk2(this.f50581g));
                    a81VarMo46778q2.mo46072p(new iq1(qs1.f55137h, null));
                    a81VarMo46778q2.mo46068g(new x81(this.f50582h, this.f50584j));
                    a81VarMo46778q2.mo46067e(new s61(this.f50580f));
                    b81VarMo46069k = a81VarMo46778q2.mo47999H0();
                }
                if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
                    hb3VarMo46869d = b81VarMo46069k.mo46869d();
                    hb3VarMo46869d.m50297i(3);
                    hb3VarMo46869d.m50291c(zzmVar.zzp);
                    hb3VarMo46869d.m50292d(zzmVar.zzm);
                }
                this.f50589o = ln2Var;
                na1 na1VarMo46867b = b81VarMo46069k.mo46867b();
                InterfaceFutureC16850n interfaceFutureC16850nM53328c = na1VarMo46867b.m53328c(na1VarMo46867b.m53327b());
                this.f50586l = interfaceFutureC16850nM53328c;
                jf4.m51336s(interfaceFutureC16850nM53328c, new e13(this, hb3VarMo46869d, xa3VarM57781d, b81VarMo46069k), this.f50576b);
                return true;
            }
            vm2 vm2Var3 = this.f50578d;
            if (vm2Var3 != null) {
                vm2Var3.mo47630q(w63.m57261d(7, null, null));
            }
        } else if (!this.f50585k.m55480c()) {
            this.f50587m = true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m51062b() {
        synchronized (this) {
            try {
                InterfaceFutureC16850n interfaceFutureC16850n = this.f50586l;
                if (interfaceFutureC16850n != null && interfaceFutureC16850n.isDone()) {
                    try {
                        v61 v61Var = (v61) this.f50586l.get();
                        this.f50586l = null;
                        ViewGroup viewGroup = this.f50580f;
                        viewGroup.removeAllViews();
                        v61Var.mo56849k();
                        ViewParent parent = v61Var.mo56849k().getParent();
                        if (parent instanceof ViewGroup) {
                            String strMo51281i = v61Var.m49146d() != null ? v61Var.m49146d().mo51281i() : "";
                            StringBuilder sb2 = new StringBuilder(String.valueOf(strMo51281i).length() + 78);
                            sb2.append("Banner view provided from ");
                            sb2.append(strMo51281i);
                            sb2.append(" already has a parent view. Removing its old parent.");
                            String string = sb2.toString();
                            int i10 = C21183m1.f102850b;
                            C0195o.m907f(string);
                            ((ViewGroup) parent).removeView(v61Var.mo56849k());
                        }
                        s30 s30Var = b40.f43496I9;
                        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                            ki1 ki1VarM49149g = v61Var.m49149g();
                            ki1VarM49149g.m51818a(this.f50578d);
                            ki1VarM49149g.m51819b(this.f50579e);
                        }
                        viewGroup.addView(v61Var.mo56849k());
                        ln2 ln2Var = this.f50589o;
                        if (ln2Var != null) {
                            ln2Var.mo47867b(v61Var);
                        }
                        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                            Executor executor = this.f50576b;
                            final vm2 vm2Var = this.f50578d;
                            Objects.requireNonNull(vm2Var);
                            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.i13
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    vm2Var.mo46416e();
                                }
                            });
                        }
                        if (v61Var.mo56855q() >= 0) {
                            this.f50587m = false;
                            vh1 vh1Var = this.f50582h;
                            vh1Var.m56973t1(v61Var.mo56855q());
                            vh1Var.m56974u1(v61Var.mo56854p());
                        } else {
                            this.f50587m = true;
                            this.f50582h.m56973t1(v61Var.mo56854p());
                        }
                    } catch (InterruptedException e10) {
                        e = e10;
                        m51073m();
                        C21183m1.m98903l("Error occurred while refreshing the ad. Making a new ad request.", e);
                        this.f50587m = true;
                        this.f50582h.zzc();
                    } catch (ExecutionException e11) {
                        e = e11;
                        m51073m();
                        C21183m1.m98903l("Error occurred while refreshing the ad. Making a new ad request.", e);
                        this.f50587m = true;
                        this.f50582h.zzc();
                    }
                } else if (this.f50586l != null) {
                    C21183m1.m98902k("Show timer went off but there is an ongoing ad request.");
                    this.f50587m = true;
                } else {
                    C21183m1.m98902k("No ad request was in progress or an ad was cached when show timer went off. Hence requesting a new ad.");
                    this.f50587m = true;
                    this.f50582h.zzc();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final ViewGroup m51063c() {
        return this.f50580f;
    }

    /* JADX INFO: renamed from: d */
    public final void m51064d(x40 x40Var) {
        this.f50581g = x40Var;
    }

    /* JADX INFO: renamed from: e */
    public final void m51065e(InterfaceC19353e0 interfaceC19353e0) {
        this.f50579e.m58732a(interfaceC19353e0);
    }

    /* JADX INFO: renamed from: f */
    public final s53 m51066f() {
        return this.f50585k;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m51067g() {
        Object parent = this.f50580f.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        C19070s.m92441g();
        return C21148d2.m98799C(view, view.getContext());
    }

    /* JADX INFO: renamed from: h */
    public final void m51068h(ph1 ph1Var) {
        this.f50582h.m56994E0(ph1Var, this.f50576b);
    }

    /* JADX INFO: renamed from: i */
    public final void m51069i() {
        this.f50582h.m56973t1(this.f50584j.m47816a());
    }

    /* JADX INFO: renamed from: j */
    public final void m51070j() {
        this.f50582h.m56974u1(this.f50584j.m47817b());
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m51071k() {
        this.f50578d.mo47630q(w63.m57261d(6, null, null));
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m51072l(zze zzeVar) {
        this.f50578d.mo47630q(zzeVar);
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ vh1 m51074n() {
        return this.f50582h;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ kb3 m51075o() {
        return this.f50583i;
    }

    @Override // com.google.android.gms.internal.ads.mn2
    /* JADX INFO: renamed from: p */
    public final boolean mo46004p() {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f50586l;
        return (interfaceFutureC16850n == null || interfaceFutureC16850n.isDone()) ? false : true;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ck1 m51076q() {
        return this.f50584j;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ boolean m51077r() {
        return this.f50587m;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m51078s(zze zzeVar) {
        this.f50588n = zzeVar;
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void m51073m() {
        this.f50586l = null;
        final zze zzeVar = this.f50588n;
        this.f50588n = null;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43496I9)).booleanValue() && zzeVar != null) {
            this.f50576b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.g13
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f48068a.m51072l(zzeVar);
                }
            });
        }
        ln2 ln2Var = this.f50589o;
        if (ln2Var != null) {
            ln2Var.mo47868k();
        }
    }
}
