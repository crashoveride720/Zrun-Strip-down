package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.i9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9908i9 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9908i9 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        C9908i9 c9908i9 = new C9908i9();
        zzb = c9908i9;
        AbstractC10233yf.m59479u(C9908i9.class, c9908i9);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C9908i9();
        }
        C9806da c9806da = null;
        if (i11 == 4) {
            return new C9888h9(c9806da);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
