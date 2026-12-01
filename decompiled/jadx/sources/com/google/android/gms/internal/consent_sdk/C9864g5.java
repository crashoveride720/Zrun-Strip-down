package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.g5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9864g5 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9864g5 zzb;
    private int zzd;
    private int zze;

    static {
        C9864g5 c9864g5 = new C9864g5();
        zzb = c9864g5;
        AbstractC10233yf.m59479u(C9864g5.class, c9864g5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C9843f5.f61757a});
        }
        if (i11 == 3) {
            return new C9864g5();
        }
        C9884h5 c9884h5 = null;
        if (i11 == 4) {
            return new C9822e5(c9884h5);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
