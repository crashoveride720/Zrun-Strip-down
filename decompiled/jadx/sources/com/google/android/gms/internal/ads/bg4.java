package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class bg4 {
    /* JADX INFO: renamed from: a */
    public static void m46970a(Throwable th2) {
        if (th2 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m46971b(Throwable th2) {
        if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
            throw ((Error) th2);
        }
    }
}
