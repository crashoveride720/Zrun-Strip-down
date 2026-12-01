package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class wh5 extends oh5 {
    static {
        th5.m56149a(Collections.EMPTY_MAP);
    }

    public /* synthetic */ wh5(Map map, uh5 uh5Var) {
        super(map);
    }

    /* JADX INFO: renamed from: b */
    public static vh5 m57412b(int i10) {
        return new vh5(i10, null);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Map mo45900p() {
        LinkedHashMap linkedHashMapM54282c = ph5.m54282c(m53886a().size());
        for (Map.Entry entry : m53886a().entrySet()) {
            linkedHashMapM54282c.put(entry.getKey(), ((bi5) entry.getValue()).mo45900p());
        }
        return Collections.unmodifiableMap(linkedHashMapM54282c);
    }
}
