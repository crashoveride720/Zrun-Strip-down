package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9056hu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public final C9240mt f49485h;

    public C9056hu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11, C9240mt c9240mt) {
        super(c9203lt, "E/sg0vUYFi5Bw2LDcnUx8YELJ5gJbWpKSsyXBS4wtTA0vM6aRXc8TfjEIpMXOBOU", "C6Zx/ReDfes3xuOLYM/P73Od5EVB6nq/3rtPt/P4yDY=", c9497to, i10, 85);
        this.f49485h = c9240mt;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        Method method = this.f44744e;
        C9240mt c9240mt = this.f49485h;
        long[] jArr = (long[]) method.invoke(null, Long.valueOf(c9240mt.m53125f()), Long.valueOf(c9240mt.m53126g()), Long.valueOf(c9240mt.m53128i()), Long.valueOf(c9240mt.m53127h()));
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            c9497to.m56259f0(jArr[0]);
            c9497to.m56260g0(jArr[1]);
        }
    }
}
