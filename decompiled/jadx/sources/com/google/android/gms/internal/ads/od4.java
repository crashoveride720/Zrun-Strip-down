package com.google.android.gms.internal.ads;

import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class od4<V> implements Runnable {

    /* JADX INFO: renamed from: a */
    public final td4<V> f53818a;

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n<? extends V> f53819b;

    public od4(td4 td4Var, InterfaceFutureC16850n interfaceFutureC16850n) {
        this.f53818a = td4Var;
        this.f53819b = interfaceFutureC16850n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f53818a.f44422a != this) {
            return;
        }
        if (be4.m46932f(this.f53818a, this, td4.m56098o(this.f53819b))) {
            td4.m56104y(this.f53818a, false);
        }
    }
}
