package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19466x;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class tz2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final Map f57469a;

    public tz2(Map map) {
        this.f57469a = map;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        try {
            ((JSONObject) obj).put("video_decoders", C19466x.m93622a().m872v(this.f57469a));
        } catch (JSONException e10) {
            C21183m1.m98902k("Could not encode video decoder properties: ".concat(String.valueOf(e10.getMessage())));
        }
    }
}
