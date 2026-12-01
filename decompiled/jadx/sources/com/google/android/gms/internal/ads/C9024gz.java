package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gz */
/* JADX INFO: loaded from: classes4.dex */
public final class C9024gz extends qq0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9246mz f48887b;

    public C9024gz(C9246mz c9246mz) {
        Objects.requireNonNull(c9246mz);
        this.f48887b = c9246mz;
    }

    @Override // com.google.android.gms.internal.ads.qq0, java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        this.f48887b.m53199b();
        return super.cancel(z10);
    }
}
