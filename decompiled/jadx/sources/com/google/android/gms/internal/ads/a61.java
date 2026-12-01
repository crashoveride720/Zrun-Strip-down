package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a61 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f42601a;

    public a61(bi5 bi5Var) {
        this.f42601a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static a61 m46040a(bi5 bi5Var) {
        return new a61(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        try {
            return new JSONObject(((x91) this.f42601a).m57774a().f60791z);
        } catch (JSONException unused) {
            return null;
        }
    }
}
