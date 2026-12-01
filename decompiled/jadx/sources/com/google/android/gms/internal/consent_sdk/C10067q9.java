package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.q9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10067q9 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10067q9 zzb;
    private int zzd;
    private boolean zze;

    static {
        C10067q9 c10067q9 = new C10067q9();
        zzb = c10067q9;
        AbstractC10233yf.m59479u(C10067q9.class, c10067q9);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C10067q9();
        }
        C9806da c9806da = null;
        if (i11 == 4) {
            return new C10047p9(c9806da);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
