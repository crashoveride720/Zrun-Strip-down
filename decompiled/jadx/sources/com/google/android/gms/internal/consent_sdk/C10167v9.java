package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.v9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10167v9 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10167v9 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private boolean zzg;

    static {
        C10167v9 c10167v9 = new C10167v9();
        zzb = c10167v9;
        AbstractC10233yf.m59479u(C10167v9.class, c10167v9);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C10067q9.class, C10147u9.class});
        }
        if (i11 == 3) {
            return new C10167v9();
        }
        C9806da c9806da = null;
        if (i11 == 4) {
            return new C10027o9(c9806da);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
