package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.du */
/* JADX INFO: loaded from: classes4.dex */
public final class C8906du extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public static volatile Long f46175h;

    /* JADX INFO: renamed from: i */
    public static final Object f46176i = new Object();

    public C8906du(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        super(c9203lt, "eyBYeoGjEgfxCFt0zBq150mjeuYBZZfRFjwfGjyxK5zsnU3NgxYxzLWRWzJttpW0", "PgfPBTz/xAC8BcaE7LzXUISk9rXlu5fG+DY0yfrGG7A=", c9497to, i10, 44);
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        if (f46175h == null) {
            synchronized (f46176i) {
                try {
                    if (f46175h == null) {
                        f46175h = (Long) this.f44744e.invoke(null, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            c9497to.m56218B(f46175h.longValue());
        }
    }
}
