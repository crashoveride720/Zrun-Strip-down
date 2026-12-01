package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.os.SystemClock;
import com.google.gson.JsonObject;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C12125t {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12123s f69134a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12123s f69135b;

    /* JADX INFO: renamed from: c */
    public long f69136c = -1;

    /* JADX INFO: renamed from: d */
    public long f69137d;

    public C12125t(InterfaceC12123s interfaceC12123s, InterfaceC12123s interfaceC12123s2) {
        this.f69134a = interfaceC12123s;
        this.f69135b = interfaceC12123s2;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66563a(JsonObject jsonObject) {
        long asLong = jsonObject.get("sampledAtElapsedMs").getAsLong();
        long asLong2 = jsonObject.get("serverTimeMs").getAsLong();
        long jMo1247a = this.f69135b.mo1247a();
        if (asLong2 <= 0 || asLong < 0 || jMo1247a < asLong || jMo1247a - asLong >= 120000) {
            throw new WaException(WaErrorCode.NOT_READY, "E_ANDROID_ADMISSION_CLOCK");
        }
        this.f69136c = asLong2;
        this.f69137d = asLong;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m66564b() {
        long j10;
        try {
            j10 = this.f69136c;
        } catch (Throwable th2) {
            throw th2;
        }
        return j10 < 0 ? this.f69134a.mo1247a() : j10 + Math.max(0L, this.f69135b.mo1247a() - this.f69137d);
    }

    /* JADX INFO: renamed from: a */
    public static long m66562a() {
        try {
            return SystemClock.elapsedRealtime();
        } catch (LinkageError | RuntimeException unused) {
            return System.nanoTime() / 1000000;
        }
    }
}
