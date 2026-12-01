package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class e13 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hb3 f46680a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xa3 f46681b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ b81 f46682c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ j13 f46683d;

    public e13(j13 j13Var, hb3 hb3Var, xa3 xa3Var, b81 b81Var) {
        this.f46680a = hb3Var;
        this.f46681b = xa3Var;
        this.f46682c = b81Var;
        Objects.requireNonNull(j13Var);
        this.f46683d = j13Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        hb3 hb3Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43765Y6)).booleanValue()) {
            C21183m1.m98903l("Banner ad failed to load", th2);
        }
        j13 j13Var = this.f46683d;
        synchronized (j13Var) {
            try {
                b81 b81Var = this.f46682c;
                zze zzeVarM53332g = b81Var.mo46867b().m53332g(th2);
                j13Var.m51078s(zzeVarM53332g);
                b81Var.mo46866a().mo47630q(zzeVarM53332g);
                r63.m54972a(zzeVarM53332g.zza, th2, "BannerAdLoader.onFailure");
                if (j13Var.m51077r()) {
                    j13Var.m51073m();
                    j13Var.m51074n().m56973t1(j13Var.m51076q().m47816a());
                }
                if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (hb3Var = this.f46680a) == null) {
                    kb3 kb3VarM51075o = j13Var.m51075o();
                    xa3 xa3Var = this.f46681b;
                    xa3Var.mo48170c(zzeVarM53332g);
                    xa3Var.mo48169b(th2);
                    xa3Var.mo48168a(false);
                    kb3VarM51075o.m51761b(xa3Var.mo48167M0());
                } else {
                    hb3Var.m50294f(zzeVarM53332g);
                    xa3 xa3Var2 = this.f46681b;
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
        j13 j13Var = this.f46683d;
        v61 v61Var = (v61) obj;
        synchronized (j13Var) {
            if (v61Var != null) {
                try {
                    v61Var.m49152j();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (j13Var.m51077r()) {
                j13Var.m51062b();
            }
            if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (hb3Var = this.f46680a) == null) {
                kb3 kb3VarM51075o = j13Var.m51075o();
                xa3 xa3Var = this.f46681b;
                xa3Var.mo48172g(v61Var.m49150h().f51866b);
                xa3Var.mo48164K(v61Var.m49146d().mo51281i());
                xa3Var.mo48168a(true);
                kb3VarM51075o.m51761b(xa3Var.mo48167M0());
            } else {
                hb3Var.m50293e(v61Var.m49150h().f51866b);
                hb3Var.m50295g(v61Var.m49146d().mo51281i());
                xa3 xa3Var2 = this.f46681b;
                xa3Var2.mo48168a(true);
                hb3Var.m50289a(xa3Var2);
                hb3Var.m50296h();
            }
        }
    }
}
