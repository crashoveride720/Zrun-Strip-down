package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class qd4 {

    /* JADX INFO: renamed from: d */
    public static final qd4 f54919d = new qd4();

    /* JADX INFO: renamed from: a */
    public final Runnable f54920a;

    /* JADX INFO: renamed from: b */
    public final Executor f54921b;

    /* JADX INFO: renamed from: c */
    public qd4 f54922c;

    public qd4() {
        this.f54920a = null;
        this.f54921b = null;
    }

    public qd4(Runnable runnable, Executor executor) {
        this.f54920a = runnable;
        this.f54921b = executor;
    }
}
