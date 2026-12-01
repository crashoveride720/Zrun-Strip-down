package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class vq4 {

    /* JADX INFO: renamed from: b */
    public static final vq4 f58727b = new vq4();

    /* JADX INFO: renamed from: c */
    public static final uq4 f58728c = new uq4(null);

    /* JADX INFO: renamed from: a */
    public final AtomicReference f58729a = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public static vq4 m57141a() {
        return f58727b;
    }

    /* JADX INFO: renamed from: b */
    public final mq4 m57142b() {
        mq4 mq4Var = (mq4) this.f58729a.get();
        return mq4Var == null ? f58728c : mq4Var;
    }
}
