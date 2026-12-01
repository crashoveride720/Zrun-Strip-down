package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.y6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10224y6 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10224y6 zzb;
    private int zzd;
    private int zze;
    private C10184w6 zzf;

    static {
        C10224y6 c10224y6 = new C10224y6();
        zzb = c10224y6;
        AbstractC10233yf.m59479u(C10224y6.class, c10224y6);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", C10204x6.f62181a, "zzf"});
        }
        if (i11 == 3) {
            return new C10224y6();
        }
        C9803d7 c9803d7 = null;
        if (i11 == 4) {
            return new C10104s6(c9803d7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
