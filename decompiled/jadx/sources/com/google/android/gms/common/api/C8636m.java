package com.google.android.gms.common.api;

import com.google.android.gms.common.Feature;

/* JADX INFO: renamed from: com.google.android.gms.common.api.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C8636m extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a */
    public final Feature f42240a;

    public C8636m(Feature feature) {
        this.f42240a = feature;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.f42240a));
    }
}
