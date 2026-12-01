package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.pu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9354pu extends AbstractCallableC8834bv {
    public C9354pu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        super(c9203lt, "jEkShiaVCdbWK5K8KFjNS1GKPCqZ+IFEh2TRJcT/Iu2xFgvEe75qCwilibBDhYE9", "KKcbzxEcE2MWwd1xH2pvw3sTr922MugNg6p/ZAuVV8s=", c9497to, i10, 73);
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        try {
            this.f44743d.m56253Z(((Boolean) this.f44744e.invoke(null, this.f44740a.m52443b())).booleanValue() ? EnumC9015gq.ENUM_TRUE : EnumC9015gq.ENUM_FALSE);
        } catch (InvocationTargetException unused) {
            this.f44743d.m56253Z(EnumC9015gq.ENUM_FAILURE);
        }
    }
}
