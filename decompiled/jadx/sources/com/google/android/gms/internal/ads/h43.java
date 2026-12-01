package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;
import java.util.concurrent.Executor;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class h43 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ln2 f49086a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ hb3 f49087b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ xa3 f49088c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ l43 f49089d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ m43 f49090e;

    public h43(m43 m43Var, ln2 ln2Var, hb3 hb3Var, xa3 xa3Var, l43 l43Var) {
        this.f49086a = ln2Var;
        this.f49087b = hb3Var;
        this.f49088c = xa3Var;
        this.f49089d = l43Var;
        Objects.requireNonNull(m43Var);
        this.f49090e = m43Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        hb3 hb3Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43765Y6)).booleanValue()) {
            C21183m1.m98903l("Rewarded ad failed to load", th2);
        }
        m43 m43Var = this.f49090e;
        ky1 ky1Var = (ky1) m43Var.m52636g().mo45926j();
        final zze zzeVarM57259b = ky1Var == null ? w63.m57259b(th2, null) : ky1Var.mo48457k().m53332g(th2);
        synchronized (m43Var) {
            try {
                if (ky1Var != null) {
                    ky1Var.mo49541i().mo47630q(zzeVarM57259b);
                    m43Var.m52634e().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.g43
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f48126a.f49090e.m52635f().mo47630q(zzeVarM57259b);
                        }
                    });
                } else {
                    m43Var.m52635f().mo47630q(zzeVarM57259b);
                    m43Var.m52633d(this.f49089d).mo47999H0().mo48457k().m53329d().mo52330P0();
                }
                r63.m54972a(zzeVarM57259b.zza, th2, "RewardedAdLoader.onFailure");
                this.f49086a.mo47868k();
                if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (hb3Var = this.f49087b) == null) {
                    kb3 kb3VarM52637h = m43Var.m52637h();
                    xa3 xa3Var = this.f49088c;
                    xa3Var.mo48170c(zzeVarM57259b);
                    xa3Var.mo48169b(th2);
                    xa3Var.mo48168a(false);
                    kb3VarM52637h.m51761b(xa3Var.mo48167M0());
                } else {
                    hb3Var.m50294f(zzeVarM57259b);
                    xa3 xa3Var2 = this.f49088c;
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
        m43 m43Var = this.f49090e;
        ey1 ey1Var = (ey1) obj;
        synchronized (m43Var) {
            if (ey1Var != null) {
                try {
                    ey1Var.m49152j();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            ey1Var.m49149g().m51821d(m43Var.m52635f());
            this.f49086a.mo47867b(ey1Var);
            Executor executorM52634e = m43Var.m52634e();
            final c43 c43VarM52635f = m43Var.m52635f();
            Objects.requireNonNull(c43VarM52635f);
            executorM52634e.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.f43
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    c43VarM52635f.mo46416e();
                }
            });
            m43Var.m52635f().mo47628n();
            if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (hb3Var = this.f49087b) == null) {
                kb3 kb3VarM52637h = m43Var.m52637h();
                xa3 xa3Var = this.f49088c;
                xa3Var.mo48172g(ey1Var.m49150h().f51866b);
                xa3Var.mo48164K(ey1Var.m49146d().mo51281i());
                xa3Var.mo48168a(true);
                kb3VarM52637h.m51761b(xa3Var.mo48167M0());
            } else {
                hb3Var.m50293e(ey1Var.m49150h().f51866b);
                hb3Var.m50295g(ey1Var.m49146d().mo51281i());
                xa3 xa3Var2 = this.f49088c;
                xa3Var2.mo48168a(true);
                hb3Var.m50289a(xa3Var2);
                hb3Var.m50296h();
            }
        }
    }
}
