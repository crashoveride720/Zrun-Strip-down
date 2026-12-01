package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ml */
/* JADX INFO: loaded from: classes4.dex */
public final class C9232ml extends ThreadLocal {
    public C9232ml(AbstractC9270nl abstractC9270nl) {
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Object initialValue() {
        return ByteBuffer.allocate(32);
    }
}
