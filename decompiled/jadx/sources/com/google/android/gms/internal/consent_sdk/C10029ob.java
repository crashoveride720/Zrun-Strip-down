package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ob */
/* JADX INFO: loaded from: classes4.dex */
public final class C10029ob extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10029ob zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        C10029ob c10029ob = new C10029ob();
        zzb = c10029ob;
        AbstractC10233yf.m59479u(C10029ob.class, c10029ob);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", C10009nb.f61976a, "zzf", C10049pb.f62014a, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C10029ob();
        }
        C9787cc c9787cc = null;
        if (i11 == 4) {
            return new C9989mb(c9787cc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
