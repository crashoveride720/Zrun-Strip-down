package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.u9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10147u9 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10147u9 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C10147u9 c10147u9 = new C10147u9();
        zzb = c10147u9;
        AbstractC10233yf.m59479u(C10147u9.class, c10147u9);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", C10127t9.f62123a, "zzf", C10087r9.f62041a});
        }
        if (i11 == 3) {
            return new C10147u9();
        }
        C9806da c9806da = null;
        if (i11 == 4) {
            return new C10107s9(c9806da);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
