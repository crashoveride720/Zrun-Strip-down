package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9577vu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public static volatile Long f58758h;

    /* JADX INFO: renamed from: i */
    public static final Object f58759i = new Object();

    public C9577vu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        super(c9203lt, "a1bl2YBsMX8ZEuh7Sv9mAYHDtkJKMbhmkeCE0yHazhDqHtE6BFZ+lcW5byAL/cKe", "lj7uKl20Z39le8FFlGLjX0UxKMr0Ru+oOKgfaN7408I=", c9497to, i10, 33);
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        if (f58758h == null) {
            synchronized (f58759i) {
                try {
                    if (f58758h == null) {
                        f58758h = (Long) this.f44744e.invoke(null, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            c9497to.m56227F0(f58758h.longValue());
        }
    }
}
