package com.google.android.gms.internal.ads;

import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d94 extends a94 implements Queue {
    @Override // java.util.Queue
    public final Object element() {
        return mo48123r().element();
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        return mo48123r().offer(obj);
    }

    @Override // java.util.Queue
    public final Object peek() {
        return mo48123r().peek();
    }

    @Override // java.util.Queue
    public final Object poll() {
        return mo48123r().poll();
    }

    /* JADX INFO: renamed from: r */
    public abstract Queue mo48123r();

    @Override // java.util.Queue
    public final Object remove() {
        return mo48123r().remove();
    }
}
