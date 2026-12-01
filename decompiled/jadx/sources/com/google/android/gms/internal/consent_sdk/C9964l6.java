package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.l6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9964l6 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9964l6 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        C9964l6 c9964l6 = new C9964l6();
        zzb = c9964l6;
        AbstractC10233yf.m59479u(C9964l6.class, c9964l6);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zze", "zzd", C9944k6.class, C9905i6.class});
        }
        if (i11 == 3) {
            return new C9964l6();
        }
        C9984m6 c9984m6 = null;
        if (i11 == 4) {
            return new C9865g6(c9984m6);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
