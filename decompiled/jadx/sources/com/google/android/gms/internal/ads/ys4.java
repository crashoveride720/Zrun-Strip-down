package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ys4 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f60494a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.us4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return new zt4((ts4) gh4Var);
        }
    }, ts4.class, qs4.class);

    /* JADX INFO: renamed from: b */
    public static final qr4 f60495b = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.xs4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return q55.m54596b((ts4) gh4Var);
        }
    }, ts4.class, xh4.class);

    /* JADX INFO: renamed from: c */
    public static final hh4 f60496c;

    /* JADX INFO: renamed from: d */
    public static final sq4 f60497d;

    /* JADX INFO: renamed from: e */
    public static final wp4 f60498e;

    /* JADX INFO: renamed from: f */
    public static final int f60499f;

    static {
        int i10 = uw4.zza;
        f60496c = fq4.m49421d("type.googleapis.com/google.crypto.tink.HmacKey", xh4.class, 3, l95.m52176T(uw4.class));
        f60497d = new sq4() { // from class: com.google.android.gms.internal.ads.ws4
        };
        f60498e = new wp4() { // from class: com.google.android.gms.internal.ads.vs4
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) {
                ct4 ct4Var = (ct4) yh4Var;
                qr4 qr4Var = ys4.f60494a;
                ss4 ss4Var = new ss4(null);
                ss4Var.m55813a(ct4Var);
                ss4Var.m55814b(c65.m47659b(ct4Var.m47936c()));
                ss4Var.m55815c(num);
                return ss4Var.m55816d();
            }
        };
        f60499f = 2;
    }

    /* JADX INFO: renamed from: a */
    public static void m58363a(boolean z10) throws GeneralSecurityException {
        int i10 = f60499f;
        if (!zo4.m58761a(i10)) {
            C3558d.m15416a("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        rp4 rp4Var = eu4.f47137a;
        eu4.m48868e(br4.m47229a());
        xq4.m57946a().m57947b(f60494a);
        xq4.m57946a().m57947b(f60495b);
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", pt4.f54650a);
        zs4 zs4Var = new zs4(null);
        zs4Var.m58792a(32);
        zs4Var.m58793b(16);
        bt4 bt4Var = bt4.f44725e;
        zs4Var.m58794c(bt4Var);
        at4 at4Var = at4.f43019d;
        zs4Var.m58795d(at4Var);
        map.put("HMAC_SHA256_128BITTAG_RAW", zs4Var.m58796e());
        zs4 zs4Var2 = new zs4(null);
        zs4Var2.m58792a(32);
        zs4Var2.m58793b(32);
        bt4 bt4Var2 = bt4.f44722b;
        zs4Var2.m58794c(bt4Var2);
        zs4Var2.m58795d(at4Var);
        map.put("HMAC_SHA256_256BITTAG", zs4Var2.m58796e());
        zs4 zs4Var3 = new zs4(null);
        zs4Var3.m58792a(32);
        zs4Var3.m58793b(32);
        zs4Var3.m58794c(bt4Var);
        zs4Var3.m58795d(at4Var);
        map.put("HMAC_SHA256_256BITTAG_RAW", zs4Var3.m58796e());
        zs4 zs4Var4 = new zs4(null);
        zs4Var4.m58792a(64);
        zs4Var4.m58793b(16);
        zs4Var4.m58794c(bt4Var2);
        at4 at4Var2 = at4.f43021f;
        zs4Var4.m58795d(at4Var2);
        map.put("HMAC_SHA512_128BITTAG", zs4Var4.m58796e());
        zs4 zs4Var5 = new zs4(null);
        zs4Var5.m58792a(64);
        zs4Var5.m58793b(16);
        zs4Var5.m58794c(bt4Var);
        zs4Var5.m58795d(at4Var2);
        map.put("HMAC_SHA512_128BITTAG_RAW", zs4Var5.m58796e());
        zs4 zs4Var6 = new zs4(null);
        zs4Var6.m58792a(64);
        zs4Var6.m58793b(32);
        zs4Var6.m58794c(bt4Var2);
        zs4Var6.m58795d(at4Var2);
        map.put("HMAC_SHA512_256BITTAG", zs4Var6.m58796e());
        zs4 zs4Var7 = new zs4(null);
        zs4Var7.m58792a(64);
        zs4Var7.m58793b(32);
        zs4Var7.m58794c(bt4Var);
        zs4Var7.m58795d(at4Var2);
        map.put("HMAC_SHA512_256BITTAG_RAW", zs4Var7.m58796e());
        map.put("HMAC_SHA512_512BITTAG", pt4.f54651b);
        zs4 zs4Var8 = new zs4(null);
        zs4Var8.m58792a(64);
        zs4Var8.m58793b(64);
        zs4Var8.m58794c(bt4Var);
        zs4Var8.m58795d(at4Var2);
        map.put("HMAC_SHA512_512BITTAG_RAW", zs4Var8.m58796e());
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        rq4.m55280a().m55282b(f60498e, ct4.class);
        tq4.m56322a().m56323b(f60497d, ct4.class);
        xp4.m57925a().m57930f(f60496c, i10, true);
    }
}
