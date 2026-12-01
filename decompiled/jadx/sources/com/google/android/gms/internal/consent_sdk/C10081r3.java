package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.r3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10081r3 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10081r3 zzb;
    private int zzd;
    private C10061q3 zze;
    private C10004n6 zzf;

    static {
        C10081r3 c10081r3 = new C10081r3();
        zzb = c10081r3;
        AbstractC10233yf.m59479u(C10081r3.class, c10081r3);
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
            return new C10081r3();
        }
        C10241z3 c10241z3 = null;
        if (i11 == 4) {
            return new C10021o3(c10241z3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
