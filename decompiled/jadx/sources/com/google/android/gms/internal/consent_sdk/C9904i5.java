package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.i5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9904i5 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9904i5 zzb;
    private int zzd;
    private C9801d5 zze;
    private C9864g5 zzf;

    static {
        C9904i5 c9904i5 = new C9904i5();
        zzb = c9904i5;
        AbstractC10233yf.m59479u(C9904i5.class, c9904i5);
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
            return new C9904i5();
        }
        C9884h5 c9884h5 = null;
        if (i11 == 4) {
            return new C9738a5(c9884h5);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
