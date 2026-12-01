package com.baidu.navisdk.module.dynamicui;

import com.baidu.navisdk.util.common.EnumC7268i;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5060d {
    /* JADX INFO: renamed from: a */
    public static String m23315a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (str2 == null) {
                return str;
            }
            JSONArray jSONArray = new JSONObject(str2).getJSONArray("cards");
            if (jSONArray != null) {
                jSONObject.put("cards", jSONArray);
            }
            return jSONObject.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
            if (!enumC7268i.m38117c()) {
                return null;
            }
            enumC7268i.m38116c("DynamUIDataFix", "fixData error, e = " + e10);
            return null;
        }
    }
}
