package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fu */
/* JADX INFO: loaded from: classes4.dex */
public final class C8981fu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public static volatile String f47741h;

    /* JADX INFO: renamed from: i */
    public static final Object f47742i = new Object();

    public C8981fu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        super(c9203lt, "Dsuuh9zFUNR9eujY9ForFH3HnvHSyJZ6IpD+mYwKs8+2A4HbkgDuy2K4/YuRYYuE", "Pl1vP1sFHPI7fmZyCJQA2haTl6Y/gtqwJVzNcK/duUw=", c9497to, i10, 82);
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        if (f47741h == null) {
            synchronized (f47742i) {
                try {
                    if (f47741h == null) {
                        f47741h = (String) this.f44744e.invoke(null, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            c9497to.m56256c0(f47741h);
        }
    }
}
