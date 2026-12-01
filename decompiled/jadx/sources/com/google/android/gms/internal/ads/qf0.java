package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import p781zd.InterfaceC21146d0;

/* JADX INFO: loaded from: classes4.dex */
public final class qf0 {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC21146d0 f54943b = new of0();

    /* JADX INFO: renamed from: c */
    public static final InterfaceC21146d0 f54944c = new pf0();

    /* JADX INFO: renamed from: a */
    public final bf0 f54945a;

    public qf0(Context context, VersionInfoParcel versionInfoParcel, String str, kb3 kb3Var) {
        this.f54945a = new bf0(context, versionInfoParcel, str, f54943b, f54944c, kb3Var);
    }

    /* JADX INFO: renamed from: a */
    public final gf0 m54682a(String str, jf0 jf0Var, if0 if0Var) {
        return new uf0(this.f54945a, str, jf0Var, if0Var);
    }

    /* JADX INFO: renamed from: b */
    public final zf0 m54683b() {
        return new zf0(this.f54945a);
    }

    /* JADX INFO: renamed from: c */
    public final void m54684c() {
        this.f54945a.m46942c();
    }
}
