package com.baidu.navisdk.util.common;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7254b {

    /* JADX INFO: renamed from: b */
    private static C7254b f34675b;

    /* JADX INFO: renamed from: a */
    private int f34676a;

    private C7254b() {
        new ArrayList();
        this.f34676a = 0;
    }

    /* JADX INFO: renamed from: b */
    public static C7254b m37981b() {
        if (f34675b == null) {
            f34675b = new C7254b();
        }
        return f34675b;
    }

    /* JADX INFO: renamed from: a */
    public void m37983a(int i10) {
        this.f34676a = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m37982a() {
        return this.f34676a;
    }
}
