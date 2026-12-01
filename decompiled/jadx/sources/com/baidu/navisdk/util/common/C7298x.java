package com.baidu.navisdk.util.common;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.x */
/* JADX INFO: loaded from: classes3.dex */
public class C7298x {

    /* JADX INFO: renamed from: a */
    private static WeakReference<List<Object>> f34845a;

    /* JADX INFO: renamed from: a */
    public static void m38320a() {
    }

    /* JADX INFO: renamed from: a */
    public static void m38321a(Object obj) {
    }

    /* JADX INFO: renamed from: b */
    public static void m38322b() {
        WeakReference<List<Object>> weakReference = f34845a;
        if (weakReference != null) {
            weakReference.clear();
            f34845a = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38323b(Object obj) {
    }
}
