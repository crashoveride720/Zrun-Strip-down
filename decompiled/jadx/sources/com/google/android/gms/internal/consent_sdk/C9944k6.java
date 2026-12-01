package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.k6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9944k6 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9944k6 zzb;

    static {
        C9944k6 c9944k6 = new C9944k6();
        zzb = c9944k6;
        AbstractC10233yf.m59479u(C9944k6.class, c9944k6);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        C9984m6 c9984m6 = null;
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C9944k6();
        }
        if (i11 == 4) {
            return new C9924j6(c9984m6);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
