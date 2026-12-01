package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.dc */
/* JADX INFO: loaded from: classes4.dex */
public final class C9808dc extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9808dc zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        C9808dc c9808dc = new C9808dc();
        zzb = c9808dc;
        AbstractC10233yf.m59479u(C9808dc.class, c9808dc);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", "zzh", C10231yd.m59471a(), "zzi", C10169vb.f62150a, C10029ob.class, C10089rb.class, C9766bc.class, C10149ub.class, C10229yb.class});
        }
        if (i11 == 3) {
            return new C9808dc();
        }
        C9787cc c9787cc = null;
        if (i11 == 4) {
            return new C9969lb(c9787cc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
