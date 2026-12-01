package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.rb */
/* JADX INFO: loaded from: classes4.dex */
public final class C10089rb extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10089rb zzb;
    private int zzd;
    private int zze;
    private boolean zzf;

    static {
        C10089rb c10089rb = new C10089rb();
        zzb = c10089rb;
        AbstractC10233yf.m59479u(C10089rb.class, c10089rb);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", C10049pb.f62014a, "zzf"});
        }
        if (i11 == 3) {
            return new C10089rb();
        }
        C9787cc c9787cc = null;
        if (i11 == 4) {
            return new C10069qb(c9787cc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
