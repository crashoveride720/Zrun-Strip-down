package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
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
public final class m43 implements mn2 {

    /* JADX INFO: renamed from: a */
    public final Context f52422a;

    /* JADX INFO: renamed from: b */
    public final Executor f52423b;

    /* JADX INFO: renamed from: c */
    public final ly0 f52424c;

    /* JADX INFO: renamed from: d */
    public final c43 f52425d;

    /* JADX INFO: renamed from: e */
    public final o23 f52426e;

    /* JADX INFO: renamed from: f */
    public final m53 f52427f;

    /* JADX INFO: renamed from: g */
    public final kb3 f52428g;

    /* JADX INFO: renamed from: h */
    public final s53 f52429h;

    /* JADX INFO: renamed from: i */
    public InterfaceFutureC16850n f52430i;

    public m43(Context context, Executor executor, ly0 ly0Var, o23 o23Var, c43 c43Var, s53 s53Var, m53 m53Var) {
        this.f52422a = context;
        this.f52423b = executor;
        this.f52424c = ly0Var;
        this.f52426e = o23Var;
        this.f52425d = c43Var;
        this.f52429h = s53Var;
        this.f52427f = m53Var;
        this.f52428g = ly0Var.mo46761G();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    @Override // com.google.android.gms.internal.ads.mn2
    /* JADX INFO: renamed from: a */
    public final boolean mo45996a(zzm zzmVar, String str, kn2 kn2Var, ln2 ln2Var) throws RemoteException {
        hb3 hb3Var;
        zzcda zzcdaVar = new zzcda(zzmVar, str);
        String str2 = zzcdaVar.zzb;
        if (str2 == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Ad unit ID should not be null for rewarded video ad.");
            this.f52423b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.k43
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f51150a.m52631b();
                }
            });
            return false;
        }
        InterfaceFutureC16850n interfaceFutureC16850n = this.f52430i;
        if (interfaceFutureC16850n != null && !interfaceFutureC16850n.isDone()) {
            return false;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44083q3)).booleanValue()) {
            C19466x.m93624c();
        }
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            o23 o23Var = this.f52426e;
            if (o23Var.mo45926j() != null) {
                hb3 hb3VarMo48456j = ((ky1) o23Var.mo45926j()).mo48456j();
                hb3VarMo48456j.m50297i(5);
                zzm zzmVar2 = zzcdaVar.zza;
                hb3VarMo48456j.m50291c(zzmVar2.zzp);
                hb3VarMo48456j.m50292d(zzmVar2.zzm);
                hb3Var = hb3VarMo48456j;
            } else {
                hb3Var = null;
            }
        } else {
            hb3Var = null;
        }
        Context context = this.f52422a;
        zzm zzmVar3 = zzcdaVar.zza;
        boolean z10 = zzmVar3.zzf;
        r63.m54973b(context, z10);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue() && z10) {
            this.f52424c.mo46760F().m55993d(true);
        }
        Bundle bundleM56400a = u12.m56400a(new Pair(s12.PUBLIC_API_CALL.m55406a(), Long.valueOf(zzmVar3.zzz)), new Pair(s12.DYNAMITE_ENTER.m55406a(), Long.valueOf(C19070s.m92449o().mo89628b())));
        s53 s53Var = this.f52429h;
        s53Var.m55459J(str2);
        s53Var.m55455F(zzr.zzc());
        s53Var.m55450A(zzmVar3);
        s53Var.m55474Y(bundleM56400a);
        t53 t53VarM55478b = s53Var.m55478b();
        xa3 xa3VarM57781d = xa3.m57781d(context, gb3.m49678g(t53VarM55478b), 5, zzmVar3);
        l43 l43Var = new l43(null);
        l43Var.f51825a = t53VarM55478b;
        InterfaceFutureC16850n interfaceFutureC16850nMo45923a = this.f52426e.mo45923a(new p23(l43Var, null), new n23() { // from class: com.google.android.gms.internal.ads.j43
            @Override // com.google.android.gms.internal.ads.n23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ xd1 mo45892a(m23 m23Var) {
                return this.f50626a.m52632c(m23Var);
            }
        }, null);
        this.f52430i = interfaceFutureC16850nMo45923a;
        jf4.m51336s(interfaceFutureC16850nMo45923a, new h43(this, ln2Var, hb3Var, xa3VarM57781d, l43Var), this.f52423b);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m52631b() {
        this.f52425d.mo47630q(w63.m57261d(6, null, null));
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Executor m52634e() {
        return this.f52423b;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ c43 m52635f() {
        return this.f52425d;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ o23 m52636g() {
        return this.f52426e;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ kb3 m52637h() {
        return this.f52428g;
    }

    /* JADX INFO: renamed from: i */
    public final void m52638i(int i10) {
        this.f52429h.m55462M().m49059a(i10);
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final jy1 m52633d(m23 m23Var) {
        jy1 jy1VarMo46785y = this.f52424c.mo46785y();
        zd1 zd1Var = new zd1();
        zd1Var.m58620a(this.f52422a);
        zd1Var.m58621b(((l43) m23Var).f51825a);
        zd1Var.m58625f(this.f52427f);
        jy1VarMo46785y.mo49021b(zd1Var.m58624e());
        jy1VarMo46785y.mo49020a(new wk1().m57464q());
        return jy1VarMo46785y;
    }

    @Override // com.google.android.gms.internal.ads.mn2
    /* JADX INFO: renamed from: p */
    public final boolean mo46004p() {
        throw null;
    }
}
