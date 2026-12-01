package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.v5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10163v5 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10163v5 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C10163v5 c10163v5 = new C10163v5();
        zzb = c10163v5;
        AbstractC10233yf.m59479u(C10163v5.class, c10163v5);
    }

    /* JADX INFO: renamed from: v */
    public static C10143u5 m59394v() {
        return (C10143u5) zzb.m59484k();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m59396x(C10163v5 c10163v5, String str) {
        str.getClass();
        c10163v5.zzd |= 1;
        c10163v5.zze = str;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m59397y(C10163v5 c10163v5, String str) {
        str.getClass();
        c10163v5.zzd |= 2;
        c10163v5.zzf = str;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C10163v5();
        }
        C9802d6 c9802d6 = null;
        if (i11 == 4) {
            return new C10143u5(c9802d6);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
