package com.efs.sdk.memleaksdk.monitor.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.s */
/* JADX INFO: loaded from: classes3.dex */
final class C8450s {

    /* JADX INFO: renamed from: a */
    static C8449r f41152a;

    /* JADX INFO: renamed from: b */
    static long f41153b;

    private C8450s() {
    }

    /* JADX INFO: renamed from: a */
    public static void m44706a(C8449r c8449r) {
        if (c8449r.f41150f != null || c8449r.f41151g != null) {
            C18246q0.m88765a();
            return;
        }
        if (c8449r.f41148d) {
            return;
        }
        synchronized (C8450s.class) {
            try {
                long j10 = f41153b;
                if (j10 + PlaybackStateCompat.ACTION_PLAY_FROM_URI > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    return;
                }
                f41153b = j10 + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                c8449r.f41150f = f41152a;
                c8449r.f41147c = 0;
                c8449r.f41146b = 0;
                f41152a = c8449r;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8449r m44705a() {
        synchronized (C8450s.class) {
            try {
                C8449r c8449r = f41152a;
                if (c8449r != null) {
                    f41152a = c8449r.f41150f;
                    c8449r.f41150f = null;
                    f41153b -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                    return c8449r;
                }
                return new C8449r();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
