package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class tz0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f57466a;

    /* JADX INFO: renamed from: b */
    public final bi5 f57467b;

    public tz0(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f57466a = bi5Var;
        this.f57467b = bi5Var2;
    }

    /* JADX INFO: renamed from: b */
    public static tz0 m56374b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new tz0(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final vl0 mo45900p() {
        Context contextM56801a = ((uy0) this.f57466a).m56801a();
        kb3 kb3Var = (kb3) this.f57467b.mo45900p();
        tf4 tf4VarM57770b = x83.m57770b();
        qf0 qf0VarM50326a = C19070s.m92456v().m50326a(contextM56801a, VersionInfoParcel.forPackage(), kb3Var);
        kf0 kf0Var = nf0.f53311a;
        qf0VarM50326a.m54682a("google.afma.request.getAdDictionary", kf0Var, kf0Var);
        return new yl0(contextM56801a, C19070s.m92456v().m50326a(contextM56801a, VersionInfoParcel.forPackage(), kb3Var).m54682a("google.afma.sdkConstants.getSdkConstants", kf0Var, kf0Var), VersionInfoParcel.forPackage(), tf4VarM57770b);
    }
}
