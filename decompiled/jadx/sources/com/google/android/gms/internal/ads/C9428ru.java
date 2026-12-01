package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ru */
/* JADX INFO: loaded from: classes4.dex */
public final class C9428ru extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public final boolean f55811h;

    public C9428ru(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        super(c9203lt, "+itqyWABhjkXWCrP+LwEc7+wh38E9mu5dWERZiHrTPoJ6fPCVtHVwfYISIenqwzi", "LLeJbxD3ywwWaUj9EY4DZz0z20ls4UWdNUANUE/kGMo=", c9497to, i10, 61);
        this.f55811h = c9203lt.m52451j();
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        long jLongValue = ((Long) this.f44744e.invoke(null, this.f44740a.m52443b(), Boolean.valueOf(this.f55811h))).longValue();
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            c9497to.m56248T(jLongValue);
        }
    }
}
