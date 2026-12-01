package com.baidu.tts.client.model;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.tools.DataTool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ModelBags {

    /* JADX INFO: renamed from: a */
    public TtsError f38604a;

    /* JADX INFO: renamed from: b */
    public List<ModelInfo> f38605b;

    public void addModelInfo(ModelInfo modelInfo) {
        if (this.f38605b == null) {
            this.f38605b = new ArrayList();
        }
        this.f38605b.add(modelInfo);
    }

    public List<ModelInfo> getModelInfos() {
        return this.f38605b;
    }

    public TtsError getTtsError() {
        return this.f38604a;
    }

    public boolean isEmpty() {
        return DataTool.isListEmpty(this.f38605b);
    }

    public void parseJson(JSONArray jSONArray) {
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            ModelInfo modelInfo = new ModelInfo();
            modelInfo.parseJson(jSONObjectOptJSONObject);
            addModelInfo(modelInfo);
        }
    }

    public void setList(List<Map<String, String>> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Map<String, String> map : list) {
                ModelInfo modelInfo = new ModelInfo();
                modelInfo.setMap(map);
                arrayList.add(modelInfo);
            }
            this.f38605b = arrayList;
        }
    }

    public void setModelInfos(List<ModelInfo> list) {
        this.f38605b = list;
    }

    public void setTtsError(TtsError ttsError) {
        this.f38604a = ttsError;
    }

    public JSONArray toJson() {
        JSONArray jSONArray = new JSONArray();
        if (!isEmpty()) {
            Iterator<ModelInfo> it = this.f38605b.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
        }
        return jSONArray;
    }
}
