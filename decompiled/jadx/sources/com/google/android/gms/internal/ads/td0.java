package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19466x;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public interface td0 extends fe0, sd0 {
    @Override // com.google.android.gms.internal.ads.fe0
    /* JADX INFO: renamed from: a */
    default void mo49203a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + String.valueOf(str2).length() + 2);
        sb2.append(str);
        sb2.append("(");
        sb2.append(str2);
        sb2.append(");");
        mo48688h(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.fe0
    /* JADX INFO: renamed from: e */
    default void mo49204e(String str, JSONObject jSONObject) {
        mo49203a(str, jSONObject.toString());
    }

    /* JADX INFO: renamed from: h */
    void mo48688h(String str);

    @Override // com.google.android.gms.internal.ads.sd0
    /* JADX INFO: renamed from: i */
    default void mo54430i(String str, Map map) {
        try {
            mo54432j(str, C19466x.m93622a().m872v(map));
        } catch (JSONException unused) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.sd0
    /* JADX INFO: renamed from: j */
    default void mo54432j(String str, JSONObject jSONObject) {
        String string = jSONObject.toString();
        StringBuilder sb2 = new StringBuilder("(window.AFMA_ReceiveMessage || function() {})('");
        sb2.append(str);
        sb2.append("',");
        sb2.append(string);
        sb2.append(");");
        String string2 = sb2.toString();
        int i10 = C21183m1.f102850b;
        C0195o.m902a("Dispatching AFMA event: ".concat(string2));
        mo48688h(sb2.toString());
    }
}
