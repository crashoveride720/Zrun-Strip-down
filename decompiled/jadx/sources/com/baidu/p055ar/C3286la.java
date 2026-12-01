package com.baidu.p055ar;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.la */
/* JADX INFO: loaded from: classes.dex */
public class C3286la {
    /* JADX INFO: renamed from: cs */
    public static C3287lb m14570cs(String str) {
        File file = new File(str, "targets.json");
        if (!file.exists()) {
            return null;
        }
        try {
            return m14571o(new JSONObject(C3271km.m14487h(file)).optJSONObject("slam_model"));
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private static C3287lb m14571o(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C3287lb c3287lb = new C3287lb();
        try {
            if (jSONObject.has("id")) {
                c3287lb.setId(jSONObject.getString("id"));
            }
            if (jSONObject.has("place_type")) {
                c3287lb.m14572X(jSONObject.getInt("place_type"));
            }
            if (jSONObject.has("position")) {
                c3287lb.m14576ct(jSONObject.getString("position"));
            }
            if (jSONObject.has("distance")) {
                c3287lb.m14573Y(jSONObject.getInt("distance"));
            }
            if (jSONObject.has("pitch_angle")) {
                c3287lb.m14574Z(jSONObject.getInt("pitch_angle"));
            }
            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                c3287lb.m14577cu(jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION));
            }
            if (jSONObject.has("immediately_place_model")) {
                boolean z10 = true;
                if (jSONObject.getInt("immediately_place_model") != 1) {
                    z10 = false;
                }
                c3287lb.m14575ag(z10);
            }
            return c3287lb;
        } catch (Exception e10) {
            e10.printStackTrace();
            return c3287lb;
        }
    }
}
