package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class qn2 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ln2 f55062a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ hb3 f55063b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ xa3 f55064c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ nq1 f55065d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ tn2 f55066e;

    public qn2(tn2 tn2Var, ln2 ln2Var, hb3 hb3Var, xa3 xa3Var, nq1 nq1Var) {
        this.f55062a = ln2Var;
        this.f55063b = hb3Var;
        this.f55064c = xa3Var;
        this.f55065d = nq1Var;
        Objects.requireNonNull(tn2Var);
        this.f55066e = tn2Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        hb3 hb3Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43765Y6)).booleanValue()) {
            C21183m1.m98903l("Native ad failed to load", th2);
        }
        nq1 nq1Var = this.f55065d;
        final zze zzeVarM53332g = nq1Var.mo53598a().m53332g(th2);
        nq1Var.mo53599b().mo47630q(zzeVarM53332g);
        tn2 tn2Var = this.f55066e;
        tn2Var.m56203d().mo46771j().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.on2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f53981a.f55066e.m56204e().m51440e().mo47630q(zzeVarM53332g);
            }
        });
        r63.m54972a(zzeVarM53332g.zza, th2, "NativeAdLoader.onFailure");
        this.f55062a.mo47868k();
        if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (hb3Var = this.f55063b) == null) {
            kb3 kb3VarM56205f = tn2Var.m56205f();
            xa3 xa3Var = this.f55064c;
            xa3Var.mo48170c(zzeVarM53332g);
            xa3Var.mo48169b(th2);
            xa3Var.mo48168a(false);
            kb3VarM56205f.m51761b(xa3Var.mo48167M0());
            return;
        }
        hb3Var.m50294f(zzeVarM53332g);
        xa3 xa3Var2 = this.f55064c;
        xa3Var2.mo48169b(th2);
        xa3Var2.mo48168a(false);
        hb3Var.m50289a(xa3Var2);
        hb3Var.m50296h();
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        hb3 hb3Var;
        tn2 tn2Var = this.f55066e;
        f91 f91Var = (f91) obj;
        synchronized (tn2Var) {
            if (f91Var != null) {
                try {
                    f91Var.m49152j();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            f91Var.m49149g().m51818a(tn2Var.m56204e().m51438c());
            this.f55062a.mo47867b(f91Var);
            tn2Var.m56203d().mo46771j().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.pn2
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f54562a.f55066e.m56204e().m51439d().mo46416e();
                }
            });
            if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (hb3Var = this.f55063b) == null) {
                kb3 kb3VarM56205f = tn2Var.m56205f();
                xa3 xa3Var = this.f55064c;
                xa3Var.mo48172g(f91Var.m49150h().f51866b);
                xa3Var.mo48164K(f91Var.m49146d().mo51281i());
                xa3Var.mo48168a(true);
                kb3VarM56205f.m51761b(xa3Var.mo48167M0());
            } else {
                hb3Var.m50293e(f91Var.m49150h().f51866b);
                hb3Var.m50295g(f91Var.m49146d().mo51281i());
                xa3 xa3Var2 = this.f55064c;
                xa3Var2.mo48168a(true);
                hb3Var.m50289a(xa3Var2);
                hb3Var.m50296h();
            }
        }
    }
}
