package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.r8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10086r8 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10086r8 zzb;
    private int zzd;
    private C10046p8 zze;

    static {
        C10086r8 c10086r8 = new C10086r8();
        zzb = c10086r8;
        AbstractC10233yf.m59479u(C10086r8.class, c10086r8);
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
            return new C10086r8();
        }
        C10066q8 c10066q8 = null;
        if (i11 == 4) {
            return new C9926j8(c10066q8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
