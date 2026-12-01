package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.n6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10004n6 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10004n6 zzb;
    private int zzd;
    private C9964l6 zze;
    private long zzf;

    static {
        C10004n6 c10004n6 = new C10004n6();
        zzb = c10004n6;
        AbstractC10233yf.m59479u(C10004n6.class, c10004n6);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C10004n6();
        }
        C9984m6 c9984m6 = null;
        if (i11 == 4) {
            return new C9844f6(c9984m6);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
