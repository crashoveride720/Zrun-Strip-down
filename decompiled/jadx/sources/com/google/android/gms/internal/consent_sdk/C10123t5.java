package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.t5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10123t5 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10123t5 zzb;
    private int zzd;
    private int zze;
    private C10083r5 zzf;

    static {
        C10123t5 c10123t5 = new C10123t5();
        zzb = c10123t5;
        AbstractC10233yf.m59479u(C10123t5.class, c10123t5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002᠌\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", C10003n5.f61973a, "zzf"});
        }
        if (i11 == 3) {
            return new C10123t5();
        }
        C10103s5 c10103s5 = null;
        if (i11 == 4) {
            return new C9983m5(c10103s5);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
