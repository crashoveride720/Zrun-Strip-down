package com.baidu.navisdk.framework.util;

import android.util.SparseArray;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.util.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4780a {

    /* JADX INFO: renamed from: a */
    private final SparseArray<Boolean> f22520a = new SparseArray<>();

    /* JADX INFO: renamed from: b */
    private final Object f22521b = new Object();

    public C4780a(boolean z10) {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m21504a(int i10) {
        Boolean bool = this.f22520a.get(i10, Boolean.FALSE);
        bool.getClass();
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m21505b(int i10) {
        this.f22520a.put(i10, Boolean.FALSE);
    }

    /* JADX INFO: renamed from: c */
    public final void m21506c(int i10) {
        this.f22520a.put(i10, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    public final void m21503a() {
        synchronized (this.f22521b) {
            this.f22520a.clear();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }
}
