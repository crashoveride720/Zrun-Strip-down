package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.Closeable;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.i */
/* JADX INFO: loaded from: classes3.dex */
public class C8440i {
    /* JADX INFO: renamed from: a */
    public static void m44652a(Closeable closeable) {
        try {
            closeable.close();
        } catch (Throwable unused) {
        }
    }
}
