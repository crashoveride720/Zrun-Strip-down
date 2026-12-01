package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.om */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C9308om implements InterfaceC9122jn {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C9308om f53947b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ C9308om f53948c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ C9308om f53949d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ C9308om f53950e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ C9308om f53951f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ C9308om f53952g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ C9308om f53953h;

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ C9308om f53954i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ C9308om f53955j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ C9308om f53956k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ C9308om f53957l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ C9308om f53958m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ C9308om f53959n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ C9308om f53960o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ C9308om f53961p;

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ C9308om f53962q;

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ C9308om f53963r;

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ C9308om f53964s;

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ C9308om f53965t;

    /* JADX INFO: renamed from: u */
    public static final /* synthetic */ C9308om f53966u;

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ C9308om f53967v;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53968a;

    static {
        int i10 = (((((~574682290) & 203332142) | 828655825) + ((574682290 & 488280686) | 1367367889)) - 2039730118) ^ (1891066487 % 382926234);
        int i11 = (((((~138700754) & 1311190796) | 1098494210) + ((138700754 & 235277837) | 2126145)) - 1303500118) ^ (631340353 % 54449299);
        int i12 = (((((~429857344) & 761470753) | 244716435) + ((429857344 & 862030880) | 1585885407)) - (-1912977126)) ^ (1209597698 % 1200977805);
        int i13 = (((((~353056618) & 587352576) | 1209239528) + ((353056618 & 1728108930) | 1420269559)) - (-1847305937)) ^ (1896236448 % 1127167744);
        int i14 = (((((~899633766) & 123837830) | 368257288) + ((899633766 & 167810182) | 1023429240)) - 1335244442) ^ (2104001379 % 2013966848);
        int i15 = (((((~1451163042) & 1144033732) | 979119168) + ((1451163042 & 1142985108) | 17523737)) - 1635219142) ^ (1178835412 % 674426555);
        int i16 = (((((~2129768394) & 1627076842) | 1930240353) + ((2129768394 & 384997514) | 369722160)) - (-1995771891)) ^ (1450967523 % 42186306);
        f53967v = new C9308om((((((~880944650) & 1717883648) | 10231720) + ((880944650 & 1718140932) | 277359766)) - 1470954277) ^ (2122533302 % 1588279465));
        f53966u = new C9308om((((((~2105342203) & 63587109) | 1700430907) + ((2105342203 & 42025732) | 358031402)) - 2053339984) ^ (1059789835 % 1012707329));
        f53965t = new C9308om((((((~217704412) & 144255288) | 1174857666) + ((217704412 & 1788447288) | 1667270208)) - (-1441824169)) ^ (1234644696 % 220282619));
        f53964s = new C9308om(i16);
        f53963r = new C9308om(i13);
        f53962q = new C9308om(i14);
        C9308om c9308om = new C9308om(i15);
        int i17 = (((((~363159161) & 562794784) | 672605403) + ((363159161 & 25727904) | 2081572569)) - (-1616076716)) ^ (912078408 % 135177290);
        int i18 = (((((~1362243428) & 18451060) | 1179867339) + ((1362243428 & 558662325) | 550966467)) - 1623872455) ^ (1106211926 % 327305250);
        int i19 = (((((~1725362297) & 1360741300) | 1109702041) + ((1725362297 & 354116135) | 1147188355)) - (-1834394863)) ^ (1760481135 % 279527351);
        int i20 = (((((~167368542) & 67146177) | 1656237739) + ((167368542 & 1145098568) | 1113671327)) - (-1733089599)) ^ (1999038585 % 574620392);
        int i21 = (((((~1855103807) & 659964675) | 1290440236) + ((1855103807 & 588562691) | 482511980)) - 1987315200) ^ (988506952 % 614340012);
        int i22 = (((((~309667127) & 3230344) | 101519449) + ((309667127 & 607439488) | 793023522)) - 846909944) ^ (1953534826 % 1902736997);
        int i23 = (((((~682736626) & 1985796848) | 208315317) + ((682736626 & 1922324801) | 8464129)) - 2089727599) ^ (649022765 % 608034986);
        int i24 = (((((~2068224547) & 575179716) | 1587938398) + ((2068224547 & 1013484418) | 1605526586)) - (-1152499266)) ^ (1603386966 % 1010764797);
        int i25 = (((((~1281944976) & 1463473736) | 847256033) + ((1281944976 & 1698424328) | 948255187)) - (-1974214194)) ^ (1727952741 % 1091714937);
        f53961p = c9308om;
        f53960o = new C9308om(i12);
        f53959n = new C9308om(i17);
        f53958m = new C9308om(i18);
        f53957l = new C9308om(i19);
        f53956k = new C9308om(i11);
        f53955j = new C9308om(i20);
        f53954i = new C9308om(i21);
        f53953h = new C9308om(i22);
        f53952g = new C9308om(i10);
        f53951f = new C9308om(i23);
        f53950e = new C9308om(i24);
        f53949d = new C9308om(i25);
        f53948c = new C9308om(1);
        f53947b = new C9308om(0);
    }

    public /* synthetic */ C9308om(int i10) {
        this.f53968a = i10;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        EnumC9717zl enumC9717zl;
        long j10 = 1;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        switch (this.f53968a) {
                                            case 0:
                                                C9234mn c9234mn = (C9234mn) obj;
                                                C9086in c9086in = c9234mn.f52756b;
                                                long jM55165m = c9086in.m50768c().m55165m();
                                                if (c9086in.m50768c().m55165m() != 0) {
                                                    c9234mn.f52758d.m58725a(jM55165m);
                                                }
                                                return Optional.empty();
                                            case 1:
                                                try {
                                                    C9086in c9086in2 = ((C9234mn) obj).f52756b;
                                                    long jM55165m2 = c9086in2.m50768c().m55165m();
                                                    C9421rn c9421rnM50768c = c9086in2.m50768c();
                                                    C9421rn c9421rnM50768c2 = c9086in2.m50768c();
                                                    List listM55167o = c9421rnM50768c2.m55167o();
                                                    if (jM55165m2 < 0) {
                                                        jM55165m2 += (long) (listM55167o.size() + 1);
                                                    }
                                                    if (jM55165m2 < 0 || jM55165m2 >= listM55167o.size() + 1) {
                                                        throw new C9347pn();
                                                    }
                                                    listM55167o.add((int) jM55165m2, c9421rnM50768c);
                                                    c9086in2.m50767b(c9421rnM50768c2);
                                                    return Optional.empty();
                                                } catch (C9347pn unused) {
                                                    enumC9717zl = EnumC9717zl.f61138J;
                                                }
                                                break;
                                            case 2:
                                                C9234mn c9234mn2 = (C9234mn) obj;
                                                C9086in c9086in3 = c9234mn2.f52756b;
                                                long jM55165m3 = c9086in3.m50768c().m55165m();
                                                if (c9086in3.m50768c().m55165m() == 0) {
                                                    c9234mn2.f52758d.m58725a(jM55165m3);
                                                }
                                                return Optional.empty();
                                            case 3:
                                                C9086in c9086in4 = ((C9234mn) obj).f52756b;
                                                c9086in4.m50767b(C9421rn.m55154b(c9086in4.m50768c().m55167o().size()));
                                                return Optional.empty();
                                            case 4:
                                                C9086in c9086in5 = ((C9234mn) obj).f52756b;
                                                c9086in5.m50767b(C9421rn.m55154b(c9086in5.m50768c().m55166n().f58012a.length));
                                                return Optional.empty();
                                            case 5:
                                                C9086in c9086in6 = ((C9234mn) obj).f52756b;
                                                c9086in6.m50767b(C9421rn.m55155c(Math.log(c9086in6.m50768c().m55169q())));
                                                return Optional.empty();
                                            case 6:
                                                C9086in c9086in7 = ((C9234mn) obj).f52756b;
                                                long jM55165m4 = c9086in7.m50768c().m55165m();
                                                long jM55165m5 = c9086in7.m50768c().m55165m();
                                                if (jM55165m4 == 0 || jM55165m5 == 0) {
                                                    j10 = 0;
                                                }
                                                c9086in7.m50767b(C9421rn.m55154b(j10));
                                                return Optional.empty();
                                            case 7:
                                                C9086in c9086in8 = ((C9234mn) obj).f52756b;
                                                if (c9086in8.m50768c().m55165m() != 0) {
                                                    j10 = 0;
                                                }
                                                c9086in8.m50767b(C9421rn.m55154b(j10));
                                                return Optional.empty();
                                            case 8:
                                                C9086in c9086in9 = ((C9234mn) obj).f52756b;
                                                long jM55165m6 = c9086in9.m50768c().m55165m();
                                                long jM55165m7 = c9086in9.m50768c().m55165m();
                                                if (jM55165m6 == 0 && jM55165m7 == 0) {
                                                    j10 = 0;
                                                }
                                                c9086in9.m50767b(C9421rn.m55154b(j10));
                                                return Optional.empty();
                                            case 9:
                                                C9234mn c9234mn3 = (C9234mn) obj;
                                                C9086in c9086in10 = c9234mn3.f52756b;
                                                try {
                                                    int iCompare = new C9272nn(false).compare(c9086in10.m50768c(), c9086in10.m50768c());
                                                    C9086in c9086in11 = c9234mn3.f52756b;
                                                    if (iCompare >= 0) {
                                                        j10 = 0;
                                                    }
                                                    c9086in11.m50767b(C9421rn.m55154b(j10));
                                                    return Optional.empty();
                                                } catch (IllegalArgumentException unused2) {
                                                    return Optional.of(EnumC9717zl.f61144e);
                                                }
                                            case 10:
                                                int[] iArr = {1944216249, 348137722, 926438168, 13122018, 1882968836, -1273372307, 246144337, 1723705710, 1677157265};
                                                int i10 = iArr[0];
                                                int i11 = iArr[1];
                                                int i12 = iArr[2];
                                                int i13 = iArr[3];
                                                int i14 = iArr[4];
                                                int i15 = iArr[5];
                                                int i16 = iArr[6];
                                                int i17 = iArr[7];
                                                int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
                                                int i19 = i17 % 1677157265;
                                                C9234mn c9234mn4 = (C9234mn) obj;
                                                try {
                                                    C9086in c9086in12 = c9234mn4.f52756b;
                                                    long jM55165m8 = c9086in12.m50768c().m55165m();
                                                    C8973fm c8973fm = c9234mn4.f52755a;
                                                    C9086in c9086in13 = new C9086in(i19 ^ i18);
                                                    for (int i20 = 0; i20 < c9086in12.f49975b; i20++) {
                                                        try {
                                                            c9086in13.m50767b(C9421rn.m55160j((C9421rn) c9086in12.f49974a.get(i20)));
                                                        } catch (C9012gn e10) {
                                                            throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e10);
                                                        }
                                                    }
                                                    C9718zm c9718zm = c9234mn4.f52758d;
                                                    new C9234mn(c8973fm, c9086in13, new C9718zm(c9718zm.f61174b, c9718zm.f61173a, c9718zm.f61175c.zzc(), c9718zm.f61176d)).f52758d.m58725a(jM55165m8);
                                                    c9086in12.m50767b(C9421rn.m55153a(new C9383qm()));
                                                    return Optional.empty();
                                                } catch (C9644xm | C9681ym unused3) {
                                                    enumC9717zl = EnumC9717zl.f61160u;
                                                }
                                                break;
                                            case 11:
                                                try {
                                                    C9086in c9086in14 = ((C9234mn) obj).f52756b;
                                                    c9086in14.m50767b(C9421rn.m55153a(c9086in14.m50768c().m55162i((Class) c9086in14.m50768c().m55164l())));
                                                    return Optional.empty();
                                                } catch (C9309on unused4) {
                                                    enumC9717zl = EnumC9717zl.f61156q;
                                                }
                                                break;
                                            case 12:
                                                C9086in c9086in15 = ((C9234mn) obj).f52756b;
                                                long jM55165m9 = c9086in15.m50768c().m55165m();
                                                long jM55165m10 = c9086in15.m50768c().m55165m();
                                                if (jM55165m9 == 0) {
                                                    return Optional.of(EnumC9717zl.f61135G);
                                                }
                                                c9086in15.m50767b(C9421rn.m55154b(jM55165m10 % jM55165m9));
                                                return Optional.empty();
                                            case 13:
                                                C9086in c9086in16 = ((C9234mn) obj).f52756b;
                                                c9086in16.m50767b(C9421rn.m55155c(c9086in16.m50768c().m55169q() * c9086in16.m50768c().m55169q()));
                                                return Optional.empty();
                                            case 14:
                                                C9086in c9086in17 = ((C9234mn) obj).f52756b;
                                                c9086in17.m50767b(C9421rn.m55154b(c9086in17.m50768c().m55165m() * c9086in17.m50768c().m55165m()));
                                                return Optional.empty();
                                            case 15:
                                                C9086in c9086in18 = ((C9234mn) obj).f52756b;
                                                long jM55165m11 = c9086in18.m50768c().m55165m();
                                                ArrayList arrayList = new ArrayList();
                                                for (long j11 = 0; j11 < jM55165m11; j11++) {
                                                    arrayList.add(c9086in18.m50768c());
                                                }
                                                Collections.reverse(arrayList);
                                                c9086in18.m50767b(C9421rn.m55157e(arrayList));
                                                return Optional.empty();
                                            case 16:
                                                C9086in c9086in19 = ((C9234mn) obj).f52756b;
                                                c9086in19.m50767b(C9421rn.m55155c(Math.pow(c9086in19.m50768c().m55169q(), c9086in19.m50768c().m55169q())));
                                                return Optional.empty();
                                            case 17:
                                                ((C9234mn) obj).f52756b.m50767b(C9421rn.m55153a(null));
                                                return Optional.empty();
                                            case 18:
                                                C9234mn c9234mn5 = (C9234mn) obj;
                                                ByteBuffer byteBufferWrap = ByteBuffer.wrap(c9234mn5.f52758d.m58730f((((((~1201162069L) & 403189074) | 1043752718) + ((1201162069 & 95979632) | 900760100)) - 1766798336) ^ (507611410 % 329370448)).m56631a());
                                                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                                                c9234mn5.f52756b.m50767b(C9421rn.m55155c(Double.longBitsToDouble(byteBufferWrap.getLong())));
                                                return Optional.empty();
                                            case 19:
                                                C9234mn c9234mn6 = (C9234mn) obj;
                                                c9234mn6.f52756b.m50767b(C9421rn.m55154b(c9234mn6.f52758d.m58729e()));
                                                return Optional.empty();
                                            default:
                                                long j12 = ((((~346030096L) & 203234088) | 575197286) + ((346030096 & 2352425736L) | 2745332883L)) - 1505840317;
                                                long j13 = 1246101662 % 372004513;
                                                long j14 = ((((~1810821955L) & 1747262537) | 563863662) + ((1810821955 & 1295301633) | 94020008)) - 1690999106;
                                                long j15 = 1675644664 % 749217043;
                                                C9234mn c9234mn7 = (C9234mn) obj;
                                                C9718zm c9718zm2 = c9234mn7.f52758d;
                                                long jM58729e = c9718zm2.m58729e();
                                                if (jM58729e >= 0 && jM58729e <= (j12 ^ j13)) {
                                                    if (((j14 ^ j15) & jM58729e) != 0) {
                                                        return Optional.of(EnumC9717zl.f61145f);
                                                    }
                                                    c9234mn7.f52756b.m50767b(C9421rn.m55156d(c9718zm2.m58730f(jM58729e)));
                                                    return Optional.empty();
                                                }
                                                return Optional.of(EnumC9717zl.f61129A);
                                        }
                                    } catch (C9012gn unused5) {
                                        enumC9717zl = EnumC9717zl.f61141b;
                                    }
                                } catch (C9607wm unused6) {
                                    enumC9717zl = EnumC9717zl.f61133E;
                                }
                            } catch (C9644xm | C9681ym unused7) {
                                enumC9717zl = EnumC9717zl.f61149j;
                            }
                        } catch (C9681ym unused8) {
                            enumC9717zl = EnumC9717zl.f61129A;
                        }
                    } catch (C8974fn unused9) {
                        enumC9717zl = EnumC9717zl.f61164y;
                    }
                } catch (C9644xm e11) {
                    e = e11;
                    throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e);
                }
            } catch (C9309on unused10) {
                enumC9717zl = EnumC9717zl.f61165z;
            }
        } catch (C9012gn e12) {
            e = e12;
            throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e);
        }
        return Optional.of(enumC9717zl);
    }
}
