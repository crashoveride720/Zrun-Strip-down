package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class dg0 {

    /* JADX INFO: renamed from: a */
    public final List f45934a;

    /* JADX INFO: renamed from: b */
    public final String f45935b;

    /* JADX INFO: renamed from: c */
    public final String f45936c;

    public dg0(JSONObject jSONObject) throws JSONException {
        jSONObject.optString("id");
        JSONArray jSONArray = jSONObject.getJSONArray("adapters");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            arrayList.add(jSONArray.getString(i10));
        }
        this.f45934a = Collections.unmodifiableList(arrayList);
        jSONObject.optString("allocation_id", null);
        C19070s.m92432B();
        gg0.m49709a(jSONObject, "clickurl");
        C19070s.m92432B();
        gg0.m49709a(jSONObject, "imp_urls");
        C19070s.m92432B();
        gg0.m49709a(jSONObject, "downloaded_imp_urls");
        C19070s.m92432B();
        gg0.m49709a(jSONObject, "fill_urls");
        C19070s.m92432B();
        gg0.m49709a(jSONObject, "video_start_urls");
        C19070s.m92432B();
        gg0.m49709a(jSONObject, "video_complete_urls");
        C19070s.m92432B();
        gg0.m49709a(jSONObject, "video_reward_urls");
        jSONObject.optString("transaction_id");
        jSONObject.optString("valid_from_timestamp");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad");
        if (jSONObjectOptJSONObject != null) {
            C19070s.m92432B();
            gg0.m49709a(jSONObjectOptJSONObject, "manual_impression_urls");
        }
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.toString();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        this.f45935b = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.toString() : null;
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject2.optString("class_name");
        }
        jSONObject.optString("html_template", null);
        jSONObject.optString("ad_base_url", null);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("assets");
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject3.toString();
        }
        C19070s.m92432B();
        gg0.m49709a(jSONObject, "template_ids");
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("ad_loader_options");
        if (jSONObjectOptJSONObject4 != null) {
            jSONObjectOptJSONObject4.toString();
        }
        this.f45936c = jSONObject.optString("response_type", null);
        jSONObject.optLong("ad_network_timeout_millis", -1L);
    }
}
