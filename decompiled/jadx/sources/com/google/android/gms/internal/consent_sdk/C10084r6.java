package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.r6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10084r6 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10084r6 zzb;

    static {
        C10084r6 c10084r6 = new C10084r6();
        zzb = c10084r6;
        AbstractC10233yf.m59479u(C10084r6.class, c10084r6);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        C9803d7 c9803d7 = null;
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C10084r6();
        }
        if (i11 == 4) {
            return new C10064q6(c9803d7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
