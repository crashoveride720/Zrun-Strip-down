package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class oj4 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f53925a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.mj4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return g45.m49594b((lj4) gh4Var);
        }
    }, lj4.class, zg4.class);

    /* JADX INFO: renamed from: b */
    public static final hh4 f53926b;

    /* JADX INFO: renamed from: c */
    public static final wp4 f53927c;

    static {
        int i10 = lv4.zza;
        f53926b = fq4.m49421d("type.googleapis.com/google.crypto.tink.AesEaxKey", zg4.class, 3, l95.m52176T(lv4.class));
        f53927c = new wp4() { // from class: com.google.android.gms.internal.ads.nj4
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) throws GeneralSecurityException {
                rj4 rj4Var = (rj4) yh4Var;
                qr4 qr4Var = oj4.f53925a;
                if (rj4Var.m55133c() == 24) {
                    C3558d.m15416a("192 bit AES EAX Parameters are not valid");
                    return null;
                }
                kj4 kj4Var = new kj4(null);
                kj4Var.m51848a(rj4Var);
                kj4Var.m51850c(num);
                kj4Var.m51849b(c65.m47659b(rj4Var.m55133c()));
                return kj4Var.m51851d();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static void m53908a(boolean z10) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Registering AES EAX is not supported in FIPS mode");
            return;
        }
        ym4.m58288e(br4.m47229a());
        xq4.m57946a().m57947b(f53925a);
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        map.put("AES128_EAX", am4.f42850c);
        pj4 pj4Var = new pj4(null);
        pj4Var.m54290b(16);
        pj4Var.m54289a(16);
        pj4Var.m54291c(16);
        qj4 qj4Var = qj4.f55031d;
        pj4Var.m54292d(qj4Var);
        map.put("AES128_EAX_RAW", pj4Var.m54293e());
        map.put("AES256_EAX", am4.f42851d);
        pj4 pj4Var2 = new pj4(null);
        pj4Var2.m54290b(16);
        pj4Var2.m54289a(32);
        pj4Var2.m54291c(16);
        pj4Var2.m54292d(qj4Var);
        map.put("AES256_EAX_RAW", pj4Var2.m54293e());
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        rq4.m55280a().m55282b(f53927c, rj4.class);
        xp4.m57925a().m57926b(f53926b, true);
    }
}
