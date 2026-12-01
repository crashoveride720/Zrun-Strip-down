package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.p4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10042p4 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10042p4 zzb;
    private int zzd;
    private C10002n4 zze;
    private C10028oa zzf;
    private int zzg;

    static {
        C10042p4 c10042p4 = new C10042p4();
        zzb = c10042p4;
        AbstractC10233yf.m59479u(C10042p4.class, c10042p4);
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
            return new C10042p4();
        }
        C10022o4 c10022o4 = null;
        if (i11 == 4) {
            return new C9922j4(c10022o4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
