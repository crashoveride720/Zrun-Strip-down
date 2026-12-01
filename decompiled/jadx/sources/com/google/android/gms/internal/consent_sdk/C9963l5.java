package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.l5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9963l5 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9963l5 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C9963l5 c9963l5 = new C9963l5();
        zzb = c9963l5;
        AbstractC10233yf.m59479u(C9963l5.class, c9963l5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", C9820e3.m58972a(), "zzf", C9862g3.m59052a()});
        }
        if (i11 == 3) {
            return new C9963l5();
        }
        C9943k5 c9943k5 = null;
        if (i11 == 4) {
            return new C9923j5(c9943k5);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
