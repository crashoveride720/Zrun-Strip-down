package com.google.android.gms.internal.ads;

import android.net.NetworkCapabilities;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class jv3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final Map f51004f;

    public jv3(C9497to c9497to, ju3 ju3Var, Map map, a34 a34Var) {
        super("JHPgrF/GJ+xfdFc5M0Va3VgcDOPprwjcv3t5xEePlXbcDZRjC1x7kZViVabklJhB", "PXMSyPL2PaN0Txfytv/w/tYKy/8JjWBBsH5AksHt7WE=", c9497to, ju3Var, a34Var.m46005a(118));
        this.f51004f = map;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        Map map = this.f51004f;
        Object[] objArr = (Object[]) method.invoke("", (NetworkCapabilities) map.get("ntc"), (Long) map.get("vs"), (Long) map.get("vf"));
        objArr.getClass();
        synchronized (c9497to) {
            try {
                c9497to.m56272s0(((Long) objArr[0]).longValue());
                long jLongValue = ((Long) objArr[1]).longValue();
                if (jLongValue >= 0) {
                    c9497to.m56257d0(jLongValue);
                }
                long jLongValue2 = ((Long) objArr[2]).longValue();
                if (jLongValue2 >= 0) {
                    c9497to.m56258e0(jLongValue2);
                }
                if (objArr.length > 3 && (obj = objArr[3]) != null) {
                    EnumC9015gq enumC9015gqM49834a = EnumC9015gq.m49834a(((Long) obj).intValue());
                    if (enumC9015gqM49834a == null) {
                        throw null;
                    }
                    c9497to.m56253Z(enumC9015gqM49834a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
