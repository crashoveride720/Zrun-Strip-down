package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.a9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9742a9 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9742a9 zzb;
    private int zzd;
    private C10246z8 zze;

    static {
        C9742a9 c9742a9 = new C9742a9();
        zzb = c9742a9;
        AbstractC10233yf.m59479u(C9742a9.class, c9742a9);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C9742a9();
        }
        C9847f9 c9847f9 = null;
        if (i11 == 4) {
            return new C10206x8(c9847f9);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
