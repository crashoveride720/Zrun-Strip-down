package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.m7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9985m7 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9985m7 zzb;

    static {
        C9985m7 c9985m7 = new C9985m7();
        zzb = c9985m7;
        AbstractC10233yf.m59479u(C9985m7.class, c9985m7);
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
            return new C9985m7();
        }
        if (i11 == 4) {
            return new C9965l7(c10205x7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
