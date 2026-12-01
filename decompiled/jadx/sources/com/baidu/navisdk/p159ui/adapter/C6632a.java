package com.baidu.navisdk.p159ui.adapter;

import com.baidu.navisdk.model.datastruct.C4899e;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.adapter.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6632a {

    /* JADX INFO: renamed from: a */
    public static final C6632a f31348a = new C6632a();

    private C6632a() {
    }

    /* JADX INFO: renamed from: a */
    public HashMap<String, C4899e> m33332a(HashMap<String, C4899e> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (map.get("new_energy") == null) {
            map.put("new_energy", new C4899e("new_energy", 1.4f, 1.4f));
        }
        if (map.get("parking") == null) {
            map.put("parking", new C4899e("parking", 1.4f, 1.4f));
        }
        if (map.get("high_way") == null) {
            map.put("high_way", new C4899e("high_way", 1.4f, 1.4f));
        }
        if (map.get("mini_map") == null) {
            map.put("mini_map", new C4899e("mini_map", 1.4f, 1.4f));
        }
        if (map.get("road_name") == null) {
            map.put("road_name", new C4899e("road_name", 1.3f, 1.3f));
        }
        return map;
    }
}
