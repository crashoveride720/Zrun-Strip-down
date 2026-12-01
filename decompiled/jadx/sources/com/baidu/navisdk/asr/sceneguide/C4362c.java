package com.baidu.navisdk.asr.sceneguide;

import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.sceneguide.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4362c {

    /* JADX INFO: renamed from: b */
    private static C4362c f21371b;

    /* JADX INFO: renamed from: a */
    private HashMap<String, C4360a> f21372a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static C4362c m19395a() {
        if (f21371b == null) {
            f21371b = new C4362c();
        }
        return f21371b;
    }

    /* JADX INFO: renamed from: a */
    public void m19397a(String str, C4360a c4360a) {
        this.f21372a.put(str, c4360a);
    }

    /* JADX INFO: renamed from: a */
    public C4360a m19396a(String str) {
        return this.f21372a.get(str);
    }
}
