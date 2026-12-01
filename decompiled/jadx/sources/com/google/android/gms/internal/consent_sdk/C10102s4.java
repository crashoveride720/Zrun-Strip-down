package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.s4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10102s4 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10102s4 zzb;
    private int zzd;
    private C10242z4 zze;
    private C10182w4 zzf;

    static {
        C10102s4 c10102s4 = new C10102s4();
        zzb = c10102s4;
        AbstractC10233yf.m59479u(C10102s4.class, c10102s4);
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
            return new C10102s4();
        }
        C10082r4 c10082r4 = null;
        if (i11 == 4) {
            return new C10062q4(c10082r4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
