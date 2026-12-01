package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class gk4 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f48397a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.dk4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return vo4.m57057b((ck4) gh4Var);
        }
    }, ck4.class, zg4.class);

    /* JADX INFO: renamed from: b */
    public static final wp4 f48398b = new wp4() { // from class: com.google.android.gms.internal.ads.fk4
        @Override // com.google.android.gms.internal.ads.wp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) {
            kk4 kk4Var = (kk4) yh4Var;
            qr4 qr4Var = gk4.f48397a;
            bk4 bk4Var = new bk4(null);
            bk4Var.m47038a(kk4Var);
            bk4Var.m47040c(num);
            bk4Var.m47039b(c65.m47659b(kk4Var.m51855c()));
            return bk4Var.m47041d();
        }
    };

    /* JADX INFO: renamed from: c */
    public static final sq4 f48399c = new sq4() { // from class: com.google.android.gms.internal.ads.ek4
    };

    /* JADX INFO: renamed from: d */
    public static final hh4 f48400d;

    static {
        int i10 = wv4.zza;
        f48400d = fq4.m49421d("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zg4.class, 3, l95.m52176T(wv4.class));
    }

    /* JADX INFO: renamed from: a */
    public static void m49754a(boolean z10) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        nn4.m53528e(br4.m47229a());
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        ik4 ik4Var = new ik4(null);
        ik4Var.m50751a(16);
        jk4 jk4Var = jk4.f50873b;
        ik4Var.m50752b(jk4Var);
        map.put("AES128_GCM_SIV", ik4Var.m50753c());
        ik4 ik4Var2 = new ik4(null);
        ik4Var2.m50751a(16);
        jk4 jk4Var2 = jk4.f50875d;
        ik4Var2.m50752b(jk4Var2);
        map.put("AES128_GCM_SIV_RAW", ik4Var2.m50753c());
        ik4 ik4Var3 = new ik4(null);
        ik4Var3.m50751a(32);
        ik4Var3.m50752b(jk4Var);
        map.put("AES256_GCM_SIV", ik4Var3.m50753c());
        ik4 ik4Var4 = new ik4(null);
        ik4Var4.m50751a(32);
        ik4Var4.m50752b(jk4Var2);
        map.put("AES256_GCM_SIV_RAW", ik4Var4.m50753c());
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        tq4.m56322a().m56323b(f48399c, kk4.class);
        rq4.m55280a().m55282b(f48398b, kk4.class);
        xq4.m57946a().m57947b(f48397a);
        xp4.m57925a().m57926b(f48400d, true);
    }
}
