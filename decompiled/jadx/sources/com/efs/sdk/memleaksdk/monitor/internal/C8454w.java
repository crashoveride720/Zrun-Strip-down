package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.w */
/* JADX INFO: loaded from: classes3.dex */
public class C8454w {

    /* JADX INFO: renamed from: a */
    public static final C8454w f41156a = new C8454w() { // from class: com.efs.sdk.memleaksdk.monitor.internal.w.1
        @Override // com.efs.sdk.memleaksdk.monitor.internal.C8454w
        /* JADX INFO: renamed from: a */
        public void mo44709a() throws IOException {
        }
    };

    /* JADX INFO: renamed from: b */
    private boolean f41157b;

    /* JADX INFO: renamed from: c */
    private long f41158c;

    /* JADX INFO: renamed from: a */
    public void mo44709a() throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.f41157b && this.f41158c - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
