package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.w4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10182w4 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10182w4 zzb;
    private int zzd;
    private int zze;

    static {
        C10182w4 c10182w4 = new C10182w4();
        zzb = c10182w4;
        AbstractC10233yf.m59479u(C10182w4.class, c10182w4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C10142u4.f62133a});
        }
        if (i11 == 3) {
            return new C10182w4();
        }
        C10162v4 c10162v4 = null;
        if (i11 == 4) {
            return new C10122t4(c10162v4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
