package com.baidu.tts;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.tts.m1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8063m1 {

    /* JADX INFO: renamed from: a */
    public boolean f39012a = false;

    /* JADX INFO: renamed from: b */
    public Map<String, Integer> f39013b = new HashMap();

    /* JADX INFO: renamed from: a */
    public boolean m42994a() {
        Iterator<Integer> it = this.f39013b.values().iterator();
        while (it.hasNext()) {
            if (it.next().intValue() != 7) {
                return false;
            }
        }
        return true;
    }
}
