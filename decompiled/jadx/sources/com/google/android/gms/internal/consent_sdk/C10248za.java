package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.za */
/* JADX INFO: loaded from: classes4.dex */
public final class C10248za extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10248za zzb;
    private int zzd;
    private C10228ya zze;
    private C10004n6 zzf;

    static {
        C10248za c10248za = new C10248za();
        zzb = c10248za;
        AbstractC10233yf.m59479u(C10248za.class, c10248za);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C10248za();
        }
        C9807db c9807db = null;
        if (i11 == 4) {
            return new C10188wa(c9807db);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
