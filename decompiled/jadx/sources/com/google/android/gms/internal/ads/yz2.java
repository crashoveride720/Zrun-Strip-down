package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class yz2 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ln2 f60620a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ hb3 f60621b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ xa3 f60622c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ zz2 f60623d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ c03 f60624e;

    public yz2(c03 c03Var, ln2 ln2Var, hb3 hb3Var, xa3 xa3Var, zz2 zz2Var) {
        this.f60620a = ln2Var;
        this.f60621b = hb3Var;
        this.f60622c = xa3Var;
        this.f60623d = zz2Var;
        Objects.requireNonNull(c03Var);
        this.f60624e = c03Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        hb3 hb3Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43765Y6)).booleanValue()) {
            C21183m1.m98903l("App open ad failed to load", th2);
        }
        c03 c03Var = this.f60624e;
        f61 f61Var = (f61) c03Var.m47448i().mo45926j();
        final zze zzeVarM57259b = f61Var == null ? w63.m57259b(th2, null) : f61Var.mo48457k().m53332g(th2);
        synchronized (c03Var) {
            try {
                c03Var.m47450k(null);
                if (f61Var != null) {
                    f61Var.mo48455i().mo47630q(zzeVarM57259b);
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43513J9)).booleanValue()) {
                        c03Var.m47446g().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.xz2
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f59990a.f60624e.m47447h().mo47630q(zzeVarM57259b);
                            }
                        });
                    }
                } else {
                    c03Var.m47447h().mo47630q(zzeVarM57259b);
                    ((f61) c03Var.m47445f(this.f60623d).mo47999H0()).mo48457k().m53329d().mo52330P0();
                }
                r63.m54972a(zzeVarM57259b.zza, th2, "AppOpenAdLoader.onFailure");
                this.f60620a.mo47868k();
                if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (hb3Var = this.f60621b) == null) {
                    kb3 kb3VarM47449j = c03Var.m47449j();
                    xa3 xa3Var = this.f60622c;
                    xa3Var.mo48170c(zzeVarM57259b);
                    xa3Var.mo48169b(th2);
                    xa3Var.mo48168a(false);
                    kb3VarM47449j.m51761b(xa3Var.mo48167M0());
                } else {
                    hb3Var.m50294f(zzeVarM57259b);
                    xa3 xa3Var2 = this.f60622c;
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
        c03 c03Var = this.f60624e;
        f91 f91Var = (f91) obj;
        synchronized (c03Var) {
            if (f91Var != null) {
                try {
                    f91Var.m49152j();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c03Var.m47450k(null);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43513J9)).booleanValue()) {
                f91Var.m49149g().m51820c(c03Var.m47447h());
            }
            this.f60620a.mo47867b(f91Var);
            if (!((Boolean) x50.f59552c.m53280e()).booleanValue() || (hb3Var = this.f60621b) == null) {
                kb3 kb3VarM47449j = c03Var.m47449j();
                xa3 xa3Var = this.f60622c;
                xa3Var.mo48172g(f91Var.m49150h().f51866b);
                xa3Var.mo48164K(f91Var.m49146d().mo51281i());
                xa3Var.mo48168a(true);
                kb3VarM47449j.m51761b(xa3Var.mo48167M0());
            } else {
                hb3Var.m50293e(f91Var.m49150h().f51866b);
                hb3Var.m50295g(f91Var.m49146d().mo51281i());
                xa3 xa3Var2 = this.f60622c;
                xa3Var2.mo48168a(true);
                hb3Var.m50289a(xa3Var2);
                hb3Var.m50296h();
            }
        }
    }
}
