package com.baidu.tts.client.model;

import com.baidu.tts.EnumC8088q2;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.JsonTool;
import com.baidu.tts.tools.StringTool;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Conditions {

    /* JADX INFO: renamed from: a */
    public Set<String> f38584a;

    /* JADX INFO: renamed from: b */
    public String f38585b;

    /* JADX INFO: renamed from: c */
    public Set<String> f38586c;

    /* JADX INFO: renamed from: d */
    public Set<String> f38587d;

    /* JADX INFO: renamed from: e */
    public Set<String> f38588e;

    /* JADX INFO: renamed from: f */
    public Set<String> f38589f;

    /* JADX INFO: renamed from: g */
    public Set<String> f38590g;

    public void appendDomain(String str) {
        if (StringTool.isEmpty(str)) {
            return;
        }
        if (this.f38589f == null) {
            this.f38589f = new HashSet();
        }
        this.f38589f.add(str);
    }

    public void appendGender(String str) {
        if (StringTool.isEmpty(str)) {
            return;
        }
        if (this.f38587d == null) {
            this.f38587d = new HashSet();
        }
        this.f38587d.add(str);
    }

    public void appendId(String str) {
        if (StringTool.isEmpty(str)) {
            return;
        }
        if (this.f38584a == null) {
            this.f38584a = new HashSet();
        }
        this.f38584a.add(str);
    }

    public void appendLanguage(String str) {
        if (StringTool.isEmpty(str)) {
            return;
        }
        if (this.f38586c == null) {
            this.f38586c = new HashSet();
        }
        this.f38586c.add(str);
    }

    public void appendQuality(String str) {
        if (StringTool.isEmpty(str)) {
            return;
        }
        if (this.f38590g == null) {
            this.f38590g = new HashSet();
        }
        this.f38590g.add(str);
    }

    public void appendSpeaker(String str) {
        if (StringTool.isEmpty(str)) {
            return;
        }
        if (this.f38588e == null) {
            this.f38588e = new HashSet();
        }
        this.f38588e.add(str);
    }

    public String[] getDomainArray() {
        return DataTool.fromSetToArray(this.f38589f);
    }

    public Set<String> getDomains() {
        return this.f38589f;
    }

    public String[] getGenderArray() {
        return DataTool.fromSetToArray(this.f38587d);
    }

    public JSONArray getGenderJA() {
        return JsonTool.fromSetToJson(this.f38587d);
    }

    public Set<String> getGenders() {
        return this.f38587d;
    }

    public JSONObject getJSONConditions() {
        JSONObject jSONObject = new JSONObject();
        try {
            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
            jSONObject.put("id", JsonTool.fromSetToJson(this.f38584a));
            jSONObject.put("version", this.f38585b);
            jSONObject.put(C11807bt.f67003N, JsonTool.fromSetToJson(this.f38586c));
            jSONObject.put("gender", JsonTool.fromSetToJson(this.f38587d));
            jSONObject.put(TtsStatsUploadBag.KEY_SPEAKER, JsonTool.fromSetToJson(this.f38588e));
            jSONObject.put("domain", JsonTool.fromSetToJson(this.f38589f));
            jSONObject.put("quality", JsonTool.fromSetToJson(this.f38590g));
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }

    public String[] getLanguageArray() {
        return DataTool.fromSetToArray(this.f38586c);
    }

    public Set<String> getLanguages() {
        return this.f38586c;
    }

    public Set<String> getModelIds() {
        return this.f38584a;
    }

    public String[] getModelIdsArray() {
        return DataTool.fromSetToArray(this.f38584a);
    }

    public String[] getQualityArray() {
        return DataTool.fromSetToArray(this.f38590g);
    }

    public Set<String> getQualitys() {
        return this.f38590g;
    }

    public String[] getSpeakerArray() {
        return DataTool.fromSetToArray(this.f38588e);
    }

    public JSONArray getSpeakerJA() {
        return JsonTool.fromSetToJson(this.f38588e);
    }

    public Set<String> getSpeakers() {
        return this.f38588e;
    }

    public String getVersion() {
        return this.f38585b;
    }

    public void setDomains(String[] strArr) {
        this.f38589f = DataTool.fromArrayToSet(strArr);
    }

    public void setGenders(Set<String> set) {
        this.f38587d = set;
    }

    public void setLanguages(String[] strArr) {
        this.f38586c = DataTool.fromArrayToSet(strArr);
    }

    public void setModelIds(Set<String> set) {
        this.f38584a = set;
    }

    public void setQualitys(String[] strArr) {
        this.f38590g = DataTool.fromArrayToSet(strArr);
    }

    public void setSpeakers(Set<String> set) {
        this.f38588e = set;
    }

    public void setVersion(String str) {
        this.f38585b = str;
    }

    public void setDomains(Set<String> set) {
        this.f38589f = set;
    }

    public void setLanguages(Set<String> set) {
        this.f38586c = set;
    }

    public void setQualitys(Set<String> set) {
        this.f38590g = set;
    }
}
