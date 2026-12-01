package com.baidu.p055ar;

import com.baidu.p055ar.bean.FunctionType;
import com.baidu.p055ar.content.ARResourceInfo;
import com.baidu.p055ar.ihttp.HttpException;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.ct */
/* JADX INFO: loaded from: classes.dex */
class C3042ct {
    /* JADX INFO: renamed from: X */
    public static ARResourceInfo m13371X(String str) throws JSONException, HttpException {
        JSONObject jSONObject = new JSONObject(str);
        int iOptInt = jSONObject.optInt("err_code");
        if (iOptInt != 0) {
            throw new HttpException(iOptInt, jSONObject.optString("err_msg", "query case fail"));
        }
        ARResourceInfo aRResourceInfo = new ARResourceInfo();
        if (jSONObject.has("ret")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("ret");
            aRResourceInfo.arKey = jSONObject2.optString("ar_key", "");
            aRResourceInfo.resourceUrl = jSONObject2.optString("ar_resource");
            aRResourceInfo.redirectUrl = jSONObject2.optString("redirect_url");
            aRResourceInfo.versionCode = jSONObject2.optString("version_code");
            aRResourceInfo.acId = jSONObject2.optString("ac_id");
            aRResourceInfo.thumbnailUrl = jSONObject2.optString("image_url");
            if (jSONObject2.has("ar_type")) {
                aRResourceInfo.arType = Integer.parseInt(jSONObject2.getString("ar_type"));
            }
            aRResourceInfo.zipMd5 = jSONObject2.optString("md5");
            aRResourceInfo.hardwareSatisfied = jSONObject2.optBoolean("hardware_satisfied", true);
            if (jSONObject2.has("refused")) {
                aRResourceInfo.refused = Integer.parseInt(jSONObject2.getString("refused")) == 1;
            }
            if (jSONObject2.has("ar_resource_urls")) {
                JSONArray jSONArray = jSONObject2.getJSONArray("ar_resource_urls");
                String[] strArr = new String[jSONArray.length()];
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    strArr[i10] = jSONArray.getString(i10);
                }
                aRResourceInfo.multiResourceUrl = strArr;
            }
            aRResourceInfo.showAudioDialog = jSONObject2.optBoolean("show_audio_dialog", false);
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("power");
            if (jSONArrayOptJSONArray != null) {
                HashMap map = new HashMap();
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(FunctionType.getValueOf(next), Boolean.valueOf(jSONObjectOptJSONObject.getBoolean(next)));
                        }
                    }
                }
                aRResourceInfo.features = map;
            }
        }
        return aRResourceInfo;
    }
}
