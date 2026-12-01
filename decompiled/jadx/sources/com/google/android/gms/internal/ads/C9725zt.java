package com.google.android.gms.internal.ads;

import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zt */
/* JADX INFO: loaded from: classes4.dex */
public final class C9725zt extends AbstractCallableC8834bv {
    public C9725zt(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        super(c9203lt, "FyVzDtLpepPODM8rHCqlpJ7mRF4hOLizoQ7m+OELl5heeUSWM0ddA07DvIt274Yp", "Ze5bQm636R9gguAR8HfthID2Ye3jtW2CtZF5SdDl7G4=", c9497to, i10, 49);
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        C9497to c9497to = this.f44743d;
        c9497to.m56228G(EnumC9015gq.ENUM_FAILURE);
        try {
            c9497to.m56228G(((Boolean) this.f44744e.invoke(null, this.f44740a.m52443b())).booleanValue() ? EnumC9015gq.ENUM_TRUE : EnumC9015gq.ENUM_FALSE);
        } catch (InvocationTargetException e10) {
            if (!(e10.getTargetException() instanceof Settings.SettingNotFoundException)) {
                throw e10;
            }
        }
    }
}
