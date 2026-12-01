package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Optional;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.em */
/* JADX INFO: loaded from: classes4.dex */
public final class C8935em implements InterfaceC8787am {

    /* JADX INFO: renamed from: a */
    public final C9234mn f47008a;

    /* JADX INFO: renamed from: b */
    public boolean f47009b;

    public C8935em() {
        int[] iArr = {530498338, 909437126, 1273894288, 894494823, 1232015929, -100152071, 858712529, 970925433, 309198987};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        this.f47008a = new C9234mn(C8973fm.f47653a, new C9086in((i17 % 309198987) ^ (i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15))), new C9718zm(new C9196lm(0)));
        this.f47009b = false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8787am
    /* JADX INFO: renamed from: a */
    public final void mo46342a(byte[] bArr) {
        this.f47008a.f52758d.f61174b = C9532um.m56627e(bArr);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8787am
    /* JADX INFO: renamed from: b */
    public final Object mo46343b(long j10, Optional optional) throws C9680yl, C8861cm {
        EnumC9717zl enumC9717zl;
        Object objOf;
        long j11;
        try {
            if (!this.f47009b) {
                mo46345k();
            }
            C9718zm c9718zm = this.f47008a.f52758d;
            try {
                c9718zm.m58725a(0L);
                c9718zm.f61175c = new C9121jm();
                int i10 = (((((~250198952) & 424581896) | 1125410098) + ((250198952 & 1481292330) | 1135682867)) - 1903157113) ^ (1865036214 % 1099527851);
                int i11 = (((((~1509887186) & 606597706) | 580684863) + ((1509887186 & 1143173748) | 1649148092)) - (-2060286421)) ^ (1276192190 % 1211608254);
                int i12 = (((((~852539234) & 1730496560) | 872457247) + ((852539234 & (-614119262)) | (-1134939958))) - 964759682) ^ (869940457 % 153845032);
                int i13 = (((((~1974423328) & 261097551) | 1888333136) + ((1974423328 & 790102031) | 818503680)) - (-1382767410)) ^ (1187337023 % 1139993259);
                try {
                    int iM58728d = this.f47008a.f52758d.m58728d();
                    int i14 = ((iM58728d & i10) << i11) >> i11;
                    int i15 = ((i10 & (iM58728d >> i11)) << i11) >> i11;
                    if (i14 != i12) {
                        throw new C9680yl(C9457sm.m55742a("Ake3rgkWMjm/WV6IwjgYPC5W5wzEVsBo").concat(String.format(C9457sm.m55742a("e1Hk+x0="), Short.valueOf((short) i14))));
                    }
                    if (i15 != i13) {
                        throw new C9680yl(C9457sm.m55742a("Ake3rgkWMjm/WV6IwjgYPC5A+hHdWNcn1PY=").concat(String.format(C9457sm.m55742a("e1Hk+x0="), Short.valueOf((short) i15))));
                    }
                    int i16 = 9;
                    int[] iArr = {171029949, 1356422403, 1913211838, 215266853, 506454572, 1309457854, 56236614, 1696779465, 30245415};
                    int i17 = iArr[0];
                    char c10 = 1;
                    int i18 = iArr[1];
                    int i19 = iArr[2];
                    int i20 = iArr[3];
                    int i21 = (iArr[6] + (((((~i17) & i18) | i19) + ((i17 & i20) | iArr[4])) - iArr[5])) ^ (iArr[7] % 30245415);
                    try {
                        int iM58728d2 = this.f47008a.f52758d.m58728d();
                        if (iM58728d2 != i21) {
                            throw new C9680yl(C9457sm.m55742a("HkeprgsbOny5AEiU1TIfNmpVqAjMRcch17g1").concat(String.format(C9457sm.m55742a("e1Hk9x0="), Integer.valueOf(iM58728d2))));
                        }
                        try {
                            C9718zm c9718zm2 = this.f47008a.f52758d;
                            c9718zm2.f61175c = c9718zm2.f61176d.m52355a(new int[]{c9718zm2.m58728d()}[0], C9643xl.f59793a);
                            try {
                                this.f47008a.f52758d.m58725a(j10);
                                m94 m94Var = C9048hm.f49344a;
                                C9234mn c9234mn = this.f47008a;
                                Optional.empty();
                                Object obj = true != optional.isPresent() ? C8788an.f42862c.get() : optional.get();
                                C9421rn c9421rnM55159g = obj instanceof C9421rn ? (C9421rn) obj : C9421rn.m55159g(obj);
                                C9086in c9086in = c9234mn.f52756b;
                                c9086in.m50767b(c9421rnM55159g);
                                c9086in.m50767b(C9421rn.m55153a(null));
                                C8936en c8936en = c9234mn.f52757c;
                                c8936en.m48775a(0L, 0L, c9086in.f49975b);
                                while (!c8936en.f47035a.isEmpty()) {
                                    C9718zm c9718zm3 = c9234mn.f52758d;
                                    long jM58726b = c9718zm3.m58726b();
                                    c10 = c10;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    objOf = c9234mn.f52756b.m50769d(c9718zm3.m58727c()).m55168p().apply(c9234mn);
                                                } catch (Throwable unused) {
                                                    enumC9717zl = EnumC9717zl.f61162w;
                                                    objOf = Optional.of(enumC9717zl);
                                                }
                                            } catch (C9309on unused2) {
                                                enumC9717zl = EnumC9717zl.f61143d;
                                            }
                                        } catch (C8974fn unused3) {
                                            enumC9717zl = EnumC9717zl.f61142c;
                                        }
                                    } catch (C9681ym unused4) {
                                        enumC9717zl = EnumC9717zl.f61161v;
                                    }
                                    Optional optional2 = (Optional) objOf;
                                    if (optional2.isPresent()) {
                                        if (!C9048hm.f49344a.contains(optional2.get())) {
                                            throw new C8861cm(EnumC8825bm.f44529h, (EnumC9717zl) optional2.get(), jM58726b);
                                        }
                                        Object obj2 = optional2.get();
                                        long[] jArr = new long[i16];
                                        // fill-array-data instruction
                                        jArr[0] = 1598171894;
                                        jArr[1] = 600979209;
                                        jArr[2] = 180618323;
                                        jArr[3] = 2704454472L;
                                        jArr[4] = 3601187955L;
                                        jArr[5] = 4055661621L;
                                        jArr[6] = 545343058;
                                        jArr[7] = 1815320763;
                                        jArr[8] = 988992210;
                                        long j12 = jArr[0];
                                        long j13 = jArr[c10];
                                        long j14 = jArr[2];
                                        long j15 = jArr[3];
                                        long j16 = jArr[4];
                                        long j17 = jArr[5];
                                        long j18 = jArr[6];
                                        long j19 = jArr[7];
                                        long j20 = j18 + (((((~j12) & j13) | j14) + ((j12 & j15) | j16)) - j17);
                                        long j21 = j19 % 988992210;
                                        long jM58726b2 = c9234mn.f52758d.m58726b();
                                        do {
                                            try {
                                                j11 = c9234mn.f52757c.m48776b().f44598c;
                                                Optional optionalM52979a = c9234mn.m52979a();
                                                if (optionalM52979a.isPresent() && optionalM52979a.get() == EnumC9717zl.f61163x) {
                                                    throw new C8861cm(EnumC8825bm.f44529h, (EnumC9717zl) obj2, jM58726b2);
                                                }
                                                if (optionalM52979a.isPresent()) {
                                                    throw new C8861cm(EnumC8825bm.f44529h, (EnumC9717zl) optionalM52979a.get(), jM58726b2);
                                                }
                                            } catch (C8900dn unused5) {
                                                throw new C8861cm(EnumC8825bm.f44529h, (EnumC9717zl) obj2, jM58726b2);
                                            }
                                        } while (j11 != (j20 ^ j21));
                                        i16 = 9;
                                    }
                                }
                                try {
                                    C9086in c9086in2 = c9234mn.f52756b;
                                    C9421rn c9421rnM50768c = c9086in2.m50768c();
                                    c9086in2.m50768c();
                                    return c9421rnM50768c.m55161h();
                                } catch (C8974fn e10) {
                                    throw new C8861cm(EnumC8825bm.f44527f, e10);
                                } catch (C9309on e11) {
                                    throw new C8861cm(EnumC8825bm.f44528g, e11);
                                }
                            } catch (C9644xm e12) {
                                e = e12;
                                throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e);
                            } catch (C9681ym e13) {
                                e = e13;
                                throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e);
                            }
                        } catch (C9681ym e14) {
                            throw new C8861cm(EnumC8825bm.f44526e, e14);
                        }
                    } catch (C9681ym e15) {
                        throw new C9680yl(C9457sm.m55742a("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), e15);
                    }
                } catch (C9681ym e16) {
                    throw new C9680yl(C9457sm.m55742a("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), e16);
                }
            } catch (C9644xm e17) {
                e = e17;
                throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e);
            } catch (C9681ym e18) {
                e = e18;
                throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e);
            }
        } catch (C8862cn e19) {
            throw new C8861cm(EnumC8825bm.f44525d, e19);
        } catch (C9012gn e20) {
            throw new C8861cm(EnumC8825bm.f44524c, e20);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8787am
    /* JADX INFO: renamed from: c */
    public final Object mo46344c(Optional optional) throws C9680yl, C8861cm {
        Object obj;
        long j10;
        EnumC9717zl enumC9717zl;
        Object objOf;
        long j11;
        long j12 = ((((~969069027L) & 142606732) | 1619863563) + ((969069027 & 2288427397L) | 2247008323L)) - 3246811530L;
        long j13 = 2066990816 % 1312712376;
        int i10 = ((((~1249152986) & 1617494064) | 79450135) + ((1249152986 & 1883312481) | 531944901)) - (-2071078022);
        int i11 = 113766839 % 111387570;
        try {
            try {
                if (this.f47009b) {
                    obj = null;
                    j10 = 0;
                } else {
                    obj = null;
                    long j14 = (((((~1003497683L) & 1481638180) | 1789319072) + ((1003497683 & 357640213) | 1201930067)) - 3261110774L) ^ (1863967037 % 186015033);
                    long j15 = (((((~1984048626L) & 906757002) | 55030850) + ((1984048626 & 1955081100) | 1267853412)) - 1699513319) ^ (1122249809 % 625938445);
                    long j16 = (((((~1632565483L) & 1076483293) | 412004134) + ((1632565483 & 1110536409) | 177384740)) - 1619753354) ^ (1600243658 % 310936585);
                    long j17 = (((((~1558349476L) & 8955912) | 1750569366) + ((1558349476 & 2160601676L) | 3327558231L)) - 4858478935L) ^ (1149677717 % 460552958);
                    long j18 = (((((~523465512L) & 650284140) | 193274253) + ((523465512 & (-60117920)) | (-608685671))) - 241448671) ^ (1424627019 % 1376108019);
                    long j19 = (((((~1273207249L) & 807553425) | 527532074) + ((1273207249 & (-301315085)) | (-809950618))) - 506310498) ^ (1121147484 % 869439259);
                    long j20 = (((((~1527337001L) & 2057426858) | 671867049) + ((1527337001 & (-760865018)) | (-2145425315))) - 99045177) ^ (1040759385 % 213594814);
                    String strM55742a = C9457sm.m55742a("BkCyvAwRMTm0TkOZyDYQMHRR/BfGWZQu16Q1Ljk3pdYDZK5S");
                    j10 = 0;
                    int i12 = ((((~401473495) & 1946317321) | 189106342) + ((1981972011 & 401473495) | 40143926)) - 1947375505;
                    int i13 = 1717295407 % 297820659;
                    try {
                        Map map = C9197ln.f52089b;
                        o94 o94Var = new o94();
                        o94Var.m53767a(EnumC9569vm.f58593a, C9421rn.m55158f(C9308om.f53964s));
                        o94Var.m53767a(EnumC9569vm.f58595b, C9383qm.m54743a(0L));
                        o94Var.m53767a(EnumC9569vm.f58597c, C9383qm.m54743a(1L));
                        o94Var.m53767a(EnumC9569vm.f58599d, C9383qm.m54743a(j14));
                        o94Var.m53767a(EnumC9569vm.f58601e, C9383qm.m54743a(j15));
                        o94Var.m53767a(EnumC9569vm.f58603f, C9383qm.m54743a(j16));
                        o94Var.m53767a(EnumC9569vm.f58605g, C9383qm.m54743a(j17));
                        o94Var.m53767a(EnumC9569vm.f58607h, C9383qm.m54743a(j18));
                        o94Var.m53767a(EnumC9569vm.f58609i, C9383qm.m54743a(j19));
                        o94Var.m53767a(EnumC9569vm.f58611j, C9421rn.m55158f(C9271nm.f53396b));
                        o94Var.m53767a(EnumC9569vm.f58613k, C9421rn.m55158f(C9271nm.f53398d));
                        o94Var.m53767a(EnumC9569vm.f58615l, C9421rn.m55158f(C9271nm.f53404j));
                        o94Var.m53767a(EnumC9569vm.f58617m, C9421rn.m55158f(C9271nm.f53405k));
                        o94Var.m53767a(EnumC9569vm.f58619n, C9421rn.m55158f(C9271nm.f53408n));
                        o94Var.m53767a(EnumC9569vm.f58621o, C9421rn.m55158f(C9308om.f53959n));
                        o94Var.m53767a(EnumC9569vm.f58622p, C9421rn.m55158f(C9271nm.f53400f));
                        o94Var.m53767a(EnumC9569vm.f58623q, C9421rn.m55158f(C9271nm.f53401g));
                        o94Var.m53767a(EnumC9569vm.f58624r, C9421rn.m55158f(C9271nm.f53402h));
                        o94Var.m53767a(EnumC9569vm.f58625s, C9421rn.m55158f(C9271nm.f53403i));
                        o94Var.m53767a(EnumC9569vm.f58626t, C9421rn.m55158f(C9308om.f53953h));
                        o94Var.m53767a(EnumC9569vm.f58627u, C9421rn.m55158f(C9308om.f53955j));
                        o94Var.m53767a(EnumC9569vm.f58629w, C9421rn.m55158f(C9271nm.f53409o));
                        o94Var.m53767a(EnumC9569vm.f58630x, C9421rn.m55158f(C9271nm.f53410p));
                        o94Var.m53767a(EnumC9569vm.f58631y, C9421rn.m55158f(C9271nm.f53413s));
                        o94Var.m53767a(EnumC9569vm.f58632z, C9421rn.m55158f(C9271nm.f53414t));
                        o94Var.m53767a(EnumC9569vm.f58567A, C9421rn.m55158f(C9271nm.f53415u));
                        o94Var.m53767a(EnumC9569vm.f58568B, C9421rn.m55158f(C9271nm.f53416v));
                        o94Var.m53767a(EnumC9569vm.f58569C, C9421rn.m55158f(C9308om.f53947b));
                        o94Var.m53767a(EnumC9569vm.f58570D, C9421rn.m55158f(C9308om.f53949d));
                        o94Var.m53767a(EnumC9569vm.f58571E, C9421rn.m55158f(C9308om.f53950e));
                        o94Var.m53767a(EnumC9569vm.f58572F, C9421rn.m55158f(C9308om.f53951f));
                        o94Var.m53767a(EnumC9569vm.f58573G, C9421rn.m55158f(C9308om.f53956k));
                        o94Var.m53767a(EnumC9569vm.f58574H, C9421rn.m55158f(C9308om.f53957l));
                        o94Var.m53767a(EnumC9569vm.f58575I, C9421rn.m55158f(C9308om.f53961p));
                        o94Var.m53767a(EnumC9569vm.f58576J, C9421rn.m55158f(C9308om.f53962q));
                        o94Var.m53767a(EnumC9569vm.f58577K, C9421rn.m55158f(C9308om.f53966u));
                        o94Var.m53767a(EnumC9569vm.f58578L, C9421rn.m55158f(C9308om.f53967v));
                        o94Var.m53767a(EnumC9569vm.f58579M, C9421rn.m55158f(C9420rm.f55681b));
                        o94Var.m53767a(EnumC9569vm.f58580N, C9421rn.m55158f(C9420rm.f55683d));
                        o94Var.m53767a(EnumC9569vm.f58587U, C9421rn.m55158f(C9420rm.f55684e));
                        o94Var.m53767a(EnumC9569vm.f58581O, C9421rn.m55158f(C9420rm.f55689j));
                        o94Var.m53767a(EnumC9569vm.f58582P, C9421rn.m55158f(C9420rm.f55690k));
                        o94Var.m53767a(EnumC9569vm.f58583Q, C9421rn.m55158f(C9420rm.f55693n));
                        o94Var.m53767a(EnumC9569vm.f58584R, C9421rn.m55158f(C9420rm.f55696q));
                        o94Var.m53767a(EnumC9569vm.f58585S, C9421rn.m55158f(C9271nm.f53411q));
                        o94Var.m53767a(EnumC9569vm.f58586T, C9421rn.m55158f(C9420rm.f55691l));
                        o94Var.m53767a(EnumC9569vm.f58588V, C9421rn.m55158f(C9271nm.f53406l));
                        o94Var.m53767a(EnumC9569vm.f58589W, C9421rn.m55158f(C9420rm.f55686g));
                        o94Var.m53767a(EnumC9569vm.f58590X, C9421rn.m55158f(C9420rm.f55687h));
                        o94Var.m53767a(EnumC9569vm.f58628v, C9421rn.m55158f(C9308om.f53954i));
                        o94Var.m53767a(EnumC9569vm.f58591Y, C9421rn.m55158f(C9420rm.f55695p));
                        o94Var.m53767a(EnumC9569vm.f58592Z, C9421rn.m55158f(C9308om.f53958m));
                        o94Var.m53767a(EnumC9569vm.f58594a0, C9421rn.m55158f(C9420rm.f55694o));
                        o94Var.m53767a(EnumC9569vm.f58596b0, C9421rn.m55158f(C9308om.f53948c));
                        o94Var.m53767a(EnumC9569vm.f58598c0, C9421rn.m55158f(C9420rm.f55682c));
                        o94Var.m53767a(EnumC9569vm.f58600d0, C9421rn.m55158f(C9271nm.f53412r));
                        o94Var.m53767a(EnumC9569vm.f58602e0, C9421rn.m55158f(C9420rm.f55692m));
                        o94Var.m53767a(EnumC9569vm.f58604f0, C9421rn.m55158f(C9271nm.f53399e));
                        o94Var.m53767a(EnumC9569vm.f58606g0, C9421rn.m55158f(C9420rm.f55685f));
                        o94Var.m53767a(EnumC9569vm.f58608h0, C9421rn.m55158f(C9308om.f53965t));
                        o94Var.m53767a(EnumC9569vm.f58610i0, C9421rn.m55158f(C9271nm.f53397c));
                        o94Var.m53767a(EnumC9569vm.f58612j0, C9421rn.m55158f(C9420rm.f55688i));
                        o94Var.m53767a(EnumC9569vm.f58614k0, C9421rn.m55158f(C9308om.f53960o));
                        o94Var.m53767a(EnumC9569vm.f58616l0, C9421rn.m55158f(C9271nm.f53407m));
                        o94Var.m53767a(EnumC9569vm.f58618m0, C9421rn.m55158f(C9308om.f53963r));
                        o94Var.m53767a(EnumC9569vm.f58620n0, C9421rn.m55158f(C9308om.f53952g));
                        p94 p94VarM53769c = o94Var.m53769c();
                        for (long j21 = j18; j21 >= j20; j21 += j18) {
                            EnumC9569vm enumC9569vm = (EnumC9569vm) map.get(Long.valueOf(j21));
                            if (enumC9569vm == null) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(j21).length() + (i12 ^ i13));
                                sb2.append(strM55742a);
                                sb2.append(j21);
                                throw new C9159kn(sb2.toString());
                            }
                            this.f47008a.f52756b.m50767b((C9421rn) p94VarM53769c.get(enumC9569vm));
                        }
                        for (int i14 = (((((~13146790) & 575930821) | 1620801584) + ((13146790 & 1246511565) | 1292556330)) - (-1823676153)) ^ (1194559277 % 714481123); i14 < (i10 ^ i11); i14++) {
                            this.f47008a.f52756b.m50767b(C9421rn.m55153a(null));
                        }
                        this.f47009b = true;
                    } catch (C9012gn e10) {
                        throw new C8861cm(EnumC8825bm.f44523b, e10);
                    }
                }
                C9718zm c9718zm = this.f47008a.f52758d;
                try {
                    c9718zm.m58725a(j10);
                    c9718zm.f61175c = new C9121jm();
                    int i15 = (((((~681928291) & 606872758) | 986944707) + ((681928291 & 70035772) | 1078172488)) - 2096847700) ^ (2128349144 % 1045069410);
                    int i16 = (((((~68728258) & 763372034) | 278316532) + ((68728258 & 788801290) | 44916137)) - 822305333) ^ (1171142496 % 457615859);
                    int i17 = (((((~931336718) & 1612947720) | 483018721) + ((931336718 & (-357975016)) | (-1881514478))) - 1022770314) ^ (1676314462 % 867874951);
                    int i18 = (((((~479834853) & 688814368) | 475557068) + ((479834853 & 1670779752) | 1454386891)) - 2050376542) ^ (1988180237 % 1554567089);
                    String strM55742a2 = C9457sm.m55742a("Ake3rgkWMjm/WV6IwjgYPC5W5wzEVsBo");
                    String strM55742a3 = C9457sm.m55742a("Ake3rgkWMjm/WV6IwjgYPC5A+hHdWNcn1PY=");
                    try {
                        int iM58728d = this.f47008a.f52758d.m58728d();
                        int i19 = ((iM58728d & i15) << i16) >> i16;
                        int i20 = ((i15 & (iM58728d >> i16)) << i16) >> i16;
                        if (i19 != i17) {
                            throw new C9680yl(strM55742a2.concat(String.format(C9457sm.m55742a("e1Hk+x0="), Short.valueOf((short) i19))));
                        }
                        if (i20 != i18) {
                            throw new C9680yl(strM55742a3.concat(String.format(C9457sm.m55742a("e1Hk+x0="), Short.valueOf((short) i20))));
                        }
                        int i21 = (((((~1708403454) & 346783976) | 2013337286) + ((1708403454 & (-2068140760)) | (-1588514938))) - (-606269733)) ^ (1718500113 % 822304435);
                        String strM55742a4 = C9457sm.m55742a("HkeprgsbOny5AEiU1TIfNmpVqAjMRcch17g1");
                        try {
                            int iM58728d2 = this.f47008a.f52758d.m58728d();
                            if (iM58728d2 != i21) {
                                throw new C9680yl(strM55742a4.concat(String.format(C9457sm.m55742a("e1Hk9x0="), Integer.valueOf(iM58728d2))));
                            }
                            try {
                                C9718zm c9718zm2 = this.f47008a.f52758d;
                                c9718zm2.f61175c = c9718zm2.f61176d.m52355a(new int[]{c9718zm2.m58728d()}[0], C9643xl.f59793a);
                                try {
                                    this.f47008a.f52758d.m58725a(j12 ^ j13);
                                    m94 m94Var = C9048hm.f49344a;
                                    C9234mn c9234mn = this.f47008a;
                                    Optional.empty();
                                    C8788an c8788an = C8788an.f42862c;
                                    optional.isPresent();
                                    Object obj2 = c8788an.get();
                                    C9421rn c9421rnM55159g = obj2 instanceof C9421rn ? (C9421rn) obj2 : C9421rn.m55159g(obj2);
                                    C9086in c9086in = c9234mn.f52756b;
                                    c9086in.m50767b(c9421rnM55159g);
                                    c9086in.m50767b(C9421rn.m55153a(obj));
                                    C8936en c8936en = c9234mn.f52757c;
                                    c8936en.m48775a(0L, 0L, c9086in.f49975b);
                                    while (!c8936en.f47035a.isEmpty()) {
                                        C9718zm c9718zm3 = c9234mn.f52758d;
                                        long jM58726b = c9718zm3.m58726b();
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        objOf = c9234mn.f52756b.m50769d(c9718zm3.m58727c()).m55168p().apply(c9234mn);
                                                    } catch (Throwable unused) {
                                                        enumC9717zl = EnumC9717zl.f61162w;
                                                        objOf = Optional.of(enumC9717zl);
                                                    }
                                                } catch (C9309on unused2) {
                                                    enumC9717zl = EnumC9717zl.f61143d;
                                                }
                                            } catch (C8974fn unused3) {
                                                enumC9717zl = EnumC9717zl.f61142c;
                                            }
                                        } catch (C9681ym unused4) {
                                            enumC9717zl = EnumC9717zl.f61161v;
                                        }
                                        Optional optional2 = (Optional) objOf;
                                        if (optional2.isPresent()) {
                                            if (!C9048hm.f49344a.contains(optional2.get())) {
                                                throw new C8861cm(EnumC8825bm.f44529h, (EnumC9717zl) optional2.get(), jM58726b);
                                            }
                                            Object obj3 = optional2.get();
                                            long j22 = ((((~1933366332L) & 1752482504) | 747474899) + ((1933366332 & 1148930056) | 1024170336)) - 2723244595L;
                                            long j23 = 1065093662 % 133656396;
                                            long jM58726b2 = c9234mn.f52758d.m58726b();
                                            do {
                                                try {
                                                    j11 = c9234mn.f52757c.m48776b().f44598c;
                                                    Optional optionalM52979a = c9234mn.m52979a();
                                                    if (optionalM52979a.isPresent() && optionalM52979a.get() == EnumC9717zl.f61163x) {
                                                        throw new C8861cm(EnumC8825bm.f44529h, (EnumC9717zl) obj3, jM58726b2);
                                                    }
                                                    if (optionalM52979a.isPresent()) {
                                                        throw new C8861cm(EnumC8825bm.f44529h, (EnumC9717zl) optionalM52979a.get(), jM58726b2);
                                                    }
                                                } catch (C8900dn unused5) {
                                                    throw new C8861cm(EnumC8825bm.f44529h, (EnumC9717zl) obj3, jM58726b2);
                                                }
                                            } while (j11 != (j22 ^ j23));
                                        }
                                    }
                                    try {
                                        C9086in c9086in2 = c9234mn.f52756b;
                                        C9421rn c9421rnM50768c = c9086in2.m50768c();
                                        c9086in2.m50768c();
                                        return c9421rnM50768c.m55161h();
                                    } catch (C8974fn e11) {
                                        throw new C8861cm(EnumC8825bm.f44527f, e11);
                                    } catch (C9309on e12) {
                                        throw new C8861cm(EnumC8825bm.f44528g, e12);
                                    }
                                } catch (C9644xm e13) {
                                    e = e13;
                                    throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e);
                                } catch (C9681ym e14) {
                                    e = e14;
                                    throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e);
                                }
                            } catch (C9681ym e15) {
                                throw new C8861cm(EnumC8825bm.f44526e, e15);
                            }
                        } catch (C9681ym e16) {
                            throw new C9680yl(C9457sm.m55742a("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), e16);
                        }
                    } catch (C9681ym e17) {
                        throw new C9680yl(C9457sm.m55742a(r2), e17);
                    }
                } catch (C9644xm e18) {
                    e = e18;
                    throw new AssertionError(C9457sm.m55742a(r3), e);
                } catch (C9681ym e19) {
                    e = e19;
                    throw new AssertionError(C9457sm.m55742a(r3), e);
                }
            } catch (C9012gn e20) {
                throw new C8861cm(EnumC8825bm.f44524c, e20);
            }
        } catch (C8862cn e21) {
            throw new C8861cm(EnumC8825bm.f44525d, e21);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8787am
    /* JADX INFO: renamed from: k */
    public final void mo46345k() throws C8861cm {
        long j10 = ((((~903633726L) & 172425284) | 496871020) + ((903633726 & 1111623680) | 2099539784)) - 2607136925L;
        long j11 = 1727918107 % 850382211;
        long j12 = ((((~737582315L) & 581550728) | 80171120) + ((737582315 & 573080200) | 226896147)) - 542401474;
        long j13 = 1646824656 % 436359554;
        long j14 = ((((~500257692L) & 319858730) | 1278465305) + ((500257692 & 320875042) | 675223372)) - 2255935574L;
        long j15 = 2006420005 % 397977904;
        long j16 = (((((~1927203630L) & 308102272) | 699541973) + ((1927203630 & 508380170) | 226503051)) - 1017793764) ^ (720936636 % 505631809);
        long j17 = ((((~1443155027L) & 1747991220) | 1997319431) + ((1443155027 & (-1741613135)) | (-720698107))) - 1694472872;
        long j18 = 689155066 % 408671759;
        long j19 = ((((~1182595892L) & 2141064197) | 1251641442) + ((1182595892 & (-1258019819)) | (-1032064878))) - 1148026725;
        long j20 = 1072628238 % 516816850;
        long j21 = ((((~1210215450L) & 1849771180) | 806039565) + ((1210215450 & (-566082400)) | (-1869989808))) - 335575691;
        long j22 = 1357242587 % 1270551295;
        int i10 = (((((~850598623) & 1623310604) | 1065209921) + ((850598623 & 1167067980) | 656203473)) - (-1977327642)) ^ (1924200848 % 1438296358);
        int i11 = ((((~121248617) & 180145196) | 19280364) + ((121248617 & 182119425) | 608379037)) - 780965705;
        int i12 = 1367858053 % 122125315;
        int i13 = ((((~97611886) & 164954562) | 114310152) + ((97611886 & 151324114) | 281583161)) - 463130236;
        int i14 = 1657262432 % 1573177440;
        boolean z10 = this.f47009b;
        String strM55742a = C9457sm.m55742a("BkCyvAwRMTm0TkOZyDYQMHRR/BfGWZQu16Q1Ljk3pdYDZK5S");
        if (z10) {
            return;
        }
        try {
            Map map = C9197ln.f52089b;
            o94 o94Var = new o94();
            o94Var.m53767a(EnumC9569vm.f58593a, C9421rn.m55158f(C9308om.f53964s));
            o94Var.m53767a(EnumC9569vm.f58595b, C9383qm.m54743a(0L));
            o94Var.m53767a(EnumC9569vm.f58597c, C9383qm.m54743a(1L));
            o94Var.m53767a(EnumC9569vm.f58599d, C9383qm.m54743a(j10 ^ j11));
            o94Var.m53767a(EnumC9569vm.f58601e, C9383qm.m54743a(j12 ^ j13));
            o94Var.m53767a(EnumC9569vm.f58603f, C9383qm.m54743a(j14 ^ j15));
            o94Var.m53767a(EnumC9569vm.f58605g, C9383qm.m54743a(j16));
            long j23 = j17 ^ j18;
            o94Var.m53767a(EnumC9569vm.f58607h, C9383qm.m54743a(j23));
            o94Var.m53767a(EnumC9569vm.f58609i, C9383qm.m54743a(j19 ^ j20));
            o94Var.m53767a(EnumC9569vm.f58611j, C9421rn.m55158f(C9271nm.f53396b));
            o94Var.m53767a(EnumC9569vm.f58613k, C9421rn.m55158f(C9271nm.f53398d));
            o94Var.m53767a(EnumC9569vm.f58615l, C9421rn.m55158f(C9271nm.f53404j));
            o94Var.m53767a(EnumC9569vm.f58617m, C9421rn.m55158f(C9271nm.f53405k));
            o94Var.m53767a(EnumC9569vm.f58619n, C9421rn.m55158f(C9271nm.f53408n));
            o94Var.m53767a(EnumC9569vm.f58621o, C9421rn.m55158f(C9308om.f53959n));
            o94Var.m53767a(EnumC9569vm.f58622p, C9421rn.m55158f(C9271nm.f53400f));
            o94Var.m53767a(EnumC9569vm.f58623q, C9421rn.m55158f(C9271nm.f53401g));
            o94Var.m53767a(EnumC9569vm.f58624r, C9421rn.m55158f(C9271nm.f53402h));
            o94Var.m53767a(EnumC9569vm.f58625s, C9421rn.m55158f(C9271nm.f53403i));
            o94Var.m53767a(EnumC9569vm.f58626t, C9421rn.m55158f(C9308om.f53953h));
            o94Var.m53767a(EnumC9569vm.f58627u, C9421rn.m55158f(C9308om.f53955j));
            o94Var.m53767a(EnumC9569vm.f58629w, C9421rn.m55158f(C9271nm.f53409o));
            o94Var.m53767a(EnumC9569vm.f58630x, C9421rn.m55158f(C9271nm.f53410p));
            o94Var.m53767a(EnumC9569vm.f58631y, C9421rn.m55158f(C9271nm.f53413s));
            o94Var.m53767a(EnumC9569vm.f58632z, C9421rn.m55158f(C9271nm.f53414t));
            o94Var.m53767a(EnumC9569vm.f58567A, C9421rn.m55158f(C9271nm.f53415u));
            o94Var.m53767a(EnumC9569vm.f58568B, C9421rn.m55158f(C9271nm.f53416v));
            o94Var.m53767a(EnumC9569vm.f58569C, C9421rn.m55158f(C9308om.f53947b));
            o94Var.m53767a(EnumC9569vm.f58570D, C9421rn.m55158f(C9308om.f53949d));
            o94Var.m53767a(EnumC9569vm.f58571E, C9421rn.m55158f(C9308om.f53950e));
            o94Var.m53767a(EnumC9569vm.f58572F, C9421rn.m55158f(C9308om.f53951f));
            o94Var.m53767a(EnumC9569vm.f58573G, C9421rn.m55158f(C9308om.f53956k));
            o94Var.m53767a(EnumC9569vm.f58574H, C9421rn.m55158f(C9308om.f53957l));
            o94Var.m53767a(EnumC9569vm.f58575I, C9421rn.m55158f(C9308om.f53961p));
            o94Var.m53767a(EnumC9569vm.f58576J, C9421rn.m55158f(C9308om.f53962q));
            o94Var.m53767a(EnumC9569vm.f58577K, C9421rn.m55158f(C9308om.f53966u));
            o94Var.m53767a(EnumC9569vm.f58578L, C9421rn.m55158f(C9308om.f53967v));
            o94Var.m53767a(EnumC9569vm.f58579M, C9421rn.m55158f(C9420rm.f55681b));
            o94Var.m53767a(EnumC9569vm.f58580N, C9421rn.m55158f(C9420rm.f55683d));
            o94Var.m53767a(EnumC9569vm.f58587U, C9421rn.m55158f(C9420rm.f55684e));
            o94Var.m53767a(EnumC9569vm.f58581O, C9421rn.m55158f(C9420rm.f55689j));
            o94Var.m53767a(EnumC9569vm.f58582P, C9421rn.m55158f(C9420rm.f55690k));
            o94Var.m53767a(EnumC9569vm.f58583Q, C9421rn.m55158f(C9420rm.f55693n));
            o94Var.m53767a(EnumC9569vm.f58584R, C9421rn.m55158f(C9420rm.f55696q));
            o94Var.m53767a(EnumC9569vm.f58585S, C9421rn.m55158f(C9271nm.f53411q));
            o94Var.m53767a(EnumC9569vm.f58586T, C9421rn.m55158f(C9420rm.f55691l));
            o94Var.m53767a(EnumC9569vm.f58588V, C9421rn.m55158f(C9271nm.f53406l));
            o94Var.m53767a(EnumC9569vm.f58589W, C9421rn.m55158f(C9420rm.f55686g));
            o94Var.m53767a(EnumC9569vm.f58590X, C9421rn.m55158f(C9420rm.f55687h));
            o94Var.m53767a(EnumC9569vm.f58628v, C9421rn.m55158f(C9308om.f53954i));
            o94Var.m53767a(EnumC9569vm.f58591Y, C9421rn.m55158f(C9420rm.f55695p));
            o94Var.m53767a(EnumC9569vm.f58592Z, C9421rn.m55158f(C9308om.f53958m));
            o94Var.m53767a(EnumC9569vm.f58594a0, C9421rn.m55158f(C9420rm.f55694o));
            o94Var.m53767a(EnumC9569vm.f58596b0, C9421rn.m55158f(C9308om.f53948c));
            o94Var.m53767a(EnumC9569vm.f58598c0, C9421rn.m55158f(C9420rm.f55682c));
            o94Var.m53767a(EnumC9569vm.f58600d0, C9421rn.m55158f(C9271nm.f53412r));
            o94Var.m53767a(EnumC9569vm.f58602e0, C9421rn.m55158f(C9420rm.f55692m));
            o94Var.m53767a(EnumC9569vm.f58604f0, C9421rn.m55158f(C9271nm.f53399e));
            o94Var.m53767a(EnumC9569vm.f58606g0, C9421rn.m55158f(C9420rm.f55685f));
            o94Var.m53767a(EnumC9569vm.f58608h0, C9421rn.m55158f(C9308om.f53965t));
            o94Var.m53767a(EnumC9569vm.f58610i0, C9421rn.m55158f(C9271nm.f53397c));
            o94Var.m53767a(EnumC9569vm.f58612j0, C9421rn.m55158f(C9420rm.f55688i));
            o94Var.m53767a(EnumC9569vm.f58614k0, C9421rn.m55158f(C9308om.f53960o));
            o94Var.m53767a(EnumC9569vm.f58616l0, C9421rn.m55158f(C9271nm.f53407m));
            o94Var.m53767a(EnumC9569vm.f58618m0, C9421rn.m55158f(C9308om.f53963r));
            o94Var.m53767a(EnumC9569vm.f58620n0, C9421rn.m55158f(C9308om.f53952g));
            p94 p94VarM53769c = o94Var.m53769c();
            for (long j24 = j23; j24 >= (j21 ^ j22); j24 += j23) {
                EnumC9569vm enumC9569vm = (EnumC9569vm) map.get(Long.valueOf(j24));
                if (enumC9569vm == null) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(j24).length() + (i11 ^ i12));
                    sb2.append(strM55742a);
                    sb2.append(j24);
                    throw new C9159kn(sb2.toString());
                }
                this.f47008a.f52756b.m50767b((C9421rn) p94VarM53769c.get(enumC9569vm));
            }
            for (int i15 = i10; i15 < (i13 ^ i14); i15++) {
                this.f47008a.f52756b.m50767b(C9421rn.m55153a(null));
            }
            this.f47009b = true;
        } catch (C9012gn e10) {
            throw new C8861cm(EnumC8825bm.f44523b, e10);
        }
    }
}
