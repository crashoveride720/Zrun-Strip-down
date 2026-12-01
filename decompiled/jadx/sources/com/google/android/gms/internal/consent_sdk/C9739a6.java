package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.a6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9739a6 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9739a6 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        C9739a6 c9739a6 = new C9739a6();
        zzb = c9739a6;
        AbstractC10233yf.m59479u(C9739a6.class, c9739a6);
    }

    /* JADX INFO: renamed from: v */
    public static C10243z5 m58864v() {
        return (C10243z5) zzb.m59484k();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m58866x(C9739a6 c9739a6, String str) {
        c9739a6.zzd |= 2;
        c9739a6.zzf = str;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m58867y(C9739a6 c9739a6, long j10) {
        c9739a6.zzd |= 4;
        c9739a6.zzg = j10;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m58868z(C9739a6 c9739a6, int i10) {
        c9739a6.zze = i10 - 2;
        c9739a6.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C9739a6();
        }
        C9802d6 c9802d6 = null;
        if (i11 == 4) {
            return new C10243z5(c9802d6);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
