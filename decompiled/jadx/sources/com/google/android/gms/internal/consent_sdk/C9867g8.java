package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.g8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9867g8 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9867g8 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private String zzh = "";
    private String zzi = "";
    private int zzj;
    private int zzk;
    private int zzl;

    static {
        C9867g8 c9867g8 = new C9867g8();
        zzb = c9867g8;
        AbstractC10233yf.m59479u(C9867g8.class, c9867g8);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\b\u0000\u0001\u0001\n\b\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဈ\u0003\u0004ဈ\u0004\u0005᠌\u0005\u0006င\u0002\t᠌\u0006\n᠌\u0007", new Object[]{"zzd", "zze", C9804d8.f61707a, "zzf", "zzh", "zzi", "zzj", C9762b8.f61658a, "zzg", "zzk", C9825e8.f61740a, "zzl", C9846f8.f61758a});
        }
        if (i11 == 3) {
            return new C9867g8();
        }
        C9887h8 c9887h8 = null;
        if (i11 == 4) {
            return new C9741a8(c9887h8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
