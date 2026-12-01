package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.r7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10085r7 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10085r7 zzb;
    private int zzd;
    private C10065q7 zze;
    private C10004n6 zzf;

    static {
        C10085r7 c10085r7 = new C10085r7();
        zzb = c10085r7;
        AbstractC10233yf.m59479u(C10085r7.class, c10085r7);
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
            return new C10085r7();
        }
        C10205x7 c10205x7 = null;
        if (i11 == 4) {
            return new C10025o7(c10205x7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
