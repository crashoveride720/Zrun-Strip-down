package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.t3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10121t3 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10121t3 zzb;
    private int zzd;
    private int zze;
    private C10081r3 zzf;

    static {
        C10121t3 c10121t3 = new C10121t3();
        zzb = c10121t3;
        AbstractC10233yf.m59479u(C10121t3.class, c10121t3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", C10101s3.f62055a, "zzf"});
        }
        if (i11 == 3) {
            return new C10121t3();
        }
        C10241z3 c10241z3 = null;
        if (i11 == 4) {
            return new C10001n3(c10241z3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
