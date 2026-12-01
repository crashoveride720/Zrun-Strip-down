package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.y5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10223y5 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10223y5 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private int zzh;

    static {
        C10223y5 c10223y5 = new C10223y5();
        zzb = c10223y5;
        AbstractC10233yf.m59479u(C10223y5.class, c10223y5);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m59461A(C10223y5 c10223y5, int i10) {
        c10223y5.zze = 1;
        c10223y5.zzd = 1 | c10223y5.zzd;
    }

    /* JADX INFO: renamed from: v */
    public static C10203x5 m59462v() {
        return (C10203x5) zzb.m59484k();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m59464x(C10223y5 c10223y5, int i10) {
        c10223y5.zzd |= 8;
        c10223y5.zzh = i10;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m59465y(C10223y5 c10223y5, String str) {
        str.getClass();
        c10223y5.zzd |= 4;
        c10223y5.zzg = str;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m59466z(C10223y5 c10223y5, String str) {
        str.getClass();
        c10223y5.zzd |= 2;
        c10223y5.zzf = str;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C10223y5();
        }
        C9802d6 c9802d6 = null;
        if (i11 == 4) {
            return new C10203x5(c9802d6);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
