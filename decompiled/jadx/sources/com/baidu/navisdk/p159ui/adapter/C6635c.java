package com.baidu.navisdk.p159ui.adapter;

import com.baidu.navisdk.model.datastruct.C4899e;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.adapter.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C6635c {

    /* JADX INFO: renamed from: a */
    public static final C6635c f31361a = new C6635c();

    private C6635c() {
    }

    /* JADX INFO: renamed from: a */
    public HashMap<String, C4899e> m33341a(HashMap<String, C4899e> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (map.get("interval_speed") == null) {
            map.put("interval_speed", new C4899e("interval_speed", 0.75f, 0.75f));
        }
        return map;
    }
}
