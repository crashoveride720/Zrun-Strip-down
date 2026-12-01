package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.UUID;
import org.json.JSONObject;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class t51 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f56797a;

    /* JADX INFO: renamed from: b */
    public final bi5 f56798b;

    /* JADX INFO: renamed from: c */
    public final bi5 f56799c;

    public t51(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f56797a = bi5Var;
        this.f56798b = bi5Var2;
        this.f56799c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static t51 m55988a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new t51(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        VersionInfoParcel versionInfoParcelM52554a = ((lz0) this.f56797a).m52554a();
        JSONObject jSONObject = (JSONObject) this.f56798b.mo45900p();
        String str = (String) this.f56799c.mo45900p();
        boolean zEquals = "native".equals(str);
        C19070s.m92441g();
        return new C9243mw(UUID.randomUUID().toString(), versionInfoParcelM52554a, str, jSONObject, false, zEquals);
    }
}
