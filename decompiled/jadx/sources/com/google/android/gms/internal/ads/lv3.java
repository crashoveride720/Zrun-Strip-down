package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class lv3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final Context f52246f;

    public lv3(C9497to c9497to, ju3 ju3Var, Context context, a34 a34Var) {
        super("kp8zvMvDuQEKQNS9y60L+4ulOuSXv+Gk6pn9TnrpCuaFxVpyjSfXV6pt9nOPICn2", "djkiTpDogfg+tiYFCIXATRgDiw6fJVwJuIupmpwzg0M=", c9497to, ju3Var, a34Var.m46005a(119));
        this.f52246f = context;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = (Object[]) method.invoke("", this.f52246f);
        objArr.getClass();
        synchronized (c9497to) {
            c9497to.m56269p0(((Long) objArr[0]).longValue());
            c9497to.m56247S(((Long) objArr[1]).longValue());
        }
    }
}
