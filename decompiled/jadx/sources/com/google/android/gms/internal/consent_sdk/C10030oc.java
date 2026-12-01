package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.oc */
/* JADX INFO: loaded from: classes4.dex */
public final class C10030oc extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10030oc zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;
    private C10116si zzi;
    private C10116si zzj;
    private int zzk;

    static {
        C10030oc c10030oc = new C10030oc();
        zzb = c10030oc;
        AbstractC10233yf.m59479u(C10030oc.class, c10030oc);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005᠌\u0004\u00067\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C9950kc.f61888a, "zzh", C9970lc.f61914a, "zzi", "zzj", "zzk", C10010nc.f61977a, C9993mf.class});
        }
        if (i11 == 3) {
            return new C10030oc();
        }
        C10170vc c10170vc = null;
        if (i11 == 4) {
            return new C9990mc(c10170vc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
