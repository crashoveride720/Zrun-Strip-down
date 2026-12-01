package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.nu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9279nu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public static volatile String f53521h;

    /* JADX INFO: renamed from: i */
    public static final Object f53522i = new Object();

    public C9279nu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        super(c9203lt, "2b0e/8kjL/JJaZQF+qskNLXwBtDvq9td5KivSMoLh+S5/XNjSHz7CAAxVtNPdCQT", "bgWvsXamVnI491RFt5WDaLbzxI4oxEjQdP0Cd+Kk7dY=", c9497to, i10, 1);
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        this.f44743d.m56255b0("E");
        if (f53521h == null) {
            synchronized (f53522i) {
                try {
                    if (f53521h == null) {
                        f53521h = (String) this.f44744e.invoke(null, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            c9497to.m56255b0(f53521h);
        }
    }
}
