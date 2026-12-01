package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8678f {

    /* JADX INFO: renamed from: a */
    public static final Object f42317a = new Object();

    /* JADX INFO: renamed from: b */
    public static int f42318b = 9;

    /* JADX INFO: renamed from: c */
    public static C8721z0 f42319c = null;

    /* JADX INFO: renamed from: d */
    public static HandlerThread f42320d = null;

    /* JADX INFO: renamed from: e */
    public static Executor f42321e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f42322f = false;

    /* JADX INFO: renamed from: a */
    public static AbstractC8678f m45770a(Context context) {
        synchronized (f42317a) {
            try {
                if (f42319c == null) {
                    f42319c = new C8721z0(context.getApplicationContext(), f42322f ? m45771b().getLooper() : context.getMainLooper(), f42321e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42319c;
    }

    /* JADX INFO: renamed from: b */
    public static HandlerThread m45771b() {
        synchronized (f42317a) {
            try {
                HandlerThread handlerThread = f42320d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", f42318b);
                f42320d = handlerThread2;
                handlerThread2.start();
                return f42320d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract ConnectionResult mo45772c(C8715w0 c8715w0, ServiceConnection serviceConnection, String str, Executor executor);

    /* JADX INFO: renamed from: d */
    public final void m45773d(String str, String str2, int i10, ServiceConnection serviceConnection, String str3, boolean z10) {
        mo45774e(new C8715w0(str, str2, 4225, z10), serviceConnection, str3);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo45774e(C8715w0 c8715w0, ServiceConnection serviceConnection, String str);
}
