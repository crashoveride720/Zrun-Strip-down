package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.eu */
/* JADX INFO: loaded from: classes4.dex */
public final class C8943eu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public final long f47130h;

    public C8943eu(C9203lt c9203lt, String str, String str2, C9497to c9497to, long j10, int i10, int i11) {
        super(c9203lt, "GN3pwajeSKC9vStuq8/7toSg5Hl8NuHCGYd/lap9KB2W9wK7JFaYvfpiW9ms3dza", "qP7oA5YZCnlM0GasGhjRykxMC65mV5SDJ64BQ3cUrQM=", c9497to, i10, 25);
        this.f47130h = j10;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        long jLongValue = ((Long) this.f44744e.invoke(null, null)).longValue();
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            try {
                c9497to.m56265l0(jLongValue);
                long j10 = this.f47130h;
                if (j10 != 0) {
                    c9497to.m56277x0(jLongValue - j10);
                    c9497to.m56217A0(j10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
