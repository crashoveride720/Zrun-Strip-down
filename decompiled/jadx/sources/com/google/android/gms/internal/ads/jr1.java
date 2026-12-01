package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.UUID;
import org.json.JSONObject;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class jr1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f50946a;

    public jr1(bi5 bi5Var, bi5 bi5Var2) {
        this.f50946a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static jr1 m51464a(bi5 bi5Var, bi5 bi5Var2) {
        return new jr1(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        VersionInfoParcel versionInfoParcelM52554a = ((lz0) this.f50946a).m52554a();
        C19070s.m92441g();
        return new C9243mw(UUID.randomUUID().toString(), versionInfoParcelM52554a, "native", new JSONObject(), false, true);
    }
}
