package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.lu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9204lu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public final C9239ms f52207h;

    /* JADX INFO: renamed from: i */
    public final long f52208i;

    /* JADX INFO: renamed from: j */
    public final long f52209j;

    public C9204lu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11, C9239ms c9239ms, long j10, long j11) {
        super(c9203lt, "doPNhtWFgjK86AYDqjLnkjmRU6pVmlnTYvKAFVlvd1J+haSnVQfplqwhHFumdMPj", "JZhG+MCqbcF5vZPXuiPwkxfhXvLZOSaUPhCvw50g47U=", c9497to, i10, 11);
        this.f52207h = c9239ms;
        this.f52208i = j10;
        this.f52209j = j11;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        C9239ms c9239ms = this.f52207h;
        if (c9239ms != null) {
            C9164ks c9164ks = new C9164ks((String) this.f44744e.invoke(null, c9239ms.m53097b(), Long.valueOf(this.f52208i), Long.valueOf(this.f52209j)));
            C9497to c9497to = this.f44743d;
            synchronized (c9497to) {
                try {
                    c9497to.m56272s0(c9164ks.f51581b.longValue());
                    if (c9164ks.f51582c.longValue() >= 0) {
                        c9497to.m56257d0(c9164ks.f51582c.longValue());
                    }
                    if (c9164ks.f51583d.longValue() >= 0) {
                        c9497to.m56258e0(c9164ks.f51583d.longValue());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
