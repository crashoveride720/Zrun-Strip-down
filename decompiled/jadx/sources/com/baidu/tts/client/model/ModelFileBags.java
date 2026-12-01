package com.baidu.tts.client.model;

import android.content.Context;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.DataTool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ModelFileBags {

    /* JADX INFO: renamed from: a */
    public TtsError f38606a;

    /* JADX INFO: renamed from: b */
    public List<ModelFileInfo> f38607b;

    public void addFileInfo(ModelFileInfo modelFileInfo) {
        if (this.f38607b == null) {
            this.f38607b = new ArrayList();
        }
        this.f38607b.add(modelFileInfo);
    }

    public void generateAbsPath(Context context) {
        List<ModelFileInfo> list = this.f38607b;
        if (list != null) {
            Iterator<ModelFileInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().generateAbsPath(context);
            }
        }
    }

    public ModelFileInfo getModelFileInfo(int i10) {
        List<ModelFileInfo> list = this.f38607b;
        if (list != null) {
            return list.get(i10);
        }
        return null;
    }

    public List<ModelFileInfo> getModelFileInfos() {
        return this.f38607b;
    }

    public TtsError getTtsError() {
        return this.f38606a;
    }

    public String getUrl(int i10) {
        ModelFileInfo modelFileInfo = getModelFileInfo(i10);
        if (modelFileInfo != null) {
            return modelFileInfo.getUrl();
        }
        return null;
    }

    public boolean isEmpty() {
        return DataTool.isListEmpty(this.f38607b);
    }

    public void parseJson(JSONArray jSONArray) {
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            ModelFileInfo modelFileInfo = new ModelFileInfo();
            modelFileInfo.parseJson(jSONObjectOptJSONObject);
            addFileInfo(modelFileInfo);
        }
    }

    public void setList(List<Map<String, String>> list) {
        if (list == null || list.isEmpty()) {
            LoggerProxy.m42870d("ModelFileBags", "setList list is null or Empty");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map<String, String> map : list) {
            ModelFileInfo modelFileInfo = new ModelFileInfo();
            modelFileInfo.setMap(map);
            arrayList.add(modelFileInfo);
        }
        this.f38607b = arrayList;
    }

    public void setModelFileInfos(List<ModelFileInfo> list) {
        this.f38607b = list;
    }

    public void setTtsError(TtsError ttsError) {
        this.f38606a = ttsError;
    }

    public JSONArray toJson() {
        JSONArray jSONArray = new JSONArray();
        if (!isEmpty()) {
            Iterator<ModelFileInfo> it = this.f38607b.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
        }
        return jSONArray;
    }
}
