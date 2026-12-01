package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import no.InterfaceC16556a;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aq */
/* JADX INFO: loaded from: classes3.dex */
public final class C8364aq {

    /* JADX INFO: renamed from: a */
    private final Map<String, Object> f40560a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final <T> T m44226a(String str, InterfaceC16556a<? extends T> interfaceC16556a) {
        str.getClass();
        interfaceC16556a.getClass();
        Map<String, Object> map = this.f40560a;
        T t10 = (T) map.get(str);
        if (t10 != null) {
            return t10;
        }
        T tInvoke = interfaceC16556a.invoke();
        map.put(str, tInvoke);
        return tInvoke;
    }
}
