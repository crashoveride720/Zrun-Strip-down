package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ms */
/* JADX INFO: loaded from: classes4.dex */
public final class C9239ms {

    /* JADX INFO: renamed from: a */
    public NetworkCapabilities f52812a;

    /* JADX INFO: renamed from: b */
    public ConnectivityManager.NetworkCallback f52813b;

    public C9239ms(ConnectivityManager connectivityManager) {
        if (connectivityManager != null) {
            C9202ls c9202ls = new C9202ls(this);
            this.f52813b = c9202ls;
            try {
                connectivityManager.registerDefaultNetworkCallback(c9202ls);
            } catch (RuntimeException unused) {
                synchronized (C9239ms.class) {
                    this.f52812a = null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C9239ms m53096a(Context context) {
        if (context != null) {
            return new C9239ms((ConnectivityManager) context.getSystemService("connectivity"));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final NetworkCapabilities m53097b() {
        return this.f52812a;
    }

    /* JADX INFO: renamed from: c */
    public final long m53098c() {
        synchronized (C9239ms.class) {
            try {
                NetworkCapabilities networkCapabilities = this.f52812a;
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(4)) {
                        return 2L;
                    }
                    if (this.f52812a.hasTransport(1)) {
                        return 1L;
                    }
                    if (this.f52812a.hasTransport(0)) {
                        return 0L;
                    }
                }
                return -1L;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m53099d(NetworkCapabilities networkCapabilities) {
        this.f52812a = networkCapabilities;
    }
}
