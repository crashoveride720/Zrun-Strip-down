package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.e9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9826e9 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9826e9 zzb;
    private int zzd;
    private C9784c9 zze;
    private C10166v8 zzf;

    static {
        C9826e9 c9826e9 = new C9826e9();
        zzb = c9826e9;
        AbstractC10233yf.m59479u(C9826e9.class, c9826e9);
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
            return new C9826e9();
        }
        C9847f9 c9847f9 = null;
        if (i11 == 4) {
            return new C10126t8(c9847f9);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
