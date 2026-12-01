package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.pd */
/* JADX INFO: loaded from: classes4.dex */
public final class C10051pd extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10051pd zzb;
    private int zzd;
    private C9971ld zze;
    private C9830ed zzf;
    private C10011nd zzg;

    static {
        C10051pd c10051pd = new C10051pd();
        zzb = c10051pd;
        AbstractC10233yf.m59479u(C10051pd.class, c10051pd);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C10051pd();
        }
        C10031od c10031od = null;
        if (i11 == 4) {
            return new C9788cd(c10031od);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
