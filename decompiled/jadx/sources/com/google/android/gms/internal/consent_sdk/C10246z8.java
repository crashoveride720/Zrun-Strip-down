package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.z8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10246z8 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10246z8 zzb;

    static {
        C10246z8 c10246z8 = new C10246z8();
        zzb = c10246z8;
        AbstractC10233yf.m59479u(C10246z8.class, c10246z8);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        C9847f9 c9847f9 = null;
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C10246z8();
        }
        if (i11 == 4) {
            return new C10226y8(c9847f9);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
