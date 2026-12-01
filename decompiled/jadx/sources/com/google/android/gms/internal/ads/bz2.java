package com.google.android.gms.internal.ads;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19466x;
import p781zd.C21183m1;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class bz2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final Bundle f44819a;

    public bz2(Bundle bundle) {
        this.f44819a = bundle;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        Bundle bundle = this.f44819a;
        if (bundle != null) {
            try {
                C21195q0.m98958h(C21195q0.m98958h(jSONObject, "device"), "play_store").put("parental_controls", C19466x.m93622a().m874x(bundle));
            } catch (JSONException unused) {
                C21183m1.m98902k("Failed putting parental controls bundle.");
            }
        }
    }
}
