package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.tx */
/* JADX INFO: loaded from: classes4.dex */
public final class C9506tx implements Comparator {
    public C9506tx(C9580vx c9580vx) {
        Objects.requireNonNull(c9580vx);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C9692yx c9692yx = (C9692yx) obj;
        C9692yx c9692yx2 = (C9692yx) obj2;
        int i10 = c9692yx.f60592c - c9692yx2.f60592c;
        return i10 != 0 ? i10 : Long.compare(c9692yx.f60590a, c9692yx2.f60590a);
    }
}
