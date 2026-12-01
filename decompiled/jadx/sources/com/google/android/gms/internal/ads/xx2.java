package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21183m1;
import p781zd.C21195q0;
import sd.C18458a;

/* JADX INFO: loaded from: classes4.dex */
public final class xx2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final C18458a.a f59953a;

    /* JADX INFO: renamed from: b */
    public final String f59954b;

    /* JADX INFO: renamed from: c */
    public final no3 f59955c;

    public xx2(C18458a.a aVar, String str, no3 no3Var) {
        this.f59953a = aVar;
        this.f59954b = str;
        this.f59955c = no3Var;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        try {
            JSONObject jSONObjectM98958h = C21195q0.m98958h((JSONObject) obj, "pii");
            C18458a.a aVar = this.f59953a;
            if (aVar == null || TextUtils.isEmpty(aVar.m89611a())) {
                String str = this.f59954b;
                if (str != null) {
                    jSONObjectM98958h.put("pdid", str);
                    jSONObjectM98958h.put("pdidtype", "ssaid");
                    return;
                }
                return;
            }
            jSONObjectM98958h.put("rdid", aVar.m89611a());
            jSONObjectM98958h.put("is_lat", aVar.m89612b());
            jSONObjectM98958h.put("idtype", "adid");
            no3 no3Var = this.f59955c;
            if (no3Var.m53538c()) {
                jSONObjectM98958h.put("paidv1_id_android_3p", no3Var.m53536a());
                jSONObjectM98958h.put("paidv1_creation_time_android_3p", no3Var.m53537b());
            }
        } catch (JSONException e10) {
            C21183m1.m98903l("Failed putting Ad ID.", e10);
        }
    }
}
