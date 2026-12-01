package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class qu3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final Activity f55170f;

    /* JADX INFO: renamed from: g */
    public final View f55171g;

    public qu3(C9497to c9497to, ju3 ju3Var, View view, Activity activity, a34 a34Var) {
        super("+SmdN/T+SJ12/2R6bMUr7VI7s72fTI6GlxddYMnYcTah9HUb6c8xGwTAeRr3Svpr", "4ulfbTBLXezZNDG60Q+yn+SWSNT5N/XNQ2Lpr21+nZ8=", c9497to, ju3Var, a34Var.m46005a(111));
        this.f55171g = view;
        this.f55170f = activity;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = (Object[]) method.invoke("", this.f55171g, this.f55170f);
        objArr.getClass();
        synchronized (c9497to) {
            c9497to.m56250V(((Long) objArr[0]).longValue());
            c9497to.m56251X(((Long) objArr[1]).longValue());
            c9497to.m56252Y((String) objArr[2]);
        }
    }
}
