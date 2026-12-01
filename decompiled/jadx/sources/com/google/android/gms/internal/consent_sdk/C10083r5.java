package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.r5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10083r5 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10083r5 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C10083r5 c10083r5 = new C10083r5();
        zzb = c10083r5;
        AbstractC10233yf.m59479u(C10083r5.class, c10083r5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", C10063q5.f62029a, "zzf", C10043p5.f62013a});
        }
        if (i11 == 3) {
            return new C10083r5();
        }
        C10103s5 c10103s5 = null;
        if (i11 == 4) {
            return new C10023o5(c10103s5);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
