package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class wq3 implements pq3 {

    /* JADX INFO: renamed from: a */
    public final int f59239a;

    /* JADX INFO: renamed from: b */
    public final byte[] f59240b;

    public wq3(int i10, byte[] bArr) {
        this.f59239a = i10;
        this.f59240b = bArr;
    }

    @Override // com.google.android.gms.internal.ads.pq3
    /* JADX INFO: renamed from: k */
    public final int mo54363k() {
        return this.f59239a;
    }

    @Override // com.google.android.gms.internal.ads.pq3
    /* JADX INFO: renamed from: p */
    public final String mo54364p() throws IOException {
        return new String(this.f59240b);
    }
}
