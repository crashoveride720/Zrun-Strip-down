package com.baidu.platform.comapi.walknavi.p186g.p187i.p190g;

import com.baidu.platform.comapi.walknavi.p186g.p187i.p188e.C7722b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.g.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7724a {
    /* JADX INFO: renamed from: a */
    public static C7722b m41346a(JSONObject jSONObject) {
        C7722b c7722b = new C7722b();
        try {
            if (jSONObject.has("err_code")) {
                c7722b.m41326a(jSONObject.getInt("err_code"));
            }
            if (jSONObject.has("err_msg")) {
                c7722b.m41335c(jSONObject.getString("err_msg"));
            }
            if (jSONObject.has("ret")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("ret");
                if (jSONObject2.has("ar_key")) {
                    c7722b.m41337d(jSONObject2.getString("ar_key"));
                }
                if (jSONObject2.has("ar_resource")) {
                    c7722b.m41341f(jSONObject2.getString("ar_resource"));
                }
                if (jSONObject2.has("ar_resource_urls")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("ar_resource_urls");
                    String[] strArr = new String[jSONArray.length()];
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        strArr[i10] = jSONArray.getString(i10);
                    }
                    c7722b.m41329a(strArr);
                }
                if (jSONObject2.has("redirect_url")) {
                    c7722b.m41339e(jSONObject2.getString("redirect_url"));
                }
                if (jSONObject2.has("version_code")) {
                    c7722b.m41342g(jSONObject2.getString("version_code"));
                }
                if (jSONObject2.has("ar_type")) {
                    c7722b.m41331b(Integer.parseInt(jSONObject2.getString("ar_type")));
                }
                if (jSONObject2.has("md5")) {
                    c7722b.m41344h(jSONObject2.getString("md5"));
                }
                if (jSONObject2.has("hardware_satisfied")) {
                    c7722b.m41328a(jSONObject2.getBoolean("hardware_satisfied"));
                }
                if (jSONObject2.has("ac_id")) {
                    c7722b.m41327a(jSONObject2.getString("ac_id"));
                }
                if (jSONObject2.has("refused")) {
                    if (Integer.parseInt(jSONObject2.getString("refused")) == 1) {
                        c7722b.m41333b(true);
                    } else {
                        c7722b.m41333b(false);
                    }
                }
                c7722b.m41332b(jSONObject2.optString("ar_code_url"));
            }
        } catch (Exception unused) {
        }
        return c7722b;
    }
}
