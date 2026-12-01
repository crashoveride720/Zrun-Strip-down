package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.e6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9823e6 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9823e6 zzb;
    private int zzd;
    private C9739a6 zze;
    private C9781c6 zzg;
    private C10223y5 zzh;
    private C10163v5 zzi;
    private String zzf = "";
    private InterfaceC9812dg zzj = AbstractC10233yf.m59476p();

    static {
        C9823e6 c9823e6 = new C9823e6();
        zzb = c9823e6;
        AbstractC10233yf.m59479u(C9823e6.class, c9823e6);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m58973A(C9823e6 c9823e6, C10223y5 c10223y5) {
        c10223y5.getClass();
        c9823e6.zzh = c10223y5;
        c9823e6.zzd |= 8;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m58974B(C9823e6 c9823e6, C9739a6 c9739a6) {
        c9739a6.getClass();
        c9823e6.zze = c9739a6;
        c9823e6.zzd |= 1;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m58975C(C9823e6 c9823e6, C9781c6 c9781c6) {
        c9781c6.getClass();
        c9823e6.zzg = c9781c6;
        c9823e6.zzd |= 4;
    }

    /* JADX INFO: renamed from: v */
    public static C10183w5 m58976v() {
        return (C10183w5) zzb.m59484k();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m58978x(C9823e6 c9823e6, String str) {
        str.getClass();
        InterfaceC9812dg interfaceC9812dg = c9823e6.zzj;
        if (!interfaceC9812dg.zzc()) {
            int size = interfaceC9812dg.size();
            c9823e6.zzj = interfaceC9812dg.mo58956T0(size + size);
        }
        c9823e6.zzj.add(str);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m58979y(C9823e6 c9823e6, String str) {
        c9823e6.zzd |= 2;
        c9823e6.zzf = str;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m58980z(C9823e6 c9823e6, C10163v5 c10163v5) {
        c9823e6.zzi = c10163v5;
        c9823e6.zzd |= 16;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဉ\u0000\u0002ለ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006Ț", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C9823e6();
        }
        C9802d6 c9802d6 = null;
        if (i11 == 4) {
            return new C10183w5(c9802d6);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
