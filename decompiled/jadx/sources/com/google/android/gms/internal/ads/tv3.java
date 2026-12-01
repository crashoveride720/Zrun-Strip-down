package com.google.android.gms.internal.ads;

import com.umeng.commonsdk.statistics.UMErrorCode;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class tv3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final Map f57424f;

    /* JADX INFO: renamed from: g */
    public final oq3 f57425g;

    public tv3(C9497to c9497to, ju3 ju3Var, oq3 oq3Var, Map map, a34 a34Var) {
        super("0HpQ0gpbJST4ZNYwXPhTXeMjfSkRocBP5HfYRD8d4QYBJUIV4KBwbcsOrHSK7j7P", "LecovlaXlBWjYI3Nn3ZnbdZIgTmw6ukRhkZgN4vrXK0=", c9497to, ju3Var, a34Var.m46005a(UMErrorCode.E_UM_BE_ERROR_WORK_MODE));
        this.f57424f = map;
        this.f57425g = oq3Var;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        Long[] lArr = new Long[9];
        Arrays.fill((Object[]) lArr, (Object) (-1L));
        Map map = this.f57424f;
        lArr[0] = (Long) d64.m48096a((Long) map.get("tcq"), -1L);
        lArr[1] = (Long) d64.m48096a((Long) map.get("tpq"), -1L);
        lArr[2] = (Long) d64.m48096a((Long) map.get("tcv"), -1L);
        lArr[3] = (Long) d64.m48096a((Long) map.get("tpv"), -1L);
        lArr[4] = (Long) d64.m48096a((Long) map.get("tchv"), -1L);
        lArr[5] = (Long) d64.m48096a((Long) map.get("tphv"), -1L);
        lArr[6] = (Long) d64.m48096a((Long) map.get("tcc"), -1L);
        lArr[7] = (Long) d64.m48096a((Long) map.get("tpc"), -1L);
        lArr[8] = (Long) d64.m48096a((Long) map.get("tst"), -1L);
        for (int i10 = 0; i10 < 9; i10++) {
            if (lArr[i10] == null) {
                lArr[i10] = -1L;
            }
        }
        Long[] lArr2 = (Long[]) method.invoke("", lArr, Integer.valueOf(this.f57425g.ordinal()));
        lArr2.getClass();
        synchronized (c9497to) {
            c9497to.m56265l0(lArr2[0].longValue());
            c9497to.m56227F0(lArr2[1].longValue());
            c9497to.m56217A0(lArr2[2].longValue());
            c9497to.m56277x0(lArr2[3].longValue());
            c9497to.m56259f0(lArr2[4].longValue());
            c9497to.m56260g0(lArr2[5].longValue());
            c9497to.m56230H(lArr2[6].longValue());
            c9497to.m56232I(lArr2[7].longValue());
        }
    }
}
