package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.m4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9982m4 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9982m4 zzb;
    private int zzd;
    private boolean zze;

    static {
        C9982m4 c9982m4 = new C9982m4();
        zzb = c9982m4;
        AbstractC10233yf.m59479u(C9982m4.class, c9982m4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C9982m4();
        }
        C10022o4 c10022o4 = null;
        if (i11 == 4) {
            return new C9962l4(c10022o4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
