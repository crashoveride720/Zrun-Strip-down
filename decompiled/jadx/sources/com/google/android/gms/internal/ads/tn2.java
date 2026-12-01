package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.concurrent.ScheduledExecutorService;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p680vd.InterfaceC19384j1;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class tn2 implements mn2 {

    /* JADX INFO: renamed from: a */
    public final s53 f57087a;

    /* JADX INFO: renamed from: b */
    public final ly0 f57088b;

    /* JADX INFO: renamed from: c */
    public final Context f57089c;

    /* JADX INFO: renamed from: d */
    public final jn2 f57090d;

    /* JADX INFO: renamed from: e */
    public final kb3 f57091e;

    /* JADX INFO: renamed from: f */
    public v91 f57092f;

    public tn2(ly0 ly0Var, Context context, jn2 jn2Var, s53 s53Var) {
        this.f57088b = ly0Var;
        this.f57089c = context;
        this.f57090d = jn2Var;
        this.f57087a = s53Var;
        this.f57091e = ly0Var.mo46761G();
        s53Var.m55472W(jn2Var.m51438c());
    }

    @Override // com.google.android.gms.internal.ads.mn2
    /* JADX INFO: renamed from: a */
    public final boolean mo45996a(zzm zzmVar, String str, kn2 kn2Var, ln2 ln2Var) throws RemoteException {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44083q3)).booleanValue()) {
            C19466x.m93624c();
        }
        C19070s.m92441g();
        Context context = this.f57089c;
        if (C21148d2.m98832k(context) && zzmVar.zzs == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Failed to load the ad because app ID is missing.");
            this.f57088b.mo46771j().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.sn2
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f56519a.m56201b();
                }
            });
            return false;
        }
        if (str == null) {
            int i11 = C21183m1.f102850b;
            C0195o.m904c("Ad unit ID should not be null for NativeAdLoader.");
            this.f57088b.mo46771j().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.rn2
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f55713a.m56202c();
                }
            });
            return false;
        }
        boolean z10 = zzmVar.zzf;
        r63.m54973b(context, z10);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue() && z10) {
            this.f57088b.mo46760F().m55993d(true);
        }
        int i12 = ((nn2) kn2Var).f53434a;
        long jMo89628b = C19070s.m92449o().mo89628b();
        String strM55406a = s12.PUBLIC_API_CALL.m55406a();
        Long lValueOf = Long.valueOf(jMo89628b);
        Bundle bundleM56400a = u12.m56400a(new Pair(strM55406a, lValueOf), new Pair(s12.DYNAMITE_ENTER.m55406a(), lValueOf));
        s53 s53Var = this.f57087a;
        s53Var.m55450A(zzmVar);
        s53Var.m55474Y(bundleM56400a);
        s53Var.m55464O(i12);
        t53 t53VarM55478b = s53Var.m55478b();
        xa3 xa3VarM57781d = xa3.m57781d(context, gb3.m49678g(t53VarM55478b), 8, zzmVar);
        InterfaceC19384j1 interfaceC19384j1 = t53VarM55478b.f56838o;
        if (interfaceC19384j1 != null) {
            this.f57090d.m51438c().m57017O(interfaceC19384j1);
        }
        ly0 ly0Var = this.f57088b;
        mq1 mq1VarMo46784x = ly0Var.mo46784x();
        zd1 zd1Var = new zd1();
        zd1Var.m58620a(context);
        zd1Var.m58621b(t53VarM55478b);
        mq1VarMo46784x.mo53066h(zd1Var.m58624e());
        wk1 wk1Var = new wk1();
        jn2 jn2Var = this.f57090d;
        wk1Var.m57455h(jn2Var.m51438c(), ly0Var.mo46771j());
        mq1VarMo46784x.mo53069s(wk1Var.m57464q());
        mq1VarMo46784x.mo53068n(jn2Var.m51437b());
        hb3 hb3VarMo53600c = null;
        mq1VarMo46784x.mo53065f(new s61(null));
        nq1 nq1VarMo53067k = mq1VarMo46784x.mo53067k();
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            hb3VarMo53600c = nq1VarMo53067k.mo53600c();
            hb3VarMo53600c.m50297i(8);
            hb3VarMo53600c.m50291c(zzmVar.zzp);
            hb3VarMo53600c.m50292d(zzmVar.zzm);
        }
        hb3 hb3Var = hb3VarMo53600c;
        ly0Var.mo46759E().m56023a(1);
        tf4 tf4VarM57770b = x83.m57770b();
        ScheduledExecutorService scheduledExecutorServiceMo46772k = ly0Var.mo46772k();
        na1 na1VarMo53598a = nq1VarMo53067k.mo53598a();
        v91 v91Var = new v91(tf4VarM57770b, scheduledExecutorServiceMo46772k, na1VarMo53598a.m53328c(na1VarMo53598a.m53327b()));
        this.f57092f = v91Var;
        v91Var.m56880a(new qn2(this, ln2Var, hb3Var, xa3VarM57781d, nq1VarMo53067k));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m56201b() {
        this.f57090d.m51440e().mo47630q(w63.m57261d(4, null, null));
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m56202c() {
        this.f57090d.m51440e().mo47630q(w63.m57261d(6, null, null));
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ly0 m56203d() {
        return this.f57088b;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ jn2 m56204e() {
        return this.f57090d;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ kb3 m56205f() {
        return this.f57091e;
    }

    @Override // com.google.android.gms.internal.ads.mn2
    /* JADX INFO: renamed from: p */
    public final boolean mo46004p() {
        v91 v91Var = this.f57092f;
        return v91Var != null && v91Var.m56881b();
    }
}
