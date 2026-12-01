package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.p055ar.bean.DuMixRes;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.gp */
/* JADX INFO: loaded from: classes.dex */
public final class C3164gp {
    /* JADX INFO: renamed from: aX */
    public static DuMixRes m13888aX(String str) {
        Exception e10;
        DuMixRes duMixRes = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            DuMixRes duMixRes2 = new DuMixRes();
            try {
                if (jSONObject.has("arType")) {
                    duMixRes2.setArType(jSONObject.getInt("arType"));
                }
                if (jSONObject.has(DuMixRes.JSON_SUPPORT_FRONT_CAMERA)) {
                    duMixRes2.setSupportFrontCamera(jSONObject.getBoolean(DuMixRes.JSON_SUPPORT_FRONT_CAMERA));
                }
                if (jSONObject.has(DuMixRes.JSON_CONTAIN_MUSIC)) {
                    duMixRes2.setContainMusic(jSONObject.getBoolean(DuMixRes.JSON_CONTAIN_MUSIC));
                }
                return duMixRes2;
            } catch (Exception e11) {
                e10 = e11;
                duMixRes = duMixRes2;
                e10.printStackTrace();
                return duMixRes;
            }
        } catch (Exception e12) {
            e10 = e12;
        }
    }
}
