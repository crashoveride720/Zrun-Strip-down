package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class fg0 {

    /* JADX INFO: renamed from: a */
    public final List f47555a;

    public fg0(JSONObject jSONObject) throws JSONException {
        if (C0195o.m911j(2)) {
            C21183m1.m98902k("Mediation Response JSON: ".concat(String.valueOf(jSONObject.toString(2))));
        }
        JSONArray jSONArray = jSONObject.getJSONArray("ad_networks");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int i10 = -1;
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            try {
                dg0 dg0Var = new dg0(jSONArray.getJSONObject(i11));
                "banner".equalsIgnoreCase(dg0Var.f45936c);
                arrayList.add(dg0Var);
                if (i10 < 0) {
                    Iterator it = dg0Var.f45934a.iterator();
                    while (it.hasNext()) {
                        if (((String) it.next()).equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                            i10 = i11;
                            break;
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
        jSONArray.length();
        this.f47555a = Collections.unmodifiableList(arrayList);
        jSONObject.optString("qdata");
        jSONObject.optInt("fs_model_type", -1);
        jSONObject.optLong("timeout_ms", -1L);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.optLong("ad_network_timeout_millis", -1L);
            C19070s.m92432B();
            gg0.m49709a(jSONObjectOptJSONObject, "click_urls");
            C19070s.m92432B();
            gg0.m49709a(jSONObjectOptJSONObject, "imp_urls");
            C19070s.m92432B();
            gg0.m49709a(jSONObjectOptJSONObject, "downloaded_imp_urls");
            C19070s.m92432B();
            gg0.m49709a(jSONObjectOptJSONObject, "nofill_urls");
            C19070s.m92432B();
            gg0.m49709a(jSONObjectOptJSONObject, "remote_ping_urls");
            jSONObjectOptJSONObject.optBoolean("render_in_browser", false);
            jSONObjectOptJSONObject.optLong("refresh", -1L);
            zzcdf.zza(jSONObjectOptJSONObject.optJSONArray("rewards"));
            jSONObjectOptJSONObject.optBoolean("use_displayed_impression", false);
            jSONObjectOptJSONObject.optBoolean("allow_pub_rendered_attribution", false);
            jSONObjectOptJSONObject.optBoolean("allow_pub_owned_ad_view", false);
            jSONObjectOptJSONObject.optBoolean("allow_custom_click_gesture", false);
        }
    }
}
