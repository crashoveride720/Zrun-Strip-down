package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.C8690k;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c03 implements mn2 {

    /* JADX INFO: renamed from: a */
    public final Context f44977a;

    /* JADX INFO: renamed from: b */
    public final Executor f44978b;

    /* JADX INFO: renamed from: c */
    public final ly0 f44979c;

    /* JADX INFO: renamed from: d */
    public final u03 f44980d;

    /* JADX INFO: renamed from: e */
    public final o23 f44981e;

    /* JADX INFO: renamed from: f */
    public final VersionInfoParcel f44982f;

    /* JADX INFO: renamed from: g */
    public final ViewGroup f44983g;

    /* JADX INFO: renamed from: h */
    public final kb3 f44984h;

    /* JADX INFO: renamed from: i */
    public final s53 f44985i;

    /* JADX INFO: renamed from: j */
    public InterfaceFutureC16850n f44986j;

    public c03(Context context, Executor executor, ly0 ly0Var, o23 o23Var, u03 u03Var, s53 s53Var, VersionInfoParcel versionInfoParcel) {
        this.f44977a = context;
        this.f44978b = executor;
        this.f44979c = ly0Var;
        this.f44981e = o23Var;
        this.f44980d = u03Var;
        this.f44985i = s53Var;
        this.f44982f = versionInfoParcel;
        this.f44983g = new FrameLayout(context);
        this.f44984h = ly0Var.mo46761G();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    @Override // com.google.android.gms.internal.ads.mn2
    /* JADX INFO: renamed from: a */
    public final synchronized boolean mo45996a(zzm zzmVar, String str, kn2 kn2Var, ln2 ln2Var) throws Throwable {
        Throwable th2;
        boolean z10;
        hb3 hb3Var;
        f61 f61Var;
        try {
            try {
                if (!zzmVar.zzb()) {
                    if (((Boolean) c60.f45145d.m53280e()).booleanValue()) {
                        try {
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    } else {
                        z10 = false;
                    }
                    if (this.f44982f.clientJarVersion < ((Integer) C19327a0.m93451c().m58502d(b40.f43806ad)).intValue() || !z10) {
                        C8690k.m45793e("loadAd must be called on the main UI thread.");
                    }
                }
                if (str == null) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m904c("Ad unit ID should not be null for app open ad.");
                    this.f44978b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.b03
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f43299a.m47443d();
                        }
                    });
                    return false;
                }
                if (this.f44986j != null) {
                    return false;
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44083q3)).booleanValue()) {
                    C19466x.m93624c();
                }
                if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (f61Var = (f61) this.f44981e.mo45926j()) == null) {
                    hb3Var = null;
                } else {
                    hb3 hb3VarMo48456j = f61Var.mo48456j();
                    hb3VarMo48456j.m50297i(7);
                    hb3VarMo48456j.m50291c(zzmVar.zzp);
                    hb3VarMo48456j.m50292d(zzmVar.zzm);
                    hb3Var = hb3VarMo48456j;
                }
                Context context = this.f44977a;
                boolean z11 = zzmVar.zzf;
                r63.m54973b(context, z11);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue() && z11) {
                    this.f44979c.mo46760F().m55993d(true);
                }
                Bundle bundleM56400a = u12.m56400a(new Pair(s12.PUBLIC_API_CALL.m55406a(), Long.valueOf(zzmVar.zzz)), new Pair(s12.DYNAMITE_ENTER.m55406a(), Long.valueOf(C19070s.m92449o().mo89628b())));
                s53 s53Var = this.f44985i;
                s53Var.m55459J(str);
                s53Var.m55455F(zzr.zzd());
                s53Var.m55450A(zzmVar);
                s53Var.m55474Y(bundleM56400a);
                t53 t53VarM55478b = s53Var.m55478b();
                xa3 xa3VarM57781d = xa3.m57781d(context, gb3.m49678g(t53VarM55478b), 7, zzmVar);
                zz2 zz2Var = new zz2(null);
                zz2Var.f61624a = t53VarM55478b;
                InterfaceFutureC16850n interfaceFutureC16850nMo45923a = this.f44981e.mo45923a(new p23(zz2Var, null), new n23() { // from class: com.google.android.gms.internal.ads.a03
                    @Override // com.google.android.gms.internal.ads.n23
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ xd1 mo45892a(m23 m23Var) {
                        return this.f42475a.m47444e(m23Var);
                    }
                }, null);
                this.f44986j = interfaceFutureC16850nMo45923a;
                jf4.m51336s(interfaceFutureC16850nMo45923a, new yz2(this, ln2Var, hb3Var, xa3VarM57781d, zz2Var), this.f44978b);
                return true;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
        }
        throw th2;
    }

    /* JADX INFO: renamed from: b */
    public abstract xd1 mo47441b(s61 s61Var, ae1 ae1Var, xk1 xk1Var);

    /* JADX INFO: renamed from: c */
    public final void m47442c(zzx zzxVar) {
        this.f44985i.m55468S(zzxVar);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m47443d() {
        this.f44980d.mo47630q(w63.m57261d(6, null, null));
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Executor m47446g() {
        return this.f44978b;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ u03 m47447h() {
        return this.f44980d;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ o23 m47448i() {
        return this.f44981e;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ kb3 m47449j() {
        return this.f44984h;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m47450k(InterfaceFutureC16850n interfaceFutureC16850n) {
        this.f44986j = null;
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final synchronized xd1 m47445f(m23 m23Var) {
        zz2 zz2Var = (zz2) m23Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43513J9)).booleanValue()) {
            s61 s61Var = new s61(this.f44983g);
            zd1 zd1Var = new zd1();
            zd1Var.m58620a(this.f44977a);
            zd1Var.m58621b(zz2Var.f61624a);
            ae1 ae1VarM58624e = zd1Var.m58624e();
            wk1 wk1Var = new wk1();
            u03 u03Var = this.f44980d;
            Executor executor = this.f44978b;
            wk1Var.m57454g(u03Var, executor);
            wk1Var.m57457j(u03Var, executor);
            return mo47441b(s61Var, ae1VarM58624e, wk1Var.m57464q());
        }
        u03 u03VarM56388e = u03.m56388e(this.f44980d);
        wk1 wk1Var2 = new wk1();
        Executor executor2 = this.f44978b;
        wk1Var2.m57453f(u03VarM56388e, executor2);
        wk1Var2.m57459l(u03VarM56388e, executor2);
        wk1Var2.m57460m(u03VarM56388e, executor2);
        wk1Var2.m57461n(u03VarM56388e, executor2);
        wk1Var2.m57454g(u03VarM56388e, executor2);
        wk1Var2.m57457j(u03VarM56388e, executor2);
        wk1Var2.m57462o(u03VarM56388e);
        s61 s61Var2 = new s61(this.f44983g);
        zd1 zd1Var2 = new zd1();
        zd1Var2.m58620a(this.f44977a);
        zd1Var2.m58621b(zz2Var.f61624a);
        return mo47441b(s61Var2, zd1Var2.m58624e(), wk1Var2.m57464q());
    }

    @Override // com.google.android.gms.internal.ads.mn2
    /* JADX INFO: renamed from: p */
    public final boolean mo46004p() {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f44986j;
        return (interfaceFutureC16850n == null || interfaceFutureC16850n.isDone()) ? false : true;
    }
}
