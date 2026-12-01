package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.i8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9907i8 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9907i8 zzb;
    private int zzd;
    private C9867g8 zze;

    static {
        C9907i8 c9907i8 = new C9907i8();
        zzb = c9907i8;
        AbstractC10233yf.m59479u(C9907i8.class, c9907i8);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C9907i8();
        }
        C9887h8 c9887h8 = null;
        if (i11 == 4) {
            return new C10245z7(c9887h8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
