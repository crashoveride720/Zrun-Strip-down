package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ma */
/* JADX INFO: loaded from: classes4.dex */
public final class C9988ma extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9988ma zzb;
    private int zzd;
    private Object zzf;
    private int zze = 0;
    private String zzg = "";
    private String zzh = "";

    static {
        C9988ma c9988ma = new C9988ma();
        zzb = c9988ma;
        AbstractC10233yf.m59479u(C9988ma.class, c9988ma);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003;\u0000\u0004;\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C9988ma();
        }
        C10008na c10008na = null;
        if (i11 == 4) {
            return new C9968la(c10008na);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
