package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: renamed from: com.google.android.gms.auth.api.signin.internal.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8616a {

    /* JADX INFO: renamed from: b */
    @VisibleForTesting
    public static int f42187b = 31;

    /* JADX INFO: renamed from: a */
    public int f42188a = 1;

    /* JADX INFO: renamed from: a */
    public C8616a m45582a(Object obj) {
        this.f42188a = (f42187b * this.f42188a) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    /* JADX INFO: renamed from: b */
    public int m45583b() {
        return this.f42188a;
    }

    /* JADX INFO: renamed from: c */
    public final C8616a m45584c(boolean z10) {
        this.f42188a = (f42187b * this.f42188a) + (z10 ? 1 : 0);
        return this;
    }
}
