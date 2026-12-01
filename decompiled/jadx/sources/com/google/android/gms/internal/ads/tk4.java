package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class tk4 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f57057a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.sk4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) throws GeneralSecurityException {
            yk4 yk4Var = (yk4) gh4Var;
            qr4 qr4Var = tk4.f57057a;
            vh4 vh4VarM57411a = wh4.m57411a(yk4Var.m58271e().m46340c());
            yk4Var.m58271e();
            return bo4.m47181c(vh4VarM57411a.m56979p(), yk4Var.mo46288c());
        }
    }, yk4.class, zg4.class);

    /* JADX INFO: renamed from: b */
    public static final hh4 f57058b;

    /* JADX INFO: renamed from: c */
    public static final wp4 f57059c;

    static {
        int i10 = px4.zza;
        f57058b = fq4.m49421d("type.googleapis.com/google.crypto.tink.KmsAeadKey", zg4.class, 6, l95.m52176T(px4.class));
        f57059c = new wp4() { // from class: com.google.android.gms.internal.ads.rk4
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) {
                qr4 qr4Var = tk4.f57057a;
                return yk4.m58270d((al4) yh4Var, num);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static void m56169a(boolean z10) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Registering KMS AEAD is not supported in FIPS mode");
            return;
        }
        fl4.m49368a(br4.m47229a());
        xq4.m57946a().m57947b(f57057a);
        rq4.m55280a().m55282b(f57059c, al4.class);
        xp4.m57925a().m57926b(f57058b, true);
    }
}
