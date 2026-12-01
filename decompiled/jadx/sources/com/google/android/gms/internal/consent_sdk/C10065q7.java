package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.q7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10065q7 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10065q7 zzb;

    static {
        C10065q7 c10065q7 = new C10065q7();
        zzb = c10065q7;
        AbstractC10233yf.m59479u(C10065q7.class, c10065q7);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        C10205x7 c10205x7 = null;
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C10065q7();
        }
        if (i11 == 4) {
            return new C10045p7(c10205x7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
