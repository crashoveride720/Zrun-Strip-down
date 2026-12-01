package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.xu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9652xu extends AbstractCallableC8834bv {
    public C9652xu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        super(c9203lt, "O8qfkV4xiwXPHiRd2hJ4MmfnNAmVkjY5RlomMTcyKvcjXsKUKdcw5SdTGzigSGvF", "Ho2oXpvwAH2wkTK/qQg7551UqKcxBHGQPl8v/EyXYgQ=", c9497to, i10, 48);
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        C9497to c9497to = this.f44743d;
        c9497to.m56226F(EnumC9015gq.ENUM_FAILURE);
        boolean zBooleanValue = ((Boolean) this.f44744e.invoke(null, this.f44740a.m52443b())).booleanValue();
        synchronized (c9497to) {
            try {
                if (zBooleanValue) {
                    c9497to.m56226F(EnumC9015gq.ENUM_TRUE);
                } else {
                    c9497to.m56226F(EnumC9015gq.ENUM_FALSE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
