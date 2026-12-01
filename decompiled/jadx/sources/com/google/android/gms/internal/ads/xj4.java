package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class xj4 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f59758a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.uj4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return h45.m50166b((tj4) gh4Var);
        }
    }, tj4.class, zg4.class);

    /* JADX INFO: renamed from: b */
    public static final hh4 f59759b;

    /* JADX INFO: renamed from: c */
    public static final sq4 f59760c;

    /* JADX INFO: renamed from: d */
    public static final wp4 f59761d;

    /* JADX INFO: renamed from: e */
    public static final int f59762e;

    static {
        int i10 = rv4.zza;
        f59759b = fq4.m49421d("type.googleapis.com/google.crypto.tink.AesGcmKey", zg4.class, 3, l95.m52176T(rv4.class));
        f59760c = new sq4() { // from class: com.google.android.gms.internal.ads.wj4
        };
        f59761d = new wp4() { // from class: com.google.android.gms.internal.ads.vj4
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) throws GeneralSecurityException {
                ak4 ak4Var = (ak4) yh4Var;
                qr4 qr4Var = xj4.f59758a;
                if (ak4Var.m46319c() == 24) {
                    C3558d.m15416a("192 bit AES GCM Parameters are not valid");
                    return null;
                }
                sj4 sj4Var = new sj4(null);
                sj4Var.m55729a(ak4Var);
                sj4Var.m55731c(num);
                sj4Var.m55730b(c65.m47659b(ak4Var.m46319c()));
                return sj4Var.m55732d();
            }
        };
        f59762e = 2;
    }

    /* JADX INFO: renamed from: a */
    public static void m57873a(boolean z10) throws GeneralSecurityException {
        int i10 = f59762e;
        if (!zo4.m58761a(i10)) {
            C3558d.m15416a("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        fn4.m49403e(br4.m47229a());
        xq4.m57946a().m57947b(f59758a);
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        map.put("AES128_GCM", am4.f42848a);
        yj4 yj4Var = new yj4(null);
        yj4Var.m58262b(12);
        yj4Var.m58261a(16);
        yj4Var.m58263c(16);
        zj4 zj4Var = zj4.f61116d;
        yj4Var.m58264d(zj4Var);
        map.put("AES128_GCM_RAW", yj4Var.m58265e());
        map.put("AES256_GCM", am4.f42849b);
        yj4 yj4Var2 = new yj4(null);
        yj4Var2.m58262b(12);
        yj4Var2.m58261a(32);
        yj4Var2.m58263c(16);
        yj4Var2.m58264d(zj4Var);
        map.put("AES256_GCM_RAW", yj4Var2.m58265e());
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        tq4.m56322a().m56323b(f59760c, ak4.class);
        rq4.m55280a().m55282b(f59761d, ak4.class);
        xp4.m57925a().m57930f(f59759b, i10, true);
    }
}
