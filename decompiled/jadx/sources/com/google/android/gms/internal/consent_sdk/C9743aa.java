package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.aa */
/* JADX INFO: loaded from: classes4.dex */
public final class C9743aa extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9743aa zzb;
    private InterfaceC9791cg zzd = AbstractC10233yf.m59475o();

    static {
        C9743aa c9743aa = new C9743aa();
        zzb = c9743aa;
        AbstractC10233yf.m59479u(C9743aa.class, c9743aa);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001ࠬ", new Object[]{"zzd", C10247z9.f62199a});
        }
        if (i11 == 3) {
            return new C9743aa();
        }
        C9806da c9806da = null;
        if (i11 == 4) {
            return new C10227y9(c9806da);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
