package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ou5 {

    /* JADX INFO: renamed from: a */
    public static final w94 f54073a;

    static {
        f54073a = Build.VERSION.SDK_INT < 32 ? w94.m57303u(12, 252, 6396, 4) : w94.m57305w(12, 252, 6396, 4, 3145980, 82172, 737532, 9126140, 33904892, 202070268, 744444, 67108860, 743676, 3152124, 88316, 81980, 205215996, 3890172);
    }

    /* JADX INFO: renamed from: a */
    public static int m54019a(qq5 qq5Var) {
        int iM54020b = m54020b(qq5Var.m54803e());
        if (iM54020b != 0) {
            return iM54020b;
        }
        int iM54020b2 = m54020b(qq5Var.m54802d());
        if (iM54020b2 != 0) {
            return iM54020b2;
        }
        return 12;
    }

    /* JADX INFO: renamed from: b */
    public static int m54020b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            if (f54073a.contains(num)) {
                return iIntValue;
            }
        }
        return 0;
    }
}
