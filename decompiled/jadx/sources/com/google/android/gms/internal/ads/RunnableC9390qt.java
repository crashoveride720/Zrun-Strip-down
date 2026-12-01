package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qt */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9390qt implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC9464st f55153a;

    public RunnableC9390qt(ViewOnAttachStateChangeListenerC9464st viewOnAttachStateChangeListenerC9464st) {
        Objects.requireNonNull(viewOnAttachStateChangeListenerC9464st);
        this.f55153a = viewOnAttachStateChangeListenerC9464st;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f55153a.m55820d();
    }
}
