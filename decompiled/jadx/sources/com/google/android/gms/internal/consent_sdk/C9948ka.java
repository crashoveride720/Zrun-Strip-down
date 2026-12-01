package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ka */
/* JADX INFO: loaded from: classes4.dex */
public final class C9948ka extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9948ka zzb;
    private int zzd;
    private C10194wg zzh = C10194wg.m59440a();
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        C9948ka c9948ka = new C9948ka();
        zzb = c9948ka;
        AbstractC10233yf.m59479u(C9948ka.class, c9948ka);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u00042", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", C9928ja.f61867a});
        }
        if (i11 == 3) {
            return new C9948ka();
        }
        C10008na c10008na = null;
        if (i11 == 4) {
            return new C9909ia(c10008na);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
