package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.x1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10199x1 {

    /* JADX INFO: renamed from: a */
    public static final Handler f62176a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public static final Executor f62177b = new ExecutorC10179w1("Google consent worker");

    /* JADX INFO: renamed from: a */
    public static void m59448a() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        C18248r0.m88772a("Method must be call on main thread.");
    }
}
