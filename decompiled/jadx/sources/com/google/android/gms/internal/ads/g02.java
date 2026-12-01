package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes4.dex */
public final class g02 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f47816a;

    /* JADX INFO: renamed from: b */
    public final bi5 f47817b;

    /* JADX INFO: renamed from: c */
    public final bi5 f47818c;

    /* JADX INFO: renamed from: d */
    public final bi5 f47819d;

    /* JADX INFO: renamed from: e */
    public final bi5 f47820e;

    public g02(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f47816a = bi5Var;
        this.f47817b = bi5Var2;
        this.f47818c = bi5Var3;
        this.f47819d = bi5Var4;
        this.f47820e = bi5Var5;
    }

    /* JADX INFO: renamed from: a */
    public static g02 m49529a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        return new g02(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Context contextM56801a = ((uy0) this.f47816a).m56801a();
        final String strMo45900p = ((c82) this.f47817b).mo45900p();
        VersionInfoParcel versionInfoParcelM52554a = ((lz0) this.f47818c).m52554a();
        final EnumC9620wz enumC9620wz = (EnumC9620wz) this.f47819d.mo45900p();
        final String str = (String) this.f47820e.mo45900p();
        C9396qz c9396qz = new C9396qz(new C9582vz(contextM56801a));
        y00 y00VarM58448k0 = z00.m58448k0();
        y00VarM58448k0.m58049A(versionInfoParcelM52554a.buddyApkVersion);
        y00VarM58448k0.m58050B(versionInfoParcelM52554a.clientJarVersion);
        y00VarM58448k0.m58051C(true != versionInfoParcelM52554a.isClientJar ? 2 : 0);
        final z00 z00VarM48133v = y00VarM58448k0.m48133v();
        c9396qz.m54891b(new InterfaceC9359pz() { // from class: com.google.android.gms.internal.ads.f02
            @Override // com.google.android.gms.internal.ads.InterfaceC9359pz
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46920a(y20 y20Var) {
                C9694yz c9694yzM52203Q = y20Var.m58077E().m52203Q();
                c9694yzM52203Q.m58439A(enumC9620wz);
                y20Var.m58078F(c9694yzM52203Q);
                q20 q20VarM52203Q = y20Var.m58075C().m52203Q();
                q20VarM52203Q.m54531A(strMo45900p);
                q20VarM52203Q.m54532B(z00VarM48133v);
                y20Var.m58076D(q20VarM52203Q);
                y20Var.m58083K(str);
            }
        });
        return c9396qz;
    }
}
