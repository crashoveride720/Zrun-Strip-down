package com.baidu.navisdk.util.logic;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7367i {

    /* JADX INFO: renamed from: c */
    private static C7367i f35136c;

    /* JADX INFO: renamed from: a */
    private List<a> f35137a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b */
    private AtomicInteger f35138b = new AtomicInteger(0);

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.i$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m38719a(int i10, float[] fArr);
    }

    /* JADX INFO: renamed from: a */
    public void m38718a(int i10) {
        if (this.f35138b.get() < 1) {
            return;
        }
        for (a aVar : this.f35137a) {
            if (aVar != null) {
                aVar.m38719a(i10, null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7367i m38717a() {
        if (f35136c == null) {
            synchronized (C7367i.class) {
                try {
                    if (f35136c == null) {
                        f35136c = new C7367i();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35136c;
    }
}
