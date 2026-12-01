package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class xz4 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f59992a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.uz4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return o45.m53730b((rz4) gh4Var);
        }
    }, rz4.class, gi4.class);

    /* JADX INFO: renamed from: b */
    public static final qr4 f59993b = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.vz4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return q45.m54589b((yz4) gh4Var);
        }
    }, yz4.class, hi4.class);

    /* JADX INFO: renamed from: c */
    public static final zh4 f59994c;

    /* JADX INFO: renamed from: d */
    public static final hh4 f59995d;

    /* JADX INFO: renamed from: e */
    public static final sq4 f59996e;

    /* JADX INFO: renamed from: f */
    public static final wp4 f59997f;

    static {
        int i10 = ow4.zza;
        f59994c = fq4.m49420c("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", gi4.class, l95.m52176T(ow4.class));
        int i11 = qw4.zza;
        f59995d = fq4.m49421d("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", hi4.class, 5, l95.m52176T(qw4.class));
        f59996e = new sq4() { // from class: com.google.android.gms.internal.ads.tz4
        };
        f59997f = new wp4() { // from class: com.google.android.gms.internal.ads.sz4
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) throws GeneralSecurityException {
                qz4 qz4Var = (qz4) yh4Var;
                if (ap4.m46402a()) {
                    C3558d.m15416a("Cannot create a new Ed25519 Key as FIPS mode is enabled.");
                    return null;
                }
                n45 n45VarM53266c = n45.m53266c();
                return rz4.m55352d(yz4.m58444d(qz4Var.m54900c(), a65.m46047a(n45VarM53266c.m53267a()), num), c65.m47658a(n45VarM53266c.m53268b(), eh4.m48731a()));
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static void m58026a(boolean z10) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        y25.m58090a(br4.m47229a());
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        map.put("ED25519", qz4.m54899b(pz4.f54716b));
        pz4 pz4Var = pz4.f54719e;
        map.put("ED25519_RAW", qz4.m54899b(pz4Var));
        map.put("ED25519WithRawOutput", qz4.m54899b(pz4Var));
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        rq4.m55280a().m55282b(f59997f, qz4.class);
        tq4.m56322a().m56323b(f59996e, qz4.class);
        xq4.m57946a().m57947b(f59992a);
        xq4.m57946a().m57947b(f59993b);
        xp4.m57925a().m57926b(f59994c, true);
        xp4.m57925a().m57926b(f59995d, false);
    }
}
