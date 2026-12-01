package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.wc */
/* JADX INFO: loaded from: classes4.dex */
public final class C10190wc extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10190wc zzb;
    private int zzd;
    private C10110sc zze;
    private C10150uc zzf;
    private C10030oc zzg;
    private int zzh;

    static {
        C10190wc c10190wc = new C10190wc();
        zzb = c10190wc;
        AbstractC10233yf.m59479u(C10190wc.class, c10190wc);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001ဉ\u0001\u0002ဉ\u0002\u0003ဉ\u0000\u0005᠌\u0003", new Object[]{"zzd", "zzf", "zzg", "zze", "zzh", C9873ge.m59060a()});
        }
        if (i11 == 3) {
            return new C10190wc();
        }
        C10170vc c10170vc = null;
        if (i11 == 4) {
            return new C9930jc(c10170vc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
