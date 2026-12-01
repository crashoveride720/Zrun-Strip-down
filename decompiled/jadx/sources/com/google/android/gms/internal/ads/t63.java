package com.google.android.gms.internal.ads;

import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class t63 {

    /* JADX INFO: renamed from: a */
    public final Deque f56853a = new LinkedBlockingDeque();

    /* JADX INFO: renamed from: b */
    public final Callable f56854b;

    /* JADX INFO: renamed from: c */
    public final tf4 f56855c;

    public t63(Callable callable, tf4 tf4Var) {
        this.f56854b = callable;
        this.f56855c = tf4Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m56023a(int i10) {
        Deque deque = this.f56853a;
        int size = i10 - deque.size();
        for (int i11 = 0; i11 < size; i11++) {
            deque.add(this.f56855c.submit(this.f56854b));
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceFutureC16850n m56024b() {
        m56023a(1);
        return (InterfaceFutureC16850n) this.f56853a.poll();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m56025c(InterfaceFutureC16850n interfaceFutureC16850n) {
        this.f56853a.addFirst(interfaceFutureC16850n);
    }
}
