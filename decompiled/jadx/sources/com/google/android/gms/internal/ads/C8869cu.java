package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cu */
/* JADX INFO: loaded from: classes4.dex */
public final class C8869cu extends AbstractCallableC8834bv {
    public C8869cu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        super(c9203lt, "fUOZxUYRWSrmCYljRXALaL4mtJY2kforh1a9OtEVbPk4fsIvQVwzLFav+rB7f2tx", "fWNSdz1TkY6OkzXsM9q0GiRgZuxFRMq5z60cr8yn5EA=", c9497to, i10, 5);
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        C9497to c9497to = this.f44743d;
        c9497to.m56270q0(-1L);
        c9497to.m56271r0(-1L);
        int[] iArr = (int[]) this.f44744e.invoke(null, this.f44740a.m52443b());
        synchronized (c9497to) {
            try {
                c9497to.m56270q0(iArr[0]);
                c9497to.m56271r0(iArr[1]);
                int i10 = iArr[2];
                if (i10 != Integer.MIN_VALUE) {
                    c9497to.m56246R(i10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
