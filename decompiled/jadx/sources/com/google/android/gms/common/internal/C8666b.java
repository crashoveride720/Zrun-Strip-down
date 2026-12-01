package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.C8624b;
import com.google.android.gms.common.api.C8631i;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8666b {
    /* JADX INFO: renamed from: a */
    public static C8624b m45687a(Status status) {
        return status.hasResolution() ? new C8631i(status) : new C8624b(status);
    }
}
