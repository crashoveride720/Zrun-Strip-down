package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.id */
/* JADX INFO: loaded from: classes4.dex */
public final class C9912id extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9912id zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C9912id c9912id = new C9912id();
        zzb = c9912id;
        AbstractC10233yf.m59479u(C9912id.class, c9912id);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", C9931jd.f61868a, "zzf", C9951kd.f61889a});
        }
        if (i11 == 3) {
            return new C9912id();
        }
        C10031od c10031od = null;
        if (i11 == 4) {
            return new C9872gd(c10031od);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
