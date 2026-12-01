package com.baidu.tts.client.model;

import com.baidu.tts.EnumC8088q2;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.umeng.analytics.pro.C11807bt;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ModelInfo {

    /* JADX INFO: renamed from: a */
    public String f38614a;

    /* JADX INFO: renamed from: b */
    public String f38615b;

    /* JADX INFO: renamed from: c */
    public String f38616c;

    /* JADX INFO: renamed from: d */
    public String f38617d;

    /* JADX INFO: renamed from: e */
    public String f38618e;

    /* JADX INFO: renamed from: f */
    public String f38619f;

    /* JADX INFO: renamed from: g */
    public String f38620g;

    /* JADX INFO: renamed from: h */
    public String f38621h;

    /* JADX INFO: renamed from: i */
    public String f38622i;

    /* JADX INFO: renamed from: j */
    public String f38623j;

    /* JADX INFO: renamed from: k */
    public String f38624k;

    /* JADX INFO: renamed from: l */
    public String f38625l;

    /* JADX INFO: renamed from: m */
    public String f38626m;

    public String getDomain() {
        return this.f38621h;
    }

    public String getGender() {
        return this.f38619f;
    }

    public String getLanguage() {
        return this.f38618e;
    }

    public String getName() {
        return this.f38615b;
    }

    public String getQuality() {
        return this.f38622i;
    }

    public String getServerId() {
        return this.f38614a;
    }

    public String getSpeaker() {
        return this.f38620g;
    }

    public String getSpeechDataId() {
        return this.f38624k;
    }

    public String getSpeechExtDataId() {
        return this.f38625l;
    }

    public String getTacSubganSpeakerAttr() {
        return this.f38626m;
    }

    public String getTextDataId() {
        return this.f38623j;
    }

    public String getVersionMax() {
        return this.f38617d;
    }

    public String getVersionMin() {
        return this.f38616c;
    }

    public void parseJson(JSONObject jSONObject) {
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        this.f38614a = jSONObject.optString("id");
        this.f38615b = jSONObject.optString("name");
        this.f38616c = jSONObject.optString("version_min");
        this.f38617d = jSONObject.optString("version_max");
        this.f38618e = jSONObject.optString(C11807bt.f67003N);
        this.f38619f = jSONObject.optString("gender");
        this.f38620g = jSONObject.optString(TtsStatsUploadBag.KEY_SPEAKER);
        this.f38621h = jSONObject.optString("domain");
        this.f38622i = jSONObject.optString("quality");
        this.f38623j = jSONObject.optString("text_data_id");
        this.f38624k = jSONObject.optString("speech_data_id");
        this.f38625l = jSONObject.optString("speech_ext_data_id");
        this.f38626m = jSONObject.optString("tac_subgan_speaker_attr");
    }

    public void setDomain(String str) {
        this.f38621h = str;
    }

    public void setGender(String str) {
        this.f38619f = str;
    }

    public void setLanguage(String str) {
        this.f38618e = str;
    }

    public void setMap(Map<String, String> map) {
        if (map != null) {
            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
            this.f38614a = map.get("id");
            this.f38615b = map.get("name");
            this.f38616c = map.get("version_min");
            this.f38617d = map.get("version_max");
            this.f38618e = map.get(C11807bt.f67003N);
            this.f38619f = map.get("gender");
            this.f38620g = map.get(TtsStatsUploadBag.KEY_SPEAKER);
            this.f38621h = map.get("domain");
            this.f38622i = map.get("quality");
            this.f38623j = map.get("text_data_id");
            this.f38624k = map.get("speech_data_id");
            this.f38625l = map.get("speech_ext_data_id");
            this.f38626m = map.get("tac_subgan_speaker_attr");
        }
    }

    public void setName(String str) {
        this.f38615b = str;
    }

    public void setQuality(String str) {
        this.f38622i = str;
    }

    public void setServerId(String str) {
        this.f38614a = str;
    }

    public void setSpeaker(String str) {
        this.f38620g = str;
    }

    public void setSpeechDataId(String str) {
        this.f38624k = str;
    }

    public void setTextDataId(String str) {
        this.f38623j = str;
    }

    public void setVersionMax(String str) {
        this.f38617d = str;
    }

    public void setVersionMin(String str) {
        this.f38616c = str;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
            jSONObject.putOpt("id", this.f38614a);
            jSONObject.putOpt("name", this.f38615b);
            jSONObject.putOpt("version_min", this.f38616c);
            jSONObject.putOpt("version_max", this.f38617d);
            jSONObject.putOpt(C11807bt.f67003N, this.f38618e);
            jSONObject.putOpt("gender", this.f38619f);
            jSONObject.putOpt(TtsStatsUploadBag.KEY_SPEAKER, this.f38620g);
            jSONObject.putOpt("domain", this.f38621h);
            jSONObject.putOpt("quality", this.f38622i);
            jSONObject.putOpt("text_data_id", this.f38623j);
            jSONObject.putOpt("speech_data_id", this.f38624k);
            jSONObject.putOpt("speech_ext_data_id", this.f38625l);
            jSONObject.putOpt("tac_subgan_speaker_attr", this.f38626m);
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }
}
