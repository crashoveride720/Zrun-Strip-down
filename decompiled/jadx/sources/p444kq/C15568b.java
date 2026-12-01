package p444kq;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p316eq.C13448d;
import p767yp.C20930c;

/* JADX INFO: renamed from: kq.b */
/* JADX INFO: loaded from: classes6.dex */
public class C15568b {
    /* JADX INFO: renamed from: a */
    public static JsonObject m80008a(JsonObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        List<String> listM98096e = C20930c.m98096e();
        if (listM98096e.isEmpty()) {
            return jsonObject;
        }
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            if (!listM98096e.contains(key)) {
                jsonObject2.add(key, entry.getValue());
            }
        }
        return jsonObject2;
    }

    /* JADX INFO: renamed from: b */
    public static <T> List<T> m80009b(List<T> list) {
        JsonObject jsonObjectM80008a;
        if (list == null) {
            return null;
        }
        List<String> listM98096e = C20930c.m98096e();
        if (listM98096e.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (T t10 : list) {
            if (t10 instanceof C13448d) {
                if (!listM98096e.contains(((C13448d) t10).m71984a())) {
                    arrayList.add(t10);
                }
            } else if (t10 instanceof Map) {
                Map<?, ?> mapM80010c = m80010c((Map) t10);
                if (mapM80010c != null && mapM80010c.size() != 0) {
                    arrayList.add(t10);
                }
            } else if (!(t10 instanceof JsonObject) || ((jsonObjectM80008a = m80008a((JsonObject) t10)) != null && jsonObjectM80008a.size() != 0)) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static Map<?, ?> m80010c(Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        List<String> listM98096e = C20930c.m98096e();
        if (listM98096e.isEmpty()) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            String string = entry.getKey().toString();
            if (!listM98096e.contains(string)) {
                linkedHashMap.put(string, entry.getValue());
            }
        }
        return linkedHashMap;
    }
}
