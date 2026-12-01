package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.d5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9801d5 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9801d5 zzb;
    private int zzd;
    private C9963l5 zze;
    private boolean zzf;

    static {
        C9801d5 c9801d5 = new C9801d5();
        zzb = c9801d5;
        AbstractC10233yf.m59479u(C9801d5.class, c9801d5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C9801d5();
        }
        C9884h5 c9884h5 = null;
        if (i11 == 4) {
            return new C9780c5(c9884h5);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
