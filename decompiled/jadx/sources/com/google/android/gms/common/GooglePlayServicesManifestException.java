package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: classes3.dex */
@KeepName
public class GooglePlayServicesManifestException extends IllegalStateException {

    /* JADX INFO: renamed from: a */
    public final int f42193a;

    public GooglePlayServicesManifestException(int i10, String str) {
        super(str);
        this.f42193a = i10;
    }
}
