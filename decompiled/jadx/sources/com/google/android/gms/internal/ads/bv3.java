package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class bv3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final np3 f44753f;

    public bv3(C9497to c9497to, ju3 ju3Var, np3 np3Var, a34 a34Var) {
        super("ArAxZLR2ClYTRfrFtS5JWp8P4plPN4/dY7owCYt/AAsuWgW1cXT8x9EzMBASywXs", "3DBHKWVTYL/MWwYC53wcKZpqFt/vGpwyZfirM9Xf3v8=", c9497to, ju3Var, a34Var.m46005a(116));
        this.f44753f = np3Var;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = (Object[]) method.invoke("", this.f44753f.m53544B0());
        objArr.getClass();
        synchronized (c9497to) {
            c9497to.m56268o0((String) objArr[0]);
            c9497to.m56261h0((String) objArr[1]);
        }
    }
}
