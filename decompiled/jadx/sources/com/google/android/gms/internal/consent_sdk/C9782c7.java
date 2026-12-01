package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.c7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9782c7 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9782c7 zzb;
    private int zzd;
    private int zze;

    static {
        C9782c7 c9782c7 = new C9782c7();
        zzb = c9782c7;
        AbstractC10233yf.m59479u(C9782c7.class, c9782c7);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002᠌\u0000", new Object[]{"zzd", "zze", C9761b7.f61657a});
        }
        if (i11 == 3) {
            return new C9782c7();
        }
        C9803d7 c9803d7 = null;
        if (i11 == 4) {
            return new C9740a7(c9803d7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
