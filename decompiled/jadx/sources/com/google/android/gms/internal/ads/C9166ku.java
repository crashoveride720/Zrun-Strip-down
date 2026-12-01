package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ku */
/* JADX INFO: loaded from: classes4.dex */
public final class C9166ku extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public final C8868ct f51615h;

    public C9166ku(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11, C8868ct c8868ct) {
        super(c9203lt, "GPSX0oVi73Ib8ecKWrSO3VUHY/Mu2TTTkcz/0tATF/nBEKf0stmuRgI/3NEubSXp", "0ZzYmiv0qxgWNUCiGggnRm3zxanwNQmqihAv5i6tqkg=", c9497to, i10, 94);
        this.f51615h = c8868ct;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        int iIntValue = ((Integer) this.f44744e.invoke(null, this.f51615h.m47928b())).intValue();
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            c9497to.m56264k0(EnumC9088ip.m50800a(iIntValue));
        }
    }
}
