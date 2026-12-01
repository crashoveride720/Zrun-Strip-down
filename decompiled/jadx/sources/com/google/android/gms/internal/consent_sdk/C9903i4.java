package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.i4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9903i4 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9903i4 zzb;
    private int zzd;
    private C9863g4 zze;
    private C10028oa zzf;
    private int zzg;

    static {
        C9903i4 c9903i4 = new C9903i4();
        zzb = c9903i4;
        AbstractC10233yf.m59479u(C9903i4.class, c9903i4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0003᠌\u0002\u0004ဉ\u0001", new Object[]{"zzd", "zze", "zzg", C9906i7.f61850a, "zzf"});
        }
        if (i11 == 3) {
            return new C9903i4();
        }
        C9883h4 c9883h4 = null;
        if (i11 == 4) {
            return new C9779c4(c9883h4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
