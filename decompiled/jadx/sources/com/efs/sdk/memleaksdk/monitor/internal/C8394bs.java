package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bs */
/* JADX INFO: loaded from: classes3.dex */
public final class C8394bs {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap<String, String> f40857a;

    /* JADX INFO: renamed from: a */
    public final String m44422a(String str, String str2) {
        str.getClass();
        str2.getClass();
        String str3 = this.f40857a.get(str + '.' + str2);
        return str3 != null ? str3 : str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m44421a(String str) {
        str.getClass();
        String str2 = this.f40857a.get(str);
        return str2 != null ? str2 : str;
    }
}
