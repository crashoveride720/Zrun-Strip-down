package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ya */
/* JADX INFO: loaded from: classes4.dex */
public final class C10228ya extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10228ya zzb;

    static {
        C10228ya c10228ya = new C10228ya();
        zzb = c10228ya;
        AbstractC10233yf.m59479u(C10228ya.class, c10228ya);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        C9807db c9807db = null;
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C10228ya();
        }
        if (i11 == 4) {
            return new C10208xa(c9807db);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
