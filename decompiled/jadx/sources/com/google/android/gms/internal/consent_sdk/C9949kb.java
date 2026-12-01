package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.kb */
/* JADX INFO: loaded from: classes4.dex */
public final class C9949kb extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9949kb zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private InterfaceC9791cg zzi = AbstractC10233yf.m59475o();
    private String zzj = "";
    private C9910ib zzk;

    static {
        C9949kb c9949kb = new C9949kb();
        zzb = c9949kb;
        AbstractC10233yf.m59479u(C9949kb.class, c9949kb);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001င\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005ࠬ\u0006ဉ\u0005\u0007ለ\u0004", new Object[]{"zzd", "zze", "zzf", C9747ae.m58872a(), "zzg", C9831ee.m58986a(), "zzh", C9789ce.m58936a(), "zzi", C10231yd.m59471a(), "zzk", "zzj"});
        }
        if (i11 == 3) {
            return new C9949kb();
        }
        C9929jb c9929jb = null;
        if (i11 == 4) {
            return new C9870gb(c9929jb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
