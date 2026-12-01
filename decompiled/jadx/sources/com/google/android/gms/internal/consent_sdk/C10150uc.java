package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.uc */
/* JADX INFO: loaded from: classes4.dex */
public final class C10150uc extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10150uc zzb;
    private InterfaceC9791cg zzd = AbstractC10233yf.m59475o();

    static {
        C10150uc c10150uc = new C10150uc();
        zzb = c10150uc;
        AbstractC10233yf.m59479u(C10150uc.class, c10150uc);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001ࠬ", new Object[]{"zzd", C9950kc.f61888a});
        }
        if (i11 == 3) {
            return new C10150uc();
        }
        C10170vc c10170vc = null;
        if (i11 == 4) {
            return new C10130tc(c10170vc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
