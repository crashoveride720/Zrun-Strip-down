package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p515od.C16772y;
import p518og.InterfaceFutureC16850n;
import p658ue.BinderC19072b;
import p680vd.C19327a0;
import p680vd.InterfaceC19475y2;
import p781zd.C21183m1;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class jg2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f50792a;

    /* JADX INFO: renamed from: b */
    public final b81 f50793b;

    /* JADX INFO: renamed from: c */
    public final Executor f50794c;

    public jg2(Context context, b81 b81Var, Executor executor) {
        this.f50792a = context;
        this.f50793b = b81Var;
        this.f50794c = executor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, final z43 z43Var, hf2 hf2Var) throws wi2, a63 {
        final View viewM55531f;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44017m9)).booleanValue() && z43Var.f60754g0) {
            vg0 vg0VarM55533h = ((s63) hf2Var.f49243b).m55533h();
            if (vg0VarM55533h == null) {
                int i10 = C21183m1.f102850b;
                C0195o.m904c("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                throw new a63(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
            }
            try {
                viewM55531f = (View) BinderC19072b.m92463z0(vg0VarM55533h.mo56129i());
                boolean zMo56128G0 = vg0VarM55533h.mo56128G0();
                if (viewM55531f == null) {
                    throw new a63(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                }
                if (zMo56128G0) {
                    try {
                        viewM55531f = (View) jf4.m51327j(jf4.m51318a(null), new pe4() { // from class: com.google.android.gms.internal.ads.hg2
                            @Override // com.google.android.gms.internal.ads.pe4
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                                return this.f49258a.m51346c(viewM55531f, z43Var, obj);
                            }
                        }, kq0.f51522f).get();
                    } catch (InterruptedException | ExecutionException e10) {
                        wz1.m57650a(e10);
                        return null;
                    }
                }
            } catch (RemoteException e11) {
                wz1.m57650a(e11);
                return null;
            }
        } else {
            viewM55531f = ((s63) hf2Var.f49243b).m55531f();
        }
        b81 b81Var = this.f50793b;
        w91 w91Var = new w91(l53Var, z43Var, hf2Var.f49242a);
        final s63 s63Var = (s63) hf2Var.f49243b;
        Objects.requireNonNull(s63Var);
        w61 w61VarMo46870e = b81Var.mo46870e(w91Var, new c71(viewM55531f, null, new d91() { // from class: com.google.android.gms.internal.ads.ig2
            @Override // com.google.android.gms.internal.ads.d91
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC19475y2 mo48119k() {
                return s63Var.m55550y();
            }
        }, (a53) z43Var.f60781u.get(0)));
        w61VarMo46870e.mo50132j().m46347R0(viewM55531f);
        w61VarMo46870e.mo47425a().m56994E0(new h41(s63Var), this.f50794c);
        ((ug2) hf2Var.f49244c).m56591b6(w61VarMo46870e.mo47427f());
        return w61VarMo46870e.mo50130h();
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        zzr zzrVar;
        t53 t53Var = l53Var.f51865a.f49108a;
        zzr zzrVar2 = t53Var.f56829f;
        if (zzrVar2.zzn) {
            zzrVar = new zzr(this.f50792a, C16772y.m83952b(zzrVar2.zze, zzrVar2.zzb));
        } else {
            zzrVar = (((Boolean) C19327a0.m93451c().m58502d(b40.f44017m9)).booleanValue() && z43Var.f60754g0) ? new zzr(this.f50792a, C16772y.m83953c(zzrVar2.zze, zzrVar2.zzb)) : z53.m58525a(this.f50792a, z43Var.f60781u);
        }
        zzr zzrVar3 = zzrVar;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44017m9)).booleanValue() && z43Var.f60754g0) {
            ((s63) hf2Var.f49243b).m55532g(this.f50792a, zzrVar3, t53Var.f56827d, z43Var.f60783v.toString(), C21195q0.m98963m(z43Var.f60777s), (sg0) hf2Var.f49244c);
        } else {
            ((s63) hf2Var.f49243b).m55537l(this.f50792a, zzrVar3, t53Var.f56827d, z43Var.f60783v.toString(), C21195q0.m98963m(z43Var.f60777s), (sg0) hf2Var.f49244c);
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m51346c(View view, z43 z43Var, Object obj) {
        return jf4.m51318a(r81.m55002a(this.f50792a, view, z43Var));
    }
}
