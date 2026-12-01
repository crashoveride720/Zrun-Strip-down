package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import p781zd.C21206u;

/* JADX INFO: loaded from: classes4.dex */
public final class bd1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f44401a;

    /* JADX INFO: renamed from: b */
    public final bi5 f44402b;

    /* JADX INFO: renamed from: c */
    public final bi5 f44403c;

    public bd1(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f44401a = bi5Var;
        this.f44402b = bi5Var2;
        this.f44403c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static bd1 m46919a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new bd1(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        final Context context = (Context) this.f44401a.mo45900p();
        final VersionInfoParcel versionInfoParcelM52554a = ((lz0) this.f44402b).m52554a();
        final t53 t53VarM50317a = ((he1) this.f44403c).m50317a();
        return new x54() { // from class: com.google.android.gms.internal.ads.ad1
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                z43 z43Var = (z43) obj;
                C21206u c21206u = new C21206u(context);
                c21206u.m98991e(z43Var.f60705B);
                c21206u.m98992f(z43Var.f60707C.toString());
                c21206u.m98990d(versionInfoParcelM52554a.afmaVersion);
                c21206u.m98989c(t53VarM50317a.f56830g);
                return c21206u;
            }
        };
    }
}
