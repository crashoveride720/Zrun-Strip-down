package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.n4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10002n4 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10002n4 zzb;
    private int zzd;
    private C9982m4 zze;
    private C9963l5 zzf;

    static {
        C10002n4 c10002n4 = new C10002n4();
        zzb = c10002n4;
        AbstractC10233yf.m59479u(C10002n4.class, c10002n4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C10002n4();
        }
        C10022o4 c10022o4 = null;
        if (i11 == 4) {
            return new C9942k4(c10022o4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
