package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import p680vd.C19327a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.xt */
/* JADX INFO: loaded from: classes4.dex */
public final class C9651xt extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public final Activity f59877h;

    /* JADX INFO: renamed from: i */
    public final View f59878i;

    public C9651xt(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11, View view, Activity activity) {
        super(c9203lt, "QyYMDi1LgA5BLpFAKlMkwtyQ7ImSzOvajxXj984RYUAaZnlZhFCfUXIG8OVC2W7R", "1ge5AUvIi0iL/j5B0zvENe2mm1b5DmQtOieWYx8cLeo=", c9497to, i10, 62);
        this.f59878i = view;
        this.f59877h = activity;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        View view = this.f59878i;
        if (view == null) {
            return;
        }
        Boolean bool = (Boolean) C19327a0.m93451c().m58502d(b40.f43456G3);
        boolean zBooleanValue = bool.booleanValue();
        Object[] objArr = (Object[]) this.f44744e.invoke(null, view, this.f59877h, bool);
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            try {
                c9497to.m56250V(((Long) objArr[0]).longValue());
                c9497to.m56251X(((Long) objArr[1]).longValue());
                if (zBooleanValue) {
                    c9497to.m56252Y((String) objArr[2]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
