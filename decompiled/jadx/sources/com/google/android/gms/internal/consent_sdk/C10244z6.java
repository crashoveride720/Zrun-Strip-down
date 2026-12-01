package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.z6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10244z6 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10244z6 zzb;
    private int zzd;
    private C10224y6 zze;
    private C10084r6 zzf;

    static {
        C10244z6 c10244z6 = new C10244z6();
        zzb = c10244z6;
        AbstractC10233yf.m59479u(C10244z6.class, c10244z6);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C10244z6();
        }
        C9803d7 c9803d7 = null;
        if (i11 == 4) {
            return new C10044p6(c9803d7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
