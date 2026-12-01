package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class dv5 {

    /* JADX INFO: renamed from: a */
    public final int f46226a;

    /* JADX INFO: renamed from: b */
    public final iy5 f46227b;

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f46228c;

    public dv5(CopyOnWriteArrayList copyOnWriteArrayList, int i10, iy5 iy5Var) {
        this.f46228c = copyOnWriteArrayList;
        this.f46226a = 0;
        this.f46227b = iy5Var;
    }

    /* JADX INFO: renamed from: a */
    public final dv5 m48396a(int i10, iy5 iy5Var) {
        return new dv5(this.f46228c, 0, iy5Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m48397b(Handler handler, ev5 ev5Var) {
        this.f46228c.add(new cv5(handler, ev5Var));
    }

    /* JADX INFO: renamed from: c */
    public final void m48398c(ev5 ev5Var) {
        CopyOnWriteArrayList<cv5> copyOnWriteArrayList = this.f46228c;
        for (cv5 cv5Var : copyOnWriteArrayList) {
            if (cv5Var.f45561a == ev5Var) {
                copyOnWriteArrayList.remove(cv5Var);
            }
        }
    }

    public dv5() {
        this(new CopyOnWriteArrayList(), 0, null);
    }
}
