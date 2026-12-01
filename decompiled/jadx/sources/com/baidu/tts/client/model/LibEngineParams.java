package com.baidu.tts.client.model;

import com.baidu.tts.EnumC8088q2;
import com.baidu.tts.tools.JsonTool;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class LibEngineParams {

    /* JADX INFO: renamed from: a */
    public String f38599a;

    /* JADX INFO: renamed from: b */
    public String f38600b;

    /* JADX INFO: renamed from: c */
    public String[] f38601c;

    /* JADX INFO: renamed from: d */
    public String[] f38602d;

    /* JADX INFO: renamed from: e */
    public String[] f38603e;

    public LibEngineParams(String str) {
        this.f38599a = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f38600b = jSONObject.optString(EnumC8088q2.VERSION.m43021a());
            this.f38601c = JsonTool.getStringarray(jSONObject.optJSONArray(EnumC8088q2.DOMAIN.m43021a()));
            this.f38602d = JsonTool.getStringarray(jSONObject.optJSONArray(EnumC8088q2.LANGUAGE.m43021a()));
            this.f38603e = JsonTool.getStringarray(jSONObject.optJSONArray(EnumC8088q2.QUALITY.m43021a()));
        } catch (Exception unused) {
        }
    }

    public String[] getDomain() {
        return this.f38601c;
    }

    public JSONObject getJsonResult() {
        try {
            return new JSONObject(this.f38599a);
        } catch (JSONException unused) {
            return null;
        }
    }

    public String[] getLanguage() {
        return this.f38602d;
    }

    public String[] getQuality() {
        return this.f38603e;
    }

    public String getResult() {
        return this.f38599a;
    }

    public String getVersion() {
        return this.f38600b;
    }

    public void setDomain(String[] strArr) {
        this.f38601c = strArr;
    }

    public void setLanguage(String[] strArr) {
        this.f38602d = strArr;
    }

    public void setQuality(String[] strArr) {
        this.f38603e = strArr;
    }

    public void setVersion(String str) {
        this.f38600b = str;
    }
}
