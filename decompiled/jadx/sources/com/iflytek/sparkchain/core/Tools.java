package com.iflytek.sparkchain.core;

import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p057b.p065d.C3573d;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vn.AbstractC19600a;

/* JADX INFO: loaded from: classes4.dex */
public class Tools {
    private ArrayList<AbstractC19600a> pluginList;

    public Tools(AbstractC19600a[] abstractC19600aArr) {
        ArrayList<AbstractC19600a> arrayList = new ArrayList<>();
        this.pluginList = arrayList;
        arrayList.addAll(Arrays.asList(abstractC19600aArr));
    }

    public Tools append(Tools tools) {
        this.pluginList.addAll(tools.getAllPlugin());
        return this;
    }

    public ArrayList<AbstractC19600a> getAllPlugin() {
        return this.pluginList;
    }

    public AbstractC19600a getPlugin(String str) {
        if (str != null && !str.isEmpty()) {
            for (AbstractC19600a abstractC19600a : this.pluginList) {
                if (str.equals(abstractC19600a.f98118a)) {
                    return abstractC19600a;
                }
            }
        }
        return null;
    }

    public String toString() {
        JSONArray jSONArray = new JSONArray();
        for (AbstractC19600a abstractC19600a : this.pluginList) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", abstractC19600a.f98118a == null ? "" : abstractC19600a.f98118a);
                jSONObject.put(MapParams.PanoramaKeys.DESC, abstractC19600a.f98119b == null ? "" : abstractC19600a.f98119b);
                jSONObject.put("prompt", "");
                jSONObject.put("isDirect", abstractC19600a.f98120c);
                jSONObject.put("platform", HttpConstants.OS_TYPE_VALUE);
                jSONArray.put(jSONObject);
            } catch (JSONException e10) {
                C3573d.m15456a(e10);
                return null;
            }
        }
        return jSONArray.toString();
    }

    public Tools append(AbstractC19600a abstractC19600a) {
        this.pluginList.add(abstractC19600a);
        return this;
    }

    public Tools append(AbstractC19600a[] abstractC19600aArr) {
        this.pluginList.addAll(Arrays.asList(abstractC19600aArr));
        return this;
    }

    public Tools() {
        this.pluginList = new ArrayList<>();
    }
}
