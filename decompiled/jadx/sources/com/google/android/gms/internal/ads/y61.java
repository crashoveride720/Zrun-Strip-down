package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.concurrent.Executor;
import p658ue.BinderC19072b;
import p680vd.C19327a0;
import p680vd.InterfaceC19449u0;
import p680vd.InterfaceC19475y2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class y61 extends v61 {

    /* JADX INFO: renamed from: l */
    public final Context f60113l;

    /* JADX INFO: renamed from: m */
    public final View f60114m;

    /* JADX INFO: renamed from: n */
    public final sv0 f60115n;

    /* JADX INFO: renamed from: o */
    public final a53 f60116o;

    /* JADX INFO: renamed from: p */
    public final d91 f60117p;

    /* JADX INFO: renamed from: q */
    public final qs1 f60118q;

    /* JADX INFO: renamed from: r */
    public final in1 f60119r;

    /* JADX INFO: renamed from: s */
    public final lh5 f60120s;

    /* JADX INFO: renamed from: t */
    public final Executor f60121t;

    /* JADX INFO: renamed from: u */
    public zzr f60122u;

    public y61(e91 e91Var, Context context, a53 a53Var, View view, sv0 sv0Var, d91 d91Var, qs1 qs1Var, in1 in1Var, lh5 lh5Var, Executor executor) {
        super(e91Var);
        this.f60113l = context;
        this.f60114m = view;
        this.f60115n = sv0Var;
        this.f60116o = a53Var;
        this.f60117p = d91Var;
        this.f60118q = qs1Var;
        this.f60119r = in1Var;
        this.f60120s = lh5Var;
        this.f60121t = executor;
    }

    @Override // com.google.android.gms.internal.ads.f91
    /* JADX INFO: renamed from: b */
    public final void mo46533b() {
        this.f60121t.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.x61
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f59565a.m58139s();
            }
        });
        super.mo46533b();
    }

    @Override // com.google.android.gms.internal.ads.v61
    /* JADX INFO: renamed from: k */
    public final View mo56849k() {
        return this.f60114m;
    }

    @Override // com.google.android.gms.internal.ads.v61
    /* JADX INFO: renamed from: l */
    public final void mo56850l(ViewGroup viewGroup, zzr zzrVar) {
        sv0 sv0Var;
        if (viewGroup == null || (sv0Var = this.f60115n) == null) {
            return;
        }
        sv0Var.mo54456y0(gy0.m50091a(zzrVar));
        viewGroup.setMinimumHeight(zzrVar.zzc);
        viewGroup.setMinimumWidth(zzrVar.zzf);
        this.f60122u = zzrVar;
    }

    @Override // com.google.android.gms.internal.ads.v61
    /* JADX INFO: renamed from: m */
    public final InterfaceC19475y2 mo56851m() {
        try {
            return this.f60117p.mo48119k();
        } catch (a63 unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.v61
    /* JADX INFO: renamed from: n */
    public final a53 mo56852n() {
        zzr zzrVar = this.f60122u;
        if (zzrVar != null) {
            return z53.m58526b(zzrVar);
        }
        z43 z43Var = this.f47426b;
        if (z43Var.f60746c0) {
            for (String str : z43Var.f60741a) {
                if (str == null || !str.contains("FirstParty")) {
                }
            }
            View view = this.f60114m;
            return new a53(view.getWidth(), view.getHeight(), false);
        }
        return (a53) z43Var.f60775r.get(0);
    }

    @Override // com.google.android.gms.internal.ads.v61
    /* JADX INFO: renamed from: o */
    public final a53 mo56853o() {
        return this.f60116o;
    }

    @Override // com.google.android.gms.internal.ads.v61
    /* JADX INFO: renamed from: p */
    public final int mo56854p() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44017m9)).booleanValue() && this.f47426b.f60754g0) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44035n9)).booleanValue()) {
                return 0;
            }
        }
        return this.f47425a.f51866b.f51171b.f45118c;
    }

    @Override // com.google.android.gms.internal.ads.v61
    /* JADX INFO: renamed from: q */
    public final int mo56855q() {
        return this.f47425a.f51866b.f51171b.f45119d;
    }

    @Override // com.google.android.gms.internal.ads.v61
    /* JADX INFO: renamed from: r */
    public final void mo56856r() {
        this.f60119r.m50772k();
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m58139s() {
        b90 b90VarM54828d = this.f60118q.m54828d();
        if (b90VarM54828d == null) {
            return;
        }
        try {
            b90VarM54828d.mo46880x5((InterfaceC19449u0) this.f60120s.m52294p(), BinderC19072b.m92462n1(this.f60113l));
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("RemoteException when notifyAdLoad is called", e10);
        }
    }
}
