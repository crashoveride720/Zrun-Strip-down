package com.efs.sdk.base.core.util.concurrent;

import android.os.HandlerThread;

/* JADX INFO: renamed from: com.efs.sdk.base.core.util.concurrent.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8318a {

    /* JADX INFO: renamed from: a */
    public static HandlerThread f40248a;

    static {
        HandlerThread handlerThread = new HandlerThread("efs-base", 10);
        f40248a = handlerThread;
        handlerThread.start();
    }
}
