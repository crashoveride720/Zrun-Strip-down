package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class lg5 {

    /* JADX INFO: renamed from: a */
    public final Map f51982a = new HashMap();

    /* JADX INFO: renamed from: b */
    public Map f51983b;

    /* JADX INFO: renamed from: a */
    public final synchronized Map m52284a() {
        try {
            if (this.f51983b == null) {
                this.f51983b = Collections.unmodifiableMap(new HashMap(this.f51982a));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f51983b;
    }
}
