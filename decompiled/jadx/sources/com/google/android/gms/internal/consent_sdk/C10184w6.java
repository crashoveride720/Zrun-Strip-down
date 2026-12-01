package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.w6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10184w6 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10184w6 zzb;
    private int zzd;
    private C10164v6 zze;

    static {
        C10184w6 c10184w6 = new C10184w6();
        zzb = c10184w6;
        AbstractC10233yf.m59479u(C10184w6.class, c10184w6);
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
            return new C10184w6();
        }
        C9803d7 c9803d7 = null;
        if (i11 == 4) {
            return new C10124t6(c9803d7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
