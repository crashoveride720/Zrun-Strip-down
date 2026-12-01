package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class fv3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public static volatile Long f47754f;

    /* JADX INFO: renamed from: g */
    public static final Object f47755g = new Object();

    public fv3(C9497to c9497to, ju3 ju3Var, a34 a34Var) {
        super("LXIDgMfeh3+UOXhzmzLmwkJBUBGavR+AsKDT2XwHvEs1doOw2Z2p5cZZXp5LNMS5", "R2vl1McChzN/9BEn0vDdRqQYfltFnMCieXe/zKShTTE=", c9497to, ju3Var, a34Var.m46005a(117));
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        if (f47754f == null) {
            synchronized (f47755g) {
                try {
                    if (f47754f == null) {
                        Long l10 = (Long) method.invoke("", null);
                        if (l10 == null) {
                            throw null;
                        }
                        f47754f = l10;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        synchronized (c9497to) {
            try {
                if (f47754f != null) {
                    c9497to.m56279z0(f47754f.longValue());
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
