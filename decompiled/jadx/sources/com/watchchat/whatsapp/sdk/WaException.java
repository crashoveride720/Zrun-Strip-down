package com.watchchat.whatsapp.sdk;

import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class WaException extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final WaErrorCode f68856a;

    /* JADX INFO: renamed from: b */
    public final boolean f68857b;

    /* JADX INFO: renamed from: c */
    public final long f68858c;

    public WaException(WaErrorCode waErrorCode, String str, boolean z10, long j10, Throwable th2) {
        super(str, th2);
        if (waErrorCode == null) {
            C16412h0.m82600a("code is required");
            throw null;
        }
        if (j10 < 0) {
            C16412h0.m82600a("negative retryAfterMillis");
            throw null;
        }
        this.f68856a = waErrorCode;
        this.f68857b = z10;
        this.f68858c = j10;
    }

    public WaErrorCode code() {
        return this.f68856a;
    }

    public long retryAfterMillis() {
        return this.f68858c;
    }

    public boolean retryable() {
        return this.f68857b;
    }

    public WaException(WaErrorCode waErrorCode, String str) {
        this(waErrorCode, str, false, 0L, null);
    }
}
