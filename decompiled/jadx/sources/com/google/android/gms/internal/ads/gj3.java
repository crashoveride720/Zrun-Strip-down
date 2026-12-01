package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class gj3 {

    /* JADX INFO: renamed from: a */
    public final BlockingQueue f48381a;

    /* JADX INFO: renamed from: b */
    public final ThreadPoolExecutor f48382b;

    /* JADX INFO: renamed from: c */
    public final ArrayDeque f48383c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    public fj3 f48384d = null;

    public gj3() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f48381a = linkedBlockingQueue;
        this.f48382b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* JADX INFO: renamed from: a */
    public final void m49744a(fj3 fj3Var) {
        fj3Var.m49291b(this);
        this.f48383c.add(fj3Var);
        if (this.f48384d == null) {
            m49746c();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m49745b(fj3 fj3Var) {
        this.f48384d = null;
        m49746c();
    }

    /* JADX INFO: renamed from: c */
    public final void m49746c() {
        fj3 fj3Var = (fj3) this.f48383c.poll();
        this.f48384d = fj3Var;
        if (fj3Var != null) {
            fj3Var.executeOnExecutor(this.f48382b, new Object[0]);
        }
    }
}
