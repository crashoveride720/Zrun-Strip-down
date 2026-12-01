package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class zu3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final Context f61300f;

    public zu3(C9497to c9497to, ju3 ju3Var, Context context, a34 a34Var) {
        super("cvLOBQjS+NNcDN0BMHTMw2kgSh7D0xH8xQUNcjoEhafXaafm0kxkj1eABekgW7gS", "//iHdvX+jWtTSFmMTH29fLyV4n+m0b019C+AOebz3cw=", c9497to, ju3Var, a34Var.m46005a(115));
        this.f61300f = context;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = (Object[]) method.invoke("", this.f61300f);
        objArr.getClass();
        synchronized (c9497to) {
            try {
                c9497to.m56246R(((Integer) objArr[0]).intValue());
                c9497to.m56270q0(((Integer) objArr[1]).intValue());
                c9497to.m56271r0(((Integer) objArr[2]).intValue());
                c9497to.m56263j0(((Integer) objArr[3]).intValue());
                Boolean bool = (Boolean) objArr[4];
                if (bool == null) {
                    c9497to.m56228G(EnumC9015gq.ENUM_FAILURE);
                } else {
                    c9497to.m56228G(bool.booleanValue() ? EnumC9015gq.ENUM_TRUE : EnumC9015gq.ENUM_FALSE);
                }
                Boolean bool2 = (Boolean) objArr[5];
                if (bool2 == null) {
                    c9497to.m56226F(EnumC9015gq.ENUM_FAILURE);
                } else {
                    c9497to.m56226F(bool2.booleanValue() ? EnumC9015gq.ENUM_TRUE : EnumC9015gq.ENUM_FALSE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
