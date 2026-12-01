package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes4.dex */
public final class lz0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final ny0 f52341a;

    public lz0(ny0 ny0Var) {
        this.f52341a = ny0Var;
    }

    /* JADX INFO: renamed from: b */
    public static lz0 m52552b(ny0 ny0Var) {
        return new lz0(ny0Var);
    }

    /* JADX INFO: renamed from: c */
    public static VersionInfoParcel m52553c(ny0 ny0Var) {
        VersionInfoParcel versionInfoParcelM53660d = ny0Var.m53660d();
        ai5.m46273b(versionInfoParcelM53660d);
        return versionInfoParcelM53660d;
    }

    /* JADX INFO: renamed from: a */
    public final VersionInfoParcel m52554a() {
        return m52553c(this.f52341a);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        return m52553c(this.f52341a);
    }
}
