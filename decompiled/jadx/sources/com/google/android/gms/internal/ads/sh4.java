package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class sh4 implements th4 {

    /* JADX INFO: renamed from: a */
    public final List f56449a;

    /* JADX INFO: renamed from: b */
    public final Map f56450b;

    /* JADX INFO: renamed from: c */
    public final sh4 f56451c;

    public sh4(List list, Map map) throws GeneralSecurityException {
        this.f56449a = list;
        this.f56450b = map;
        this.f56451c = null;
    }

    /* JADX INFO: renamed from: b */
    public static final sh4 m55681b(jx4 jx4Var, ch4 ch4Var) throws GeneralSecurityException {
        if (jx4Var == null || jx4Var.m51529h0() <= 0) {
            C3558d.m15416a("empty keyset");
            return null;
        }
        List<ph4> listM55685l = m55685l(jx4Var, ch4Var);
        if (m55684k(ch4Var)) {
            HashSet hashSet = new HashSet();
            boolean zM54274d = false;
            for (ph4 ph4Var : listM55685l) {
                if (hashSet.contains(Integer.valueOf(ph4Var.m54273c()))) {
                    int iM54273c = ph4Var.m54273c();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM54273c).length() + UMErrorCode.E_UM_BE_EMPTY_URL_PATH);
                    sb2.append("KeyID ");
                    sb2.append(iM54273c);
                    sb2.append(" is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                    throw new GeneralSecurityException(sb2.toString());
                }
                hashSet.add(Integer.valueOf(ph4Var.m54273c()));
                zM54274d |= ph4Var.m54274d();
            }
            if (!zM54274d) {
                C3558d.m15416a("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                return null;
            }
        }
        return new sh4(listM55685l, new HashMap());
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public static final sh4 m55682g(jh4 jh4Var) throws GeneralSecurityException {
        yh4 yh4VarM51365c = jh4Var.m51365c();
        ch4 ch4VarM52300a = li4.m52300a();
        mh4 mh4Var = new mh4();
        mh4Var.m52835b(ch4VarM52300a);
        kh4 kh4Var = new kh4(yh4VarM51365c, null);
        kh4Var.m51810b();
        kh4Var.m51809a();
        mh4Var.m52834a(kh4Var);
        return mh4Var.m52836c();
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ sh4 m55683i(final sh4 sh4Var) {
        final kq4 kq4Var = (kq4) sh4Var.mo55688a(kq4.class);
        if (kq4Var == null) {
            return sh4Var;
        }
        nh4 nh4Var = new nh4() { // from class: com.google.android.gms.internal.ads.qh4
            @Override // com.google.android.gms.internal.ads.nh4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo53482a(ph4 ph4Var) {
                vq4.m57141a().m57142b().mo53073a(this.f54995a, kq4Var, "keyset_handle", "get_key");
            }
        };
        List<ph4> list = sh4Var.f56449a;
        ArrayList arrayList = new ArrayList(list.size());
        for (ph4 ph4Var : list) {
            arrayList.add(new ph4(ph4Var.m54275f(), ph4Var.m54279j(), ph4Var.m54276g(), ph4Var.m54277h(), ph4Var.m54278i(), nh4Var, null));
        }
        return new sh4(arrayList, sh4Var.f56450b, sh4Var);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m55684k(ch4 ch4Var) {
        return ch4Var.mo47782a(cs4.class) == null;
    }

    /* JADX INFO: renamed from: l */
    public static List m55685l(jx4 jx4Var, ch4 ch4Var) throws GeneralSecurityException {
        gh4 hq4Var;
        boolean z10;
        ArrayList arrayList = new ArrayList(jx4Var.m51529h0());
        for (ix4 ix4Var : jx4Var.m51528g0()) {
            int iM50941g0 = ix4Var.m50941g0();
            try {
                ci4 ci4VarM55686n = m55686n(ix4Var);
                di4 di4Var = (di4) ch4Var.mo47782a(di4.class);
                if (di4Var == null) {
                    throw new GeneralSecurityException("Passed in configuration cannot be used to serialize into proto keyset format.");
                }
                hq4Var = di4Var.mo47267a(ci4VarM55686n, mi4.m52842a());
                z10 = false;
            } catch (GeneralSecurityException e10) {
                if (m55684k(ch4Var)) {
                    throw e10;
                }
                hq4Var = new hq4(m55686n(ix4Var), mi4.m52842a());
                z10 = true;
            }
            if (m55684k(ch4Var) && !m55687o(ix4Var.m50944l0())) {
                C3558d.m15416a("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
                return null;
            }
            arrayList.add(new ph4(hq4Var, ix4Var.m50944l0(), iM50941g0, iM50941g0 == jx4Var.m51527f0(), z10, ph4.f54494h, null));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: n */
    public static ci4 m55686n(ix4 ix4Var) throws GeneralSecurityException {
        return ci4.m47804a(ix4Var.m50940f0().m46683f0(), ix4Var.m50940f0().m46684g0(), xr4.m57961c(ix4Var.m50940f0().m46687m0()), xr4.m57962d(ix4Var.m50945m0()), ix4Var.m50945m0() == 5 ? null : Integer.valueOf(ix4Var.m50941g0()));
    }

    /* JADX INFO: renamed from: o */
    public static boolean m55687o(int i10) {
        int i11 = i10 - 2;
        return i11 == 1 || i11 == 2 || i11 == 3;
    }

    @Override // com.google.android.gms.internal.ads.th4
    /* JADX INFO: renamed from: a */
    public final ah4 mo55688a(Class cls) {
        return (ah4) this.f56450b.get(cls);
    }

    /* JADX INFO: renamed from: c */
    public final jx4 m55689c(ch4 ch4Var) throws GeneralSecurityException {
        List<ph4> list = this.f56449a;
        gx4 gx4VarM51525k0 = jx4.m51525k0();
        for (ph4 ph4Var : list) {
            gh4 gh4VarM54271a = ph4Var.m54271a();
            int iM54279j = ph4Var.m54279j();
            int iM54273c = ph4Var.m54273c();
            di4 di4Var = (di4) ch4Var.mo47782a(di4.class);
            if (di4Var == null) {
                C3558d.m15416a("Passed in configuration cannot be used to parse and serialize proto keysets.");
                return null;
            }
            ci4 ci4VarMo47269c = di4Var.mo47269c(gh4VarM54271a, mi4.m52842a());
            Integer numMo46287b = gh4VarM54271a.mo46287b();
            if (numMo46287b != null && numMo46287b.intValue() != iM54273c) {
                C3558d.m15416a("Wrong ID set for key with ID requirement");
                return null;
            }
            hx4 hx4VarM50938h0 = ix4.m50938h0();
            zw4 zw4VarM46680h0 = ax4.m46680h0();
            zw4VarM46680h0.m58817A(ci4VarMo47269c.m47805b());
            zw4VarM46680h0.m58818B(ci4VarMo47269c.m47806c());
            zw4VarM46680h0.m58819C(xr4.m57960b(ci4VarMo47269c.m47807d()));
            hx4VarM50938h0.m50475B(zw4VarM46680h0);
            hx4VarM50938h0.m50477D(iM54279j);
            hx4VarM50938h0.m50476C(iM54273c);
            hx4VarM50938h0.m50478E(xr4.m57963e(ci4VarMo47269c.m47808e()));
            gx4VarM51525k0.m50083B((ix4) hx4VarM50938h0.m48133v());
            if (ph4Var.m54274d()) {
                gx4VarM51525k0.m50082A(ph4Var.m54273c());
            }
        }
        return (jx4) gx4VarM51525k0.m48133v();
    }

    /* JADX INFO: renamed from: d */
    public final ph4 m55690d() {
        for (ph4 ph4Var : this.f56449a) {
            if (ph4Var != null && ph4Var.m54274d()) {
                if (ph4Var.m54272b() == ih4.f49918b) {
                    return ph4Var;
                }
                C18248r0.m88772a("Keyset has primary which isn't enabled");
                return null;
            }
        }
        C18248r0.m88772a("Keyset has no valid primary");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final ph4 m55691e(int i10) {
        if (i10 < 0 || i10 >= mo55694j()) {
            int iMo55694j = mo55694j();
            u92.m56442a(String.valueOf(i10).length() + 34 + String.valueOf(iMo55694j).length(), "Invalid index ", i10, " for keyset of size ", iMo55694j);
            return null;
        }
        List list = this.f56449a;
        ph4 ph4Var = (ph4) list.get(i10);
        if (!m55687o(ph4Var.m54279j())) {
            rh4.m55121a(String.valueOf(i10).length() + 42, "Keyset-Entry at position ", i10, " has wrong status");
            return null;
        }
        if (!ph4Var.m54278i()) {
            return (ph4) list.get(i10);
        }
        rh4.m55121a(String.valueOf(i10).length() + 48, "Keyset-Entry at position ", i10, " didn't parse correctly");
        return null;
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public final nx4 m55692f() {
        try {
            jx4 jx4VarM55689c = m55689c(li4.m52300a());
            int i10 = qi4.f55011a;
            kx4 kx4VarM53652f0 = nx4.m53652f0();
            kx4VarM53652f0.m52068A(jx4VarM55689c.m51527f0());
            for (ix4 ix4Var : jx4VarM55689c.m51528g0()) {
                lx4 lx4VarM53174f0 = mx4.m53174f0();
                lx4VarM53174f0.m52528A(ix4Var.m50940f0().m46683f0());
                lx4VarM53174f0.m52530C(ix4Var.m50944l0());
                lx4VarM53174f0.m52531D(ix4Var.m50945m0());
                lx4VarM53174f0.m52529B(ix4Var.m50941g0());
                kx4VarM53652f0.m52069B((mx4) lx4VarM53174f0.m48133v());
            }
            return (nx4) kx4VarM53652f0.m48133v();
        } catch (GeneralSecurityException e10) {
            throw new IllegalArgumentException("Cannot get keyset info: key cannot be serialized", e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public final Object m55693h(ch4 ch4Var, Class cls) throws GeneralSecurityException {
        for (int i10 = 0; i10 < mo55694j(); i10++) {
            List list = this.f56449a;
            ih4 ih4VarM54272b = ((ph4) list.get(i10)).m54272b();
            ih4 ih4Var = ih4.f49918b;
            if (ih4VarM54272b == ih4Var) {
                for (int i11 = 0; i11 < mo55694j(); i11++) {
                    if (((ph4) list.get(i11)).m54278i() || !m55687o(((ph4) list.get(i11)).m54279j())) {
                        gh4 gh4VarM54275f = ((ph4) list.get(i11)).m54275f();
                        String strM47805b = gh4VarM54275f instanceof hq4 ? ((hq4) gh4VarM54275f).m50419c(mi4.m52842a()).m47805b() : "(unknown)";
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 44 + String.valueOf(strM47805b).length() + 32);
                        sb2.append("Key parsing of key with index ");
                        sb2.append(i11);
                        sb2.append(" and type_url ");
                        sb2.append(strM47805b);
                        sb2.append(" failed, unable to get primitive");
                        throw new GeneralSecurityException(sb2.toString());
                    }
                }
                sh4 sh4VarM55695m = m55695m();
                int i12 = qi4.f55011a;
                boolean z10 = false;
                for (int i13 = 0; i13 < sh4VarM55695m.mo55694j(); i13++) {
                    ph4 ph4VarM55691e = sh4VarM55695m.m55691e(i13);
                    if (ph4VarM55691e.m54272b() == ih4Var && ph4VarM55691e.m54274d()) {
                        if (z10) {
                            C3558d.m15416a("keyset contains multiple primary keys");
                            return null;
                        }
                        z10 = true;
                    }
                }
                return ch4Var.mo47783b(m55695m(), cls);
            }
        }
        C3558d.m15416a("keyset must contain at least one ENABLED key");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.th4
    /* JADX INFO: renamed from: j */
    public final int mo55694j() {
        return this.f56449a.size();
    }

    /* JADX INFO: renamed from: m */
    public final sh4 m55695m() {
        sh4 sh4Var = this.f56451c;
        return sh4Var == null ? this : sh4Var;
    }

    public final String toString() {
        return m55692f().toString();
    }

    public sh4(List list, Map map, sh4 sh4Var) {
        this.f56449a = list;
        this.f56450b = map;
        this.f56451c = sh4Var;
    }

    public /* synthetic */ sh4(List list, Map map, byte[] bArr) {
        this(list, map);
    }
}
