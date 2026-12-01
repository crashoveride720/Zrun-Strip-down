package com.google.android.gms.internal.ads;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Optional;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.nm */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C9271nm implements InterfaceC9122jn {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C9271nm f53396b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ C9271nm f53397c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ C9271nm f53398d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ C9271nm f53399e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ C9271nm f53400f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ C9271nm f53401g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ C9271nm f53402h;

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ C9271nm f53403i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ C9271nm f53404j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ C9271nm f53405k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ C9271nm f53406l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ C9271nm f53407m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ C9271nm f53408n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ C9271nm f53409o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ C9271nm f53410p;

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ C9271nm f53411q;

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ C9271nm f53412r;

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ C9271nm f53413s;

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ C9271nm f53414t;

    /* JADX INFO: renamed from: u */
    public static final /* synthetic */ C9271nm f53415u;

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ C9271nm f53416v;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53417a;

    static {
        int i10 = (((((~1272469786) & 1097507524) | 723881402) + ((1272469786 & 1078604356) | 746642480)) - (-1830851820)) ^ (1544617505 % 243268139);
        int i11 = (((((~1722060049) & 1087578905) | 70644109) + ((1722060049 & 1625428690) | 673239279)) - 1747544094) ^ (860516127 % 777720504);
        int i12 = (((((~168057522) & 567809569) | 2007585082) + ((168057522 & 1112917761) | 1200484666)) - (-1753249985)) ^ (1761250573 % 1089653714);
        int i13 = (((((~386839851) & 502322088) | 1879579687) + ((386839851 & 1341449096) | 1376723987)) - (-1804183292)) ^ (2118801173 % 1119399015);
        int i14 = (((((~627992393) & 399075139) | 1263590114) + ((627992393 & 1418280193) | 1644468862)) - (-1502362592)) ^ (1449228398 % 989241888);
        int i15 = (((((~1687776787) & 1627592001) | 771768986) + ((1687776787 & 1226806633) | 136094264)) - 1910482017) ^ (992028067 % 180785147);
        int i16 = (((((~1111088131) & 1881672142) | 1222111317) + ((1111088131 & 807995786) | 38123124)) - 1508183881) ^ (1348361729 % 788380902);
        f53416v = new C9271nm((((((~636453333) & 363983206) | 1075208291) + ((636453333 & 2146013964) | 1783382730)) - (-1139191409)) ^ (1564003050 % 99885196));
        f53415u = new C9271nm((((((~338346092) & 646267944) | 2030210865) + ((338346092 & 109431182) | 1768591350)) - (-956795148)) ^ (1912163036 % 671068506));
        f53414t = new C9271nm((((((~1374600938) & 269492393) | 962980710) + ((1374600938 & (-2079309685)) | (-1096234186))) - (-724963331)) ^ (1587992726 % 995234140));
        f53413s = new C9271nm(i16);
        f53412r = new C9271nm(i13);
        f53411q = new C9271nm(i14);
        C9271nm c9271nm = new C9271nm(i15);
        int i17 = (((((~406011017) & 1269108768) | 73167649) + ((406011017 & 2074166272) | 872470299)) - 1878158194) ^ (1615935710 % 639806732);
        int i18 = (((((~257675105) & 286888065) | 1680106172) + ((257675105 & 353998857) | 216033710)) - (-2120570644)) ^ (2033505236 % 29777560);
        int i19 = (((((~2137100237) & 243279585) | 1476690352) + ((2137100237 & 1182836297) | 1215531406)) - (-1785612177)) ^ (1251300606 % 959372260);
        int i20 = (((((~1280321648) & 1509448282) | 1074834725) + ((1280321648 & 434689663) | 67544101)) - 1396684682) ^ (1309383303 % 1129033333);
        int i21 = (((((~1635905385) & 436500164) | 1627617040) + ((1635905385 & 1527677388) | 1092341018)) - (-1251599253)) ^ (1253207672 % 570073850);
        int i22 = (((((~2058657199) & 1077280871) | 426331554) + ((2058657199 & 1242960213) | 260153146)) - 1453981149) ^ (711845894 % 404158660);
        int i23 = (((((~2077486715) & 1348527492) | 196553360) + ((2077486715 & 1547749134) | 218380923)) - 1621461405) ^ (1713258270 % 1573363368);
        int i24 = (((((~1194953865) & 541827704) | 1410336387) + ((1194953865 & 676044922) | 221517442)) - 2090845028) ^ (485560280 % 402724286);
        int i25 = (((((~1424268980) & 433259076) | 136627722) + ((1424268980 & 299303110) | 33824130)) - 448747429) ^ (1129566413 % 184803526);
        f53410p = c9271nm;
        f53409o = new C9271nm(i12);
        f53408n = new C9271nm(i17);
        f53407m = new C9271nm(i18);
        f53406l = new C9271nm(i19);
        f53405k = new C9271nm(i11);
        f53404j = new C9271nm(i20);
        f53403i = new C9271nm(i21);
        f53402h = new C9271nm(i22);
        f53401g = new C9271nm(i10);
        f53400f = new C9271nm(i23);
        f53399e = new C9271nm(i24);
        f53398d = new C9271nm(i25);
        f53397c = new C9271nm(1);
        f53396b = new C9271nm(0);
    }

    public /* synthetic */ C9271nm(int i10) {
        this.f53417a = i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:97:0x01e2 A[Catch: gn -> 0x0061, dn | fn -> 0x00f2, ClassNotFoundException -> 0x01f2, on -> 0x01f6, TryCatch #8 {dn | fn -> 0x00f2, blocks: (B:5:0x0036, B:9:0x0052, B:11:0x005a, B:16:0x0068, B:18:0x0071, B:32:0x00e3, B:19:0x007a, B:20:0x007f, B:21:0x0080, B:24:0x00a8, B:25:0x00ad, B:29:0x00b6, B:31:0x00be, B:35:0x00eb, B:36:0x00f0, B:37:0x00f1, B:42:0x0101, B:43:0x0111, B:45:0x0117, B:47:0x0125, B:49:0x012c, B:50:0x0133, B:53:0x014c, B:60:0x016b, B:65:0x0189, B:98:0x01e6, B:69:0x0194, B:73:0x019f, B:80:0x01b3, B:84:0x01be, B:88:0x01c9, B:92:0x01d4, B:96:0x01df, B:97:0x01e2, B:104:0x01fe, B:108:0x0215, B:118:0x0253, B:118:0x0253, B:124:0x027d, B:134:0x02af, B:136:0x02c5, B:137:0x02c7, B:139:0x02cc, B:143:0x02dd, B:145:0x02f5, B:146:0x02f8, B:150:0x0349, B:169:0x042c, B:171:0x0456, B:173:0x045d, B:176:0x0467, B:178:0x046d, B:182:0x048b, B:184:0x0491, B:185:0x04a6, B:188:0x04b1, B:207:0x04ff, B:213:0x052d, B:217:0x0550, B:221:0x059d, B:225:0x05ba, B:238:0x0601, B:242:0x0627, B:246:0x064a), top: B:251:0x000f }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        EnumC9717zl enumC9717zl;
        C9086in c9086in;
        C9421rn c9421rnM55153a;
        EnumC9717zl enumC9717zl2;
        int i10 = this.f53417a;
        long j10 = 1;
        Class<?> cls = Void.TYPE;
        int i11 = 0;
        try {
            try {
                try {
                    try {
                        switch (i10) {
                            case 0:
                                C9086in c9086in2 = ((C9234mn) obj).f52756b;
                                c9086in2.m50767b(C9421rn.m55154b(c9086in2.m50768c().m55165m() + c9086in2.m50768c().m55165m()));
                                return Optional.empty();
                            case 1:
                                C9086in c9086in3 = ((C9234mn) obj).f52756b;
                                c9086in3.m50767b(C9421rn.m55155c(c9086in3.m50768c().m55169q() + c9086in3.m50768c().m55169q()));
                                return Optional.empty();
                            case 2:
                                C9086in c9086in4 = ((C9234mn) obj).f52756b;
                                c9086in4.m50767b(C9421rn.m55156d(c9086in4.m50768c().m55166n().m56634d(c9086in4.m50768c().m55166n())));
                                return Optional.empty();
                            case 3:
                                C9234mn c9234mn = (C9234mn) obj;
                                try {
                                    long jM58729e = c9234mn.f52758d.m58729e();
                                    for (long j11 = 0; j11 < jM58729e; j11++) {
                                        c9234mn.f52756b.m50767b(C9421rn.m55153a(null));
                                    }
                                    return Optional.empty();
                                } catch (C9012gn unused) {
                                    enumC9717zl = EnumC9717zl.f61141b;
                                    return Optional.of(enumC9717zl);
                                }
                            case 4:
                                C9086in c9086in5 = ((C9234mn) obj).f52756b;
                                c9086in5.m50767b(C9421rn.m55154b(c9086in5.m50768c().m55165m() & c9086in5.m50768c().m55165m()));
                                return Optional.empty();
                            case 5:
                                long[] jArr = {916768482, 1259538933, 805446160, -15648283, -1266372608, 883303887, 6538657, 384868448, 102194872};
                                long j12 = jArr[0];
                                long j13 = jArr[1];
                                long j14 = jArr[2];
                                long j15 = jArr[3];
                                long j16 = jArr[4];
                                long j17 = jArr[5];
                                long j18 = jArr[6];
                                long j19 = jArr[7];
                                long j20 = j18 + (((((~j12) & j13) | j14) + ((j12 & j15) | j16)) - j17);
                                long j21 = j19 % 102194872;
                                C9086in c9086in6 = ((C9234mn) obj).f52756b;
                                c9086in6.m50767b(C9421rn.m55154b(c9086in6.m50768c().m55165m() ^ (j20 ^ j21)));
                                return Optional.empty();
                            case 6:
                                C9086in c9086in7 = ((C9234mn) obj).f52756b;
                                c9086in7.m50767b(C9421rn.m55154b(c9086in7.m50768c().m55165m() | c9086in7.m50768c().m55165m()));
                                return Optional.empty();
                            case 7:
                                C9086in c9086in8 = ((C9234mn) obj).f52756b;
                                c9086in8.m50767b(C9421rn.m55154b(c9086in8.m50768c().m55165m() ^ c9086in8.m50768c().m55165m()));
                                return Optional.empty();
                            case 8:
                                C9234mn c9234mn2 = (C9234mn) obj;
                                try {
                                    C9086in c9086in9 = c9234mn2.f52756b;
                                    long jM55165m = c9086in9.m50768c().m55165m();
                                    C8936en c8936en = c9234mn2.f52757c;
                                    C9718zm c9718zm = c9234mn2.f52758d;
                                    c8936en.m48775a(c9718zm.m58726b(), 0L, c9086in9.f49975b);
                                    c9718zm.m58725a(jM55165m);
                                    return Optional.empty();
                                } catch (C8862cn unused2) {
                                    enumC9717zl = EnumC9717zl.f61131C;
                                    return Optional.of(enumC9717zl);
                                } catch (C9644xm | C9681ym unused3) {
                                    enumC9717zl = EnumC9717zl.f61158s;
                                    return Optional.of(enumC9717zl);
                                }
                            case 9:
                                C9234mn c9234mn3 = (C9234mn) obj;
                                try {
                                    C9086in c9086in10 = c9234mn3.f52756b;
                                    long jM55165m2 = c9086in10.m50768c().m55165m();
                                    List listM55167o = c9086in10.m50768c().m55167o();
                                    int size = listM55167o.size();
                                    Object objM55161h = c9086in10.m50768c().m55161h();
                                    Object objM55164l = c9086in10.m50768c().m55164l();
                                    if (objM55164l instanceof Method) {
                                        Method method = (Method) objM55164l;
                                        Class<?>[] parameterTypes = method.getParameterTypes();
                                        if (parameterTypes.length == size) {
                                            Object[] objArr = new Object[size];
                                            if (objM55161h instanceof Constructor) {
                                                Class<?>[] parameterTypes2 = ((Constructor) objM55161h).getParameterTypes();
                                                int length = parameterTypes2.length;
                                                Object[] objArr2 = new Object[length];
                                                List listM55167o2 = ((C9421rn) listM55167o.get(0)).m55167o();
                                                if (listM55167o2.size() == length) {
                                                    int i12 = 0;
                                                    while (i12 < listM55167o2.size()) {
                                                        objArr2[i12] = ((C9421rn) listM55167o2.get(i12)).m55162i(parameterTypes2[i12]);
                                                        i12++;
                                                        i11 = i11;
                                                    }
                                                    objArr[i11] = objArr2;
                                                }
                                            } else {
                                                while (i11 < size) {
                                                    objArr[i11] = ((C9421rn) listM55167o.get(i11)).m55162i(parameterTypes[i11]);
                                                    i11++;
                                                }
                                            }
                                            try {
                                                Object objInvoke = method.invoke(objM55161h, objArr);
                                                if (method.getReturnType() == Void.class || method.getReturnType() == cls) {
                                                    c9086in = c9234mn3.f52756b;
                                                    c9421rnM55153a = C9421rn.m55153a(0);
                                                } else {
                                                    c9086in = c9234mn3.f52756b;
                                                    c9421rnM55153a = jM55165m2 != 0 ? C9421rn.m55159g(objInvoke) : C9421rn.m55153a(objInvoke);
                                                }
                                                c9086in.m50767b(c9421rnM55153a);
                                                return Optional.empty();
                                            } catch (Throwable unused4) {
                                                enumC9717zl = EnumC9717zl.f61157r;
                                                return Optional.of(enumC9717zl);
                                            }
                                        }
                                    }
                                    return Optional.of(EnumC9717zl.f61156q);
                                } catch (C9309on unused5) {
                                    enumC9717zl = EnumC9717zl.f61156q;
                                }
                                break;
                            case 10:
                                int i13 = ((((~2084546560) & 73475461) | 438076064) + ((2084546560 & 611428101) | 2023412224)) - (-1830321789);
                                int i14 = 1073781763 % 1003463633;
                                int i15 = ((((~461273879) & 107429921) | 378966045) + ((461273879 & 283197472) | 1937909388)) - 2133058944;
                                int i16 = 1917305981 % 575705360;
                                C9234mn c9234mn4 = (C9234mn) obj;
                                C9086in c9086in11 = c9234mn4.f52756b;
                                int intExact = Math.toIntExact(c9086in11.m50768c().m55165m());
                                C9532um c9532umM55166n = c9086in11.m50768c().m55166n();
                                C9532um c9532umM55166n2 = c9086in11.m50768c().m55166n();
                                if (c9532umM55166n.f58012a.length != (i13 ^ i14)) {
                                    return Optional.of(EnumC9717zl.f61137I);
                                }
                                int[] iArr = new int[i15 ^ i16];
                                ByteBuffer.wrap(c9532umM55166n.m56631a()).asIntBuffer().get(iArr);
                                C9233mm c9233mm = new C9233mm(intExact, iArr);
                                int i17 = ((((~1183912267) & 781500673) | 1683555012) + ((1183912267 & 180666625) | 541077750)) - (-1949988574);
                                int i18 = 1527793660 % 245277883;
                                int i19 = ((((~95266356) & 568641509) | 183483904) + ((95266356 & 553669093) | 504469010)) - 874379764;
                                int i20 = 2026478004 % 1659239833;
                                byte[] bArrM56631a = c9532umM55166n2.m56631a();
                                int i21 = (((((~1787189168) & 1360184381) | 611517270) + ((1787189168 & 1426637867) | 612056018)) - 1771476931) ^ (1821115873 % 1010014811);
                                byte[] bArr = new byte[i21];
                                int i22 = 0;
                                while (i22 < bArrM56631a.length) {
                                    if (i22 % i21 == 0) {
                                        c9233mm.m52933a(i22 >>> (i17 ^ i18), bArr);
                                    } else if (i22 == 0) {
                                        i22 = 0;
                                        c9233mm.m52933a(i22 >>> (i17 ^ i18), bArr);
                                    }
                                    int i23 = i19 ^ i20;
                                    bArrM56631a[i22] = (byte) (((bArrM56631a[i22] ^ bArr[i22 % i21]) << i23) >> i23);
                                    i22++;
                                }
                                c9234mn4.f52756b.m50767b(C9421rn.m55156d(C9532um.m56627e(bArrM56631a)));
                                return Optional.empty();
                            case 11:
                                C9086in c9086in12 = ((C9234mn) obj).f52756b;
                                double dM55169q = c9086in12.m50768c().m55169q();
                                double dM55169q2 = c9086in12.m50768c().m55169q();
                                if (dM55169q == 0.0d) {
                                    enumC9717zl2 = EnumC9717zl.f61135G;
                                    return Optional.of(enumC9717zl2);
                                }
                                c9086in12.m50767b(C9421rn.m55155c(dM55169q2 / dM55169q));
                                return Optional.empty();
                            case 12:
                                C9086in c9086in13 = ((C9234mn) obj).f52756b;
                                long jM55165m3 = c9086in13.m50768c().m55165m();
                                long jM55165m4 = c9086in13.m50768c().m55165m();
                                if (jM55165m3 == 0) {
                                    enumC9717zl2 = EnumC9717zl.f61135G;
                                    return Optional.of(enumC9717zl2);
                                }
                                c9086in13.m50767b(C9421rn.m55154b(jM55165m4 / jM55165m3));
                                return Optional.empty();
                            case 13:
                                try {
                                    ((C9234mn) obj).f52756b.m50768c();
                                    return Optional.empty();
                                } catch (C8974fn unused6) {
                                    enumC9717zl = EnumC9717zl.f61130B;
                                    return Optional.of(enumC9717zl);
                                }
                            case 14:
                                C9234mn c9234mn5 = (C9234mn) obj;
                                long jM55165m5 = c9234mn5.f52756b.m50768c().m55165m();
                                C9086in c9086in14 = c9234mn5.f52756b;
                                c9086in14.m50767b(C9421rn.m55160j(c9086in14.m50769d(jM55165m5)));
                                return Optional.empty();
                            case 15:
                                C9234mn c9234mn6 = (C9234mn) obj;
                                long jM55165m6 = c9234mn6.f52757c.m48776b().f44597b + c9234mn6.f52756b.m50768c().m55165m();
                                C9086in c9086in15 = c9234mn6.f52756b;
                                c9086in15.m50767b(C9421rn.m55160j(c9086in15.m50769d(-jM55165m6)));
                                return Optional.empty();
                            case 16:
                                C9234mn c9234mn7 = (C9234mn) obj;
                                long jM58729e2 = c9234mn7.f52757c.m48776b().f44597b + c9234mn7.f52758d.m58729e();
                                C9086in c9086in16 = c9234mn7.f52756b;
                                c9086in16.m50767b(C9421rn.m55160j(c9086in16.m50769d(-jM58729e2)));
                                return Optional.empty();
                            case 17:
                                try {
                                    C9086in c9086in17 = ((C9234mn) obj).f52756b;
                                    if (new C9272nn(true).compare(c9086in17.m50768c(), c9086in17.m50768c()) != 0) {
                                        j10 = 0;
                                    }
                                    c9086in17.m50767b(C9421rn.m55154b(j10));
                                    return Optional.empty();
                                } catch (IllegalArgumentException unused7) {
                                    enumC9717zl = EnumC9717zl.f61144e;
                                    return Optional.of(enumC9717zl);
                                }
                            case 18:
                                try {
                                    C9086in c9086in18 = ((C9234mn) obj).f52756b;
                                    String strM56633c = c9086in18.m50768c().m55166n().m56633c();
                                    switch (strM56633c.hashCode()) {
                                        case -1325958191:
                                            if (strM56633c.equals("double")) {
                                                cls = Double.TYPE;
                                            } else {
                                                cls = Class.forName(strM56633c);
                                            }
                                            break;
                                        case 104431:
                                            if (strM56633c.equals("int")) {
                                                cls = Integer.TYPE;
                                            } else {
                                                cls = Class.forName(strM56633c);
                                            }
                                            break;
                                        case 3039496:
                                            if (strM56633c.equals("byte")) {
                                                cls = Byte.TYPE;
                                            } else {
                                                cls = Class.forName(strM56633c);
                                            }
                                            break;
                                        case 3052374:
                                            if (strM56633c.equals("char")) {
                                                cls = Character.TYPE;
                                            } else {
                                                cls = Class.forName(strM56633c);
                                            }
                                            break;
                                        case 3327612:
                                            if (strM56633c.equals("long")) {
                                                cls = Long.TYPE;
                                            } else {
                                                cls = Class.forName(strM56633c);
                                            }
                                            break;
                                        case 3625364:
                                            if (!strM56633c.equals("void")) {
                                                cls = Class.forName(strM56633c);
                                            }
                                            break;
                                        case 64711720:
                                            if (strM56633c.equals("boolean")) {
                                                cls = Boolean.TYPE;
                                            } else {
                                                cls = Class.forName(strM56633c);
                                            }
                                            break;
                                        case 97526364:
                                            if (strM56633c.equals("float")) {
                                                cls = Float.TYPE;
                                            } else {
                                                cls = Class.forName(strM56633c);
                                            }
                                            break;
                                        case 109413500:
                                            if (strM56633c.equals("short")) {
                                                cls = Short.TYPE;
                                            } else {
                                                cls = Class.forName(strM56633c);
                                            }
                                            break;
                                        default:
                                            cls = Class.forName(strM56633c);
                                            break;
                                    }
                                    c9086in18.m50767b(C9421rn.m55153a(cls));
                                    return Optional.empty();
                                } catch (C9309on unused8) {
                                    enumC9717zl = EnumC9717zl.f61152m;
                                    return Optional.of(enumC9717zl);
                                } catch (ClassNotFoundException unused9) {
                                    enumC9717zl = EnumC9717zl.f61153n;
                                    return Optional.of(enumC9717zl);
                                }
                            case 19:
                                try {
                                    C9086in c9086in19 = ((C9234mn) obj).f52756b;
                                    List listM55167o3 = c9086in19.m50768c().m55167o();
                                    Class<?>[] clsArr = new Class[listM55167o3.size()];
                                    while (i11 < listM55167o3.size()) {
                                        Object objM55164l2 = ((C9421rn) listM55167o3.get(i11)).m55164l();
                                        if (!(objM55164l2 instanceof Class)) {
                                            return Optional.of(EnumC9717zl.f61154o);
                                        }
                                        clsArr[i11] = (Class) objM55164l2;
                                        i11++;
                                    }
                                    String strM56633c2 = c9086in19.m50768c().m55166n().m56633c();
                                    Object objM55164l3 = c9086in19.m50768c().m55164l();
                                    if (!(objM55164l3 instanceof Class)) {
                                        return Optional.of(EnumC9717zl.f61154o);
                                    }
                                    c9086in19.m50767b(C9421rn.m55153a(((Class) objM55164l3).getMethod(strM56633c2, clsArr)));
                                    return Optional.empty();
                                } catch (C9309on unused10) {
                                    enumC9717zl = EnumC9717zl.f61154o;
                                    return Optional.of(enumC9717zl);
                                } catch (NoSuchMethodException unused11) {
                                    enumC9717zl = EnumC9717zl.f61155p;
                                    return Optional.of(enumC9717zl);
                                } catch (SecurityException unused12) {
                                    enumC9717zl = EnumC9717zl.f61132D;
                                    return Optional.of(enumC9717zl);
                                }
                            default:
                                int i24 = ((((~306851320) & 2040670728) | 1372152390) + ((306851320 & (-1473639347)) | (-2036492681))) - 244167092;
                                int i25 = 1764892438 % 764851988;
                                C9086in c9086in20 = ((C9234mn) obj).f52756b;
                                long jM55165m7 = c9086in20.m50768c().m55165m();
                                C9421rn c9421rnM50768c = c9086in20.m50768c();
                                C9421rn c9421rnM50768c2 = c9086in20.m50768c();
                                int i26 = c9421rnM50768c2.f55710g;
                                int i27 = (i24 ^ i25) + i26;
                                if (i26 == 0) {
                                    throw null;
                                }
                                if (i27 == 3) {
                                    C9532um c9532umM55166n3 = c9421rnM50768c2.m55166n();
                                    int i28 = ((((~284327308) & 44384696) | 1708231444) + ((284327308 & 1647591593) | 1951966997)) - (-1088446899);
                                    int i29 = 2085308422 % 531900034;
                                    if (jM55165m7 < 0) {
                                        jM55165m7 += (long) c9532umM55166n3.f58012a.length;
                                    }
                                    if (c9421rnM50768c.f55710g != (i28 ^ i29)) {
                                        throw new C9309on();
                                    }
                                    if (jM55165m7 >= 0 && jM55165m7 < c9532umM55166n3.f58012a.length) {
                                        char cCharAt = c9532umM55166n3.m56633c().charAt((int) jM55165m7);
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(cCharAt).length());
                                        sb2.append(cCharAt);
                                        c9421rnM50768c = C9421rn.m55156d(C9532um.m56628f(sb2.toString()));
                                    }
                                } else {
                                    if (i27 != 4) {
                                        throw new C9309on();
                                    }
                                    List listM55167o4 = c9421rnM50768c2.m55167o();
                                    if (jM55165m7 < 0) {
                                        jM55165m7 += (long) listM55167o4.size();
                                    }
                                    if (jM55165m7 >= 0 && jM55165m7 < listM55167o4.size()) {
                                        c9421rnM50768c = (C9421rn) listM55167o4.get((int) jM55165m7);
                                    }
                                }
                                c9086in20.m50767b(c9421rnM50768c);
                                return Optional.empty();
                        }
                    } catch (C9309on | C9607wm | C9681ym unused13) {
                        enumC9717zl = EnumC9717zl.f61165z;
                    }
                } catch (C8900dn | C8974fn unused14) {
                    enumC9717zl = EnumC9717zl.f61164y;
                }
            } catch (C8974fn unused15) {
                enumC9717zl = EnumC9717zl.f61146g;
            }
        } catch (C9012gn e10) {
            throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e10);
        }
    }
}
