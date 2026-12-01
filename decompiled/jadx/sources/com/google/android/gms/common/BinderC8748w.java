package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.common.w */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC8748w extends AbstractBinderC8747v {

    /* JADX INFO: renamed from: b */
    public final byte[] f42392b;

    public BinderC8748w(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f42392b = bArr;
    }

    @Override // com.google.android.gms.common.AbstractBinderC8747v
    /* JADX INFO: renamed from: z0 */
    public final byte[] mo45862z0() {
        return this.f42392b;
    }
}
