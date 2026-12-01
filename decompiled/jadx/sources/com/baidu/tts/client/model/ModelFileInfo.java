package com.baidu.tts.client.model;

import android.content.Context;
import com.baidu.tts.EnumC8088q2;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.ResourceTools;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ModelFileInfo {

    /* JADX INFO: renamed from: a */
    public String f38608a;

    /* JADX INFO: renamed from: b */
    public String f38609b;

    /* JADX INFO: renamed from: c */
    public String f38610c;

    /* JADX INFO: renamed from: d */
    public String f38611d;

    /* JADX INFO: renamed from: e */
    public String f38612e;

    /* JADX INFO: renamed from: f */
    public String f38613f;

    public void generateAbsPath(Context context) {
        this.f38612e = ResourceTools.getModelFileAbsName(context, this.f38611d);
    }

    public String getAbsPath() {
        return this.f38612e;
    }

    public String getLength() {
        return this.f38609b;
    }

    public String getMd5() {
        return this.f38610c;
    }

    public String getName() {
        return this.f38611d;
    }

    public String getServerid() {
        return this.f38608a;
    }

    public String getUrl() {
        return this.f38613f;
    }

    public void parseJson(JSONObject jSONObject) {
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        this.f38608a = jSONObject.optString("id");
        this.f38609b = jSONObject.optString("length");
        this.f38610c = jSONObject.optString("md5");
        this.f38611d = jSONObject.optString("name");
        this.f38613f = jSONObject.optString("url");
    }

    public void setAbsPath(String str) {
        this.f38612e = str;
    }

    public void setLength(String str) {
        this.f38609b = str;
    }

    public void setMap(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            LoggerProxy.m42870d("ModelFileInfo", "map is null or isEmpty");
            return;
        }
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        this.f38608a = map.get("id");
        this.f38609b = map.get("length");
        this.f38610c = map.get("md5");
        this.f38611d = map.get("name");
        this.f38612e = map.get("absPath");
    }

    public void setMd5(String str) {
        this.f38610c = str;
    }

    public void setName(String str) {
        this.f38611d = str;
    }

    public void setServerid(String str) {
        this.f38608a = str;
    }

    public void setUrl(String str) {
        this.f38613f = str;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
            jSONObject.putOpt("id", this.f38608a);
            jSONObject.putOpt("length", this.f38609b);
            jSONObject.putOpt("md5", this.f38610c);
            jSONObject.putOpt("name", this.f38611d);
            jSONObject.putOpt("absPath", this.f38612e);
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }
}
