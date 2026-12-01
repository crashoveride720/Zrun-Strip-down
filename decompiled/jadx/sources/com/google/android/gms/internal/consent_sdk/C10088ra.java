package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ra */
/* JADX INFO: loaded from: classes4.dex */
public final class C10088ra extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10088ra zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        C10088ra c10088ra = new C10088ra();
        zzb = c10088ra;
        AbstractC10233yf.m59479u(C10088ra.class, c10088ra);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C10088ra();
        }
        C10108sa c10108sa = null;
        if (i11 == 4) {
            return new C10068qa(c10108sa);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
