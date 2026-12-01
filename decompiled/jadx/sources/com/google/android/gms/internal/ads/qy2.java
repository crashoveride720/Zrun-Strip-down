package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class qy2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final JSONObject f55253a;

    public qy2(Context context) {
        this.f55253a = yl0.m58272c(context, VersionInfoParcel.forPackage());
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m54887a(JSONObject jSONObject) {
        try {
            jSONObject.put("gms_sdk_env", this.f55253a);
        } catch (JSONException unused) {
            C21183m1.m98902k("Failed putting version constants.");
        }
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return ((Boolean) C19327a0.m93451c().m58502d(b40.f43636Qd)).booleanValue() ? jf4.m51318a(new vw2() { // from class: com.google.android.gms.internal.ads.oy2
            @Override // com.google.android.gms.internal.ads.vw2
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46581a(Object obj) {
            }
        }) : jf4.m51318a(new vw2() { // from class: com.google.android.gms.internal.ads.py2
            @Override // com.google.android.gms.internal.ads.vw2
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46581a(Object obj) {
                this.f54708a.m54887a((JSONObject) obj);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 46;
    }
}
