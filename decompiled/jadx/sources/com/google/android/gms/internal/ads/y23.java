package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class y23 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ln2 f60054a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ hb3 f60055b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ xa3 f60056c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ qp1 f60057d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ a33 f60058e;

    public y23(a33 a33Var, ln2 ln2Var, hb3 hb3Var, xa3 xa3Var, qp1 qp1Var) {
        this.f60054a = ln2Var;
        this.f60055b = hb3Var;
        this.f60056c = xa3Var;
        this.f60057d = qp1Var;
        Objects.requireNonNull(a33Var);
        this.f60058e = a33Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        hb3 hb3Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43765Y6)).booleanValue()) {
            C21183m1.m98903l("Interstitial ad failed to load", th2);
        }
        qp1 qp1Var = this.f60057d;
        final zze zzeVarM53332g = qp1Var.mo54780b().m53332g(th2);
        a33 a33Var = this.f60058e;
        synchronized (a33Var) {
            try {
                a33Var.m46003h(null);
                qp1Var.mo54779a().mo47630q(zzeVarM53332g);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43530K9)).booleanValue()) {
                    a33Var.m45999d().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.v23
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f58304a.f60058e.m46000e().mo47630q(zzeVarM53332g);
                        }
                    });
                    a33Var.m45999d().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.w23
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f58883a.f60058e.m46001f().mo47630q(zzeVarM53332g);
                        }
                    });
                }
                r63.m54972a(zzeVarM53332g.zza, th2, "InterstitialAdLoader.onFailure");
                this.f60054a.mo47868k();
                if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (hb3Var = this.f60055b) == null) {
                    kb3 kb3VarM46002g = a33Var.m46002g();
                    xa3 xa3Var = this.f60056c;
                    xa3Var.mo48170c(zzeVarM53332g);
                    xa3Var.mo48169b(th2);
                    xa3Var.mo48168a(false);
                    kb3VarM46002g.m51761b(xa3Var.mo48167M0());
                } else {
                    hb3Var.m50294f(zzeVarM53332g);
                    xa3 xa3Var2 = this.f60056c;
                    xa3Var2.mo48169b(th2);
                    xa3Var2.mo48168a(false);
                    hb3Var.m50289a(xa3Var2);
                    hb3Var.m50296h();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        hb3 hb3Var;
        a33 a33Var = this.f60058e;
        io1 io1Var = (io1) obj;
        synchronized (a33Var) {
            if (io1Var != null) {
                try {
                    io1Var.m49152j();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            a33Var.m46003h(null);
            s30 s30Var = b40.f43530K9;
            if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                ki1 ki1VarM49149g = io1Var.m49149g();
                ki1VarM49149g.m51818a(a33Var.m46000e());
                ki1VarM49149g.m51821d(a33Var.m46001f());
            }
            this.f60054a.mo47867b(io1Var);
            if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                a33Var.m45999d().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.x23
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f59501a.f60058e.m46000e().mo46416e();
                    }
                });
                a33Var.m45999d().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.u23
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f57758a.f60058e.m46001f().mo46416e();
                    }
                });
            }
            if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (hb3Var = this.f60055b) == null) {
                kb3 kb3VarM46002g = a33Var.m46002g();
                xa3 xa3Var = this.f60056c;
                xa3Var.mo48172g(io1Var.m49150h().f51866b);
                xa3Var.mo48164K(io1Var.m49146d().mo51281i());
                xa3Var.mo48168a(true);
                kb3VarM46002g.m51761b(xa3Var.mo48167M0());
            } else {
                hb3Var.m50293e(io1Var.m49150h().f51866b);
                hb3Var.m50295g(io1Var.m49146d().mo51281i());
                xa3 xa3Var2 = this.f60056c;
                xa3Var2.mo48168a(true);
                hb3Var.m50289a(xa3Var2);
                hb3Var.m50296h();
            }
        }
    }
}
