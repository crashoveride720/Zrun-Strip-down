package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.p055ar.filter.FilterNode;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.ek */
/* JADX INFO: loaded from: classes.dex */
class C3102ek {

    /* JADX INFO: renamed from: rv */
    private final String f14796rv = FilterNode.highlightFilter.getNodeName();

    /* JADX INFO: renamed from: rw */
    private boolean f14797rw;

    /* JADX INFO: renamed from: ay */
    public void m13659ay(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (new File(str + "/property_list.json").exists()) {
            try {
                JSONArray jSONArray = new JSONObject(C3271km.m14482cm(str + "/property_list.json")).getJSONArray("FilterList");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    if (this.f14796rv.equals(jSONObject.getString("FilterName"))) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("defaultUniformList");
                        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
                            if ("is_enable".equals(jSONObject2.getString("PropertyName"))) {
                                boolean z10 = true;
                                if (jSONObject2.getInt("PropertyValue") != 1) {
                                    z10 = false;
                                }
                                this.f14797rw = z10;
                                break;
                            }
                        }
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: dF */
    public String m13660dF() {
        String str = this.f14796rv;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: dG */
    public boolean m13661dG() {
        return this.f14797rw;
    }
}
