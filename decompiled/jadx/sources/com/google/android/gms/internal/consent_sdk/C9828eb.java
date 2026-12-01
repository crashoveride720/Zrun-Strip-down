package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.eb */
/* JADX INFO: loaded from: classes4.dex */
public final class C9828eb extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9828eb zzb;
    private int zzd;
    private C9786cb zze;
    private C9921j3 zzf;
    private String zzg = "";

    static {
        C9828eb c9828eb = new C9828eb();
        zzb = c9828eb;
        AbstractC10233yf.m59479u(C9828eb.class, c9828eb);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0003\u0000\u0001\u0001\u0005\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0005ለ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C9828eb();
        }
        C9807db c9807db = null;
        if (i11 == 4) {
            return new C10148ua(c9807db);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
