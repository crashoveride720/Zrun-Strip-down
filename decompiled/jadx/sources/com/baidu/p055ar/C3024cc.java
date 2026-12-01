package com.baidu.p055ar;

import com.baidu.p055ar.baidumap.bean.NavigationRes;
import com.baidu.p055ar.baidumap.bean.VpasResource;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.cc */
/* JADX INFO: loaded from: classes.dex */
public class C3024cc {
    /* JADX INFO: renamed from: P */
    public static List<NavigationRes> m13322P(String str) {
        JSONArray jSONArray = new JSONArray(str);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = (JSONObject) jSONArray.get(i10);
            NavigationRes navigationRes = new NavigationRes();
            if (jSONObject.has("arkey")) {
                navigationRes.setArkey(jSONObject.getString("arkey"));
            }
            if (jSONObject.has("url")) {
                navigationRes.setUrl(jSONObject.getString("url"));
            }
            if (jSONObject.has("version")) {
                navigationRes.setVersion(jSONObject.getString("version"));
            }
            arrayList.add(navigationRes);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Q */
    public static ArrayList<HashMap<String, Object>> m13323Q(String str) {
        ArrayList<HashMap<String, Object>> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i10);
                HashMap<String, Object> map = new HashMap<>();
                map.put("arkey", jSONObject.getString("arkey"));
                JSONObject jSONObject2 = jSONObject.getJSONObject("anchor");
                HashMap map2 = new HashMap();
                map2.put("position", jSONObject2.getString("position"));
                map2.put("scale", jSONObject2.getString("scale"));
                map2.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, jSONObject2.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION));
                map.put("anchor", map2);
                HashMap map3 = new HashMap();
                JSONObject jSONObject3 = jSONObject.getJSONObject("config");
                map3.put("preload_distance", jSONObject3.getString("preload_distance"));
                map3.put("load_distance", jSONObject3.getString("load_distance"));
                map.put("config", map3);
                arrayList.add(map);
            }
            return arrayList;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: R */
    public static VpasResource m13324R(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
        JSONObject jSONObject2 = jSONObject.getJSONObject("navigation_resource");
        VpasResource vpasResource = new VpasResource();
        if (jSONObject2 != null) {
            NavigationRes navigationRes = new NavigationRes();
            if (jSONObject2.has("arkey")) {
                navigationRes.setArkey(jSONObject2.getString("arkey"));
            }
            if (jSONObject2.has("url")) {
                navigationRes.setUrl(jSONObject2.getString("url"));
            }
            if (jSONObject2.has("version")) {
                navigationRes.setVersion(jSONObject2.getString("version"));
            }
            if (jSONObject.has("navigation_contents")) {
                navigationRes.setNavigationContents(m13323Q(jSONObject.getString("navigation_contents")));
            }
            vpasResource.setNavigationRes(navigationRes);
        }
        return vpasResource;
    }
}
