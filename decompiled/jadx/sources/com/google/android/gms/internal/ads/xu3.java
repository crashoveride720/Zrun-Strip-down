package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class xu3 extends sv3 {
    public xu3(C9497to c9497to, ju3 ju3Var, a34 a34Var) {
        super("wZmsDxUwnWOYfEC6IybPugMC/+F8MJaGF4Dq7bWHWWfeEwGSZNHRv1ZpVdsal+NX", "S5hQu2fMXVVHeAr+s6ADiWuGqeaYSIiJFoJ3EF3pgvI=", c9497to, ju3Var, a34Var.m46005a(114));
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        synchronized (c9497to) {
            c9497to.m56255b0("E");
            c9497to.m56218B(0L);
            c9497to.m56256c0("D");
        }
        Object[] objArr = (Object[]) method.invoke("", null);
        objArr.getClass();
        synchronized (c9497to) {
            c9497to.m56255b0((String) objArr[0]);
            c9497to.m56218B(((Long) objArr[1]).longValue());
            c9497to.m56256c0((String) objArr[2]);
        }
    }
}
