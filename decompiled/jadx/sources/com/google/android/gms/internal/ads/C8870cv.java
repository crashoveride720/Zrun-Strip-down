package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cv */
/* JADX INFO: loaded from: classes4.dex */
public final class C8870cv {

    /* JADX INFO: renamed from: a */
    public final Map f45551a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final AtomicReference m47954a(String str) {
        AtomicReference atomicReference;
        synchronized (this) {
            try {
                Map map = this.f45551a;
                if (!map.containsKey(str)) {
                    map.put(str, new AtomicReference());
                }
                atomicReference = (AtomicReference) map.get(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return atomicReference;
    }
}
