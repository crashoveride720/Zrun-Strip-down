package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.iy */
/* JADX INFO: loaded from: classes.dex */
public class C3229iy {

    /* JADX INFO: renamed from: zr */
    private static InterfaceC3141ft f15291zr;

    /* JADX INFO: renamed from: zs */
    private static final List<String> f15292zs = Arrays.asList(StatisticConstants.EVENT_FILTER_ADJUST, StatisticConstants.EVENT_FILTER_SWITCH, StatisticConstants.EVENT_BEAUTIFY_ADJUST);

    /* JADX INFO: renamed from: b */
    public static void m14224b(C3140fs c3140fs) {
        InterfaceC3141ft interfaceC3141ft = new InterfaceC3141ft() { // from class: com.baidu.ar.iy.1
            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: a */
            public void mo13283a(int i10, int i11, HashMap<String, Object> map) {
                if (i10 == 1801) {
                    C3229iy.m14227n(map);
                } else if (i10 == 1901) {
                    C3229iy.m14226m(map);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: q */
            public List<Integer> mo13284q() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(1801);
                arrayList.add(1901);
                return arrayList;
            }
        };
        f15291zr = interfaceC3141ft;
        c3140fs.m13746c(interfaceC3141ft);
    }

    /* JADX INFO: renamed from: c */
    public static void m14225c(C3140fs c3140fs) {
        InterfaceC3141ft interfaceC3141ft = f15291zr;
        if (interfaceC3141ft != null) {
            if (c3140fs != null) {
                c3140fs.m13747d(interfaceC3141ft);
            }
            f15291zr = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static void m14226m(HashMap<String, Object> map) {
        if (map != null && map.containsKey("event_name") && map.containsKey("event_id") && "statistic_lua_event".equals((String) map.get("event_name"))) {
            String str = (String) map.get("event_id");
            Object obj = map.get("event_map");
            if (obj == null || !(obj instanceof Map)) {
                StatisticApi.onEvent(str);
            } else {
                StatisticApi.onEvent(str, (Map<String, String>) obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static void m14227n(HashMap<String, Object> map) {
        if (map != null) {
            String str = (String) map.get("id");
            String str2 = (String) map.get("type");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            HashMap map2 = new HashMap();
            if (map.size() > 1) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        map2.put(entry.getKey(), entry.getValue().toString());
                    }
                }
                map2.remove("type");
                if (map2.containsKey("id")) {
                    map2.remove("id");
                    map2.put("event_param", str);
                }
            }
            if (f15292zs.contains(str2)) {
                StatisticApi.onEventDebounce(str2, 200L, map2);
            } else {
                StatisticApi.onEvent(str2, map2);
            }
        }
    }
}
