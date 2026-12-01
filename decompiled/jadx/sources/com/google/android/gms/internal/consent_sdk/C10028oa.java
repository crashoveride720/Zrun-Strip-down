package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.oa */
/* JADX INFO: loaded from: classes4.dex */
public final class C10028oa extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10028oa zzb;
    private int zzd;
    private int zze;
    private C9988ma zzf;
    private C9948ka zzg;

    static {
        C10028oa c10028oa = new C10028oa();
        zzb = c10028oa;
        AbstractC10233yf.m59479u(C10028oa.class, c10028oa);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", C9889ha.f61829a, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C10028oa();
        }
        C10008na c10008na = null;
        if (i11 == 4) {
            return new C9869ga(c10008na);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
