package com.google.android.gms.internal.ads;

import android.content.Context;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class pv3 extends sv3 {

    /* JADX INFO: renamed from: i */
    public static final Long f54665i = -1L;

    /* JADX INFO: renamed from: f */
    public final oq3 f54666f;

    /* JADX INFO: renamed from: g */
    public final Context f54667g;

    /* JADX INFO: renamed from: h */
    public final Map f54668h;

    public pv3(C9497to c9497to, ju3 ju3Var, oq3 oq3Var, Context context, Map map, a34 a34Var) {
        super("QC2inX2rVYlLyAvYmAXGTvbmRz6tw3/Dxo4VAeyxBtKEa41CBMsNZzZtM5Qczqdz", "65AIbr2mG+cwymkto1zLryK4Ep8XjueiX2SWmLe4Cqg=", c9497to, ju3Var, a34Var.m46005a(UMErrorCode.E_UM_BE_EMPTY_URL_PATH));
        this.f54666f = oq3Var;
        this.f54667g = context;
        this.f54668h = map;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        oq3 oq3Var = this.f54666f;
        Object[] objArr = (Object[]) method.invoke("", Integer.valueOf(oq3Var.ordinal()), this.f54667g, d64.m48096a(this.f54668h.get("up"), Boolean.TRUE));
        objArr.getClass();
        synchronized (c9497to) {
            try {
                if (oq3Var == oq3.QUERY) {
                    Object obj = objArr[0];
                    Long l10 = f54665i;
                    c9497to.m56223D0(((Long) d64.m48096a(obj, l10)).longValue());
                    c9497to.m56225E0(((Long) d64.m48096a(objArr[1], l10)).longValue());
                }
                c9497to.m56273t0(((Long) objArr[2]).longValue());
                c9497to.m56248T(((Long) objArr[3]).longValue());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
