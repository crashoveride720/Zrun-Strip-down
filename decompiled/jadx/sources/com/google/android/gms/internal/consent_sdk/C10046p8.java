package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.p8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10046p8 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10046p8 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        C10046p8 c10046p8 = new C10046p8();
        zzb = c10046p8;
        AbstractC10233yf.m59479u(C10046p8.class, c10046p8);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0007᠌\u0005", new Object[]{"zzd", "zze", C10006n8.f61975a, "zzf", "zzg", "zzh", C10026o8.f61982a, "zzi", C9986m8.f61933a, "zzj", C9966l8.f61913a});
        }
        if (i11 == 3) {
            return new C10046p8();
        }
        C10066q8 c10066q8 = null;
        if (i11 == 4) {
            return new C9946k8(c10066q8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
