package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ey2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f47231a;

    public ey2(String str) {
        this.f47231a = str;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        try {
            ((JSONObject) obj).put("ms", this.f47231a);
        } catch (JSONException e10) {
            C21183m1.m98903l("Failed putting Ad ID.", e10);
        }
    }
}
