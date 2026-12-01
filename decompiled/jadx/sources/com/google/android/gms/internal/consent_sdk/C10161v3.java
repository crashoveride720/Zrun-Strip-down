package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.v3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10161v3 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10161v3 zzb;

    static {
        C10161v3 c10161v3 = new C10161v3();
        zzb = c10161v3;
        AbstractC10233yf.m59479u(C10161v3.class, c10161v3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        C10241z3 c10241z3 = null;
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C10161v3();
        }
        if (i11 == 4) {
            return new C10141u3(c10241z3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
