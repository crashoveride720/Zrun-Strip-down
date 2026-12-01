package com.baidu.mapauto.auth.base;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.base.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3933b {

    /* JADX INFO: renamed from: a */
    public final String f19937a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f19938b;

    public AbstractC3933b(String str) {
        JSONObject jSONObject;
        this.f19937a = str;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        this.f19938b = jSONObject;
    }
}
