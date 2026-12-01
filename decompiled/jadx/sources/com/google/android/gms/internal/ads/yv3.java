package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class yv3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final DisplayMetrics f60518f;

    /* JADX INFO: renamed from: g */
    public final View f60519g;

    public yv3(C9497to c9497to, ju3 ju3Var, DisplayMetrics displayMetrics, View view, a34 a34Var) {
        super("v/A8hKoqflb8uQc/N8/cZr4I3bjbR2AHVOWoGsz3PlSJp85s+ljQhf9E1tYq+mhV", "HSv9AQAKi+xC3Vva/4/bEBGdao0CIwcQtGQZuJDap9c=", c9497to, ju3Var, a34Var.m46005a(124));
        this.f60518f = displayMetrics;
        this.f60519g = view;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        View view = this.f60519g;
        if (view == null) {
            return;
        }
        Object objInvoke = method.invoke("", this.f60518f, view);
        objInvoke.getClass();
        Long[] lArr = (Long[]) objInvoke;
        C9498tp c9498tpM56662f0 = C9535up.m56662f0();
        c9498tpM56662f0.m56312B(lArr[2].longValue());
        c9498tpM56662f0.m56313C(lArr[1].longValue());
        c9498tpM56662f0.m56314D(lArr[0].longValue());
        c9498tpM56662f0.m56311A(lArr[3].longValue());
        c9498tpM56662f0.m56315E(lArr[4].longValue());
        synchronized (c9497to) {
            c9497to.m56244P((C9535up) c9498tpM56662f0.m48133v());
        }
    }
}
