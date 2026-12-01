package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class si1 {

    /* JADX INFO: renamed from: a */
    public static Executor f56454a;

    /* JADX INFO: renamed from: a */
    public static synchronized Executor m55700a() {
        try {
            if (f56454a == null) {
                f56454a = m93.m52686G("ExoPlayer:BackgroundExecutor");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f56454a;
    }
}
