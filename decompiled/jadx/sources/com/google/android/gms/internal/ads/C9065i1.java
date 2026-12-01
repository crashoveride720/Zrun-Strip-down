package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.p055ar.base.MsgField;
import com.baidu.tts.tools.SharedPreferencesUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.i1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9065i1 implements InterfaceC8914e1, ni5 {

    /* JADX INFO: renamed from: n */
    public static final m94 f49571n = m94.m52739v(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* JADX INFO: renamed from: o */
    public static final m94 f49572o = m94.m52739v(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* JADX INFO: renamed from: p */
    public static final m94 f49573p = m94.m52739v(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* JADX INFO: renamed from: q */
    public static final m94 f49574q = m94.m52739v(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* JADX INFO: renamed from: r */
    public static final m94 f49575r = m94.m52739v(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* JADX INFO: renamed from: s */
    public static final m94 f49576s = m94.m52739v(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* JADX INFO: renamed from: t */
    @SuppressLint({"NonFinalStaticField", "StaticFieldLeak"})
    public static C9065i1 f49577t;

    /* JADX INFO: renamed from: a */
    public final Context f49578a;

    /* JADX INFO: renamed from: b */
    public final p94 f49579b;

    /* JADX INFO: renamed from: c */
    public final C8804b1 f49580c;

    /* JADX INFO: renamed from: d */
    public final C9585w1 f49581d;

    /* JADX INFO: renamed from: e */
    public int f49582e;

    /* JADX INFO: renamed from: f */
    public long f49583f;

    /* JADX INFO: renamed from: g */
    public long f49584g;

    /* JADX INFO: renamed from: h */
    public long f49585h;

    /* JADX INFO: renamed from: i */
    public long f49586i;

    /* JADX INFO: renamed from: j */
    public long f49587j;

    /* JADX INFO: renamed from: k */
    public long f49588k;

    /* JADX INFO: renamed from: l */
    public int f49589l;

    /* JADX INFO: renamed from: m */
    public String f49590m;

    public /* synthetic */ C9065i1(Context context, Map map, int i10, zp1 zp1Var, boolean z10, InterfaceC9027h1 interfaceC9027h1, byte[] bArr) {
        this.f49578a = context == null ? null : context.getApplicationContext();
        this.f49579b = p94.m54188c(map);
        this.f49580c = new C8804b1();
        this.f49581d = new C9585w1(2000);
        if (context == null) {
            this.f49589l = 0;
            this.f49587j = 1000000L;
            return;
        }
        fk2 fk2VarM49326a = fk2.m49326a(context);
        int iM49328c = fk2VarM49326a.m49328c();
        this.f49589l = iM49328c;
        this.f49587j = m50558f(iM49328c);
        fk2VarM49326a.m49327b(new zd2() { // from class: com.google.android.gms.internal.ads.g1
            @Override // com.google.android.gms.internal.ads.zd2
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo49538a(int i11) {
                this.f47826a.m50557d(i11);
            }
        }, si1.m55700a());
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C9065i1 m50553c(Context context) {
        try {
            if (f49577t == null) {
                Context applicationContext = context == null ? null : context.getApplicationContext();
                zp1 zp1Var = zp1.f61197a;
                HashMap map = new HashMap(8);
                map.put(0, 1000000L);
                map.put(2, -9223372036854775807L);
                map.put(3, -9223372036854775807L);
                map.put(4, -9223372036854775807L);
                map.put(5, -9223372036854775807L);
                map.put(10, -9223372036854775807L);
                map.put(9, -9223372036854775807L);
                map.put(7, -9223372036854775807L);
                f49577t = new C9065i1(applicationContext, map, 2000, zp1Var, true, null, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f49577t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x003d A[Catch: all -> 0x000b, TryCatch #0 {all -> 0x000b, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000f, B:15:0x001a, B:17:0x001e, B:19:0x0024, B:21:0x002e, B:23:0x0038, B:25:0x0049, B:24:0x003d, B:26:0x004b, B:28:0x005a, B:30:0x0061, B:34:0x006d, B:40:0x007b, B:41:0x0082), top: B:48:0x0001 }] */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final synchronized void m50557d(int i10) {
        int i11;
        long j10;
        String strM53736b;
        TelephonyManager telephonyManager;
        try {
            if (this.f49589l != i10 || this.f49590m == null) {
                this.f49589l = i10;
                if (i10 != 1 && i10 != 0 && i10 != 8) {
                    if (this.f49590m == null) {
                        Context context = this.f49578a;
                        String str = m93.f52494a;
                        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                            strM53736b = o54.m53736b(Locale.getDefault().getCountry());
                        } else {
                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                            if (TextUtils.isEmpty(networkCountryIso)) {
                                strM53736b = o54.m53736b(Locale.getDefault().getCountry());
                            } else {
                                strM53736b = o54.m53736b(networkCountryIso);
                            }
                        }
                        this.f49590m = strM53736b;
                    }
                    this.f49587j = m50558f(i10);
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    int i12 = this.f49582e > 0 ? (int) (jElapsedRealtime - this.f49583f) : 0;
                    long j11 = this.f49584g;
                    long j12 = this.f49587j;
                    if (i12 == 0) {
                        if (j11 != 0) {
                            i11 = 0;
                        } else if (j12 != this.f49588k) {
                            i11 = 0;
                            j10 = 0;
                            this.f49588k = j12;
                            this.f49580c.m46791c(i11, j10, j12);
                        }
                        this.f49583f = jElapsedRealtime;
                        this.f49584g = 0L;
                        this.f49586i = 0L;
                        this.f49585h = 0L;
                        this.f49581d.m57204a();
                    }
                    i11 = i12;
                    j10 = j11;
                    this.f49588k = j12;
                    this.f49580c.m46791c(i11, j10, j12);
                    this.f49583f = jElapsedRealtime;
                    this.f49584g = 0L;
                    this.f49586i = 0L;
                    this.f49585h = 0L;
                    this.f49581d.m57204a();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m50555g(z15 z15Var, boolean z10) {
        return z10 && !z15Var.m58463a(8);
    }

    /* JADX INFO: renamed from: j */
    public static int m50556j(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == 2091) {
            return str.equals("AL") ? 74825 : 74898;
        }
        if (iHashCode == 2092) {
            return str.equals("AM") ? 75418 : 74898;
        }
        if (iHashCode == 2102) {
            return str.equals("AW") ? 75986 : 74898;
        }
        if (iHashCode == 2103) {
            return str.equals("AX") ? 74896 : 74898;
        }
        if (iHashCode == 2111) {
            return str.equals("BA") ? 74313 : 74898;
        }
        if (iHashCode == 2112) {
            return str.equals("BB") ? 73745 : 74898;
        }
        if (iHashCode == 2135) {
            return str.equals("BY") ? 75473 : 74898;
        }
        if (iHashCode == 2136) {
            return str.equals("BZ") ? 74386 : 74898;
        }
        switch (iHashCode) {
            case 2083:
                return str.equals("AD") ? 73745 : 74898;
            case 2084:
                return str.equals("AE") ? 50849 : 74898;
            case 2085:
                return str.equals("AF") ? 76004 : 74898;
            case 2086:
                return str.equals("AG") ? 76002 : 74898;
            default:
                switch (iHashCode) {
                    case 2088:
                        return str.equals("AI") ? 73745 : 74898;
                    case 2094:
                        return str.equals("AO") ? 75555 : 74898;
                    case MsgField.MSG_ID_TRACK_MSG_ID_TRACK_LOST /* 2105 */:
                        return str.equals("AZ") ? 75476 : 74898;
                    case 2114:
                        return str.equals("BD") ? 83146 : 74898;
                    case 2115:
                        return str.equals("BE") ? 69696 : 74898;
                    case 2116:
                        return str.equals("BF") ? 76060 : 74898;
                    case 2117:
                        return str.equals("BG") ? 69632 : 74898;
                    case 2118:
                        return str.equals("BH") ? 83545 : 74898;
                    case 2119:
                        return str.equals("BI") ? 76068 : 74898;
                    case 2120:
                        return str.equals("BJ") ? 75428 : 74898;
                    case 2133:
                        return str.equals("BW") ? 73811 : 74898;
                    case 2142:
                        return str.equals("CA") ? 111696 : 74898;
                    case 2145:
                        return str.equals("CD") ? 74907 : 74898;
                    case 2152:
                        return str.equals("CK") ? 74386 : 74898;
                    case 2153:
                        return str.equals("CL") ? 74888 : 74898;
                    case 2154:
                        return str.equals("CM") ? 75996 : 74898;
                    case 2155:
                        return str.equals("CN") ? 45634 : 74898;
                    case 2156:
                        return str.equals("CO") ? 74970 : 74898;
                    case 2159:
                        return str.equals("CR") ? 76066 : 74898;
                    case 2162:
                        return str.equals("CU") ? 76052 : 74898;
                    case 2163:
                        return str.equals("CV") ? 74266 : 74898;
                    case 2164:
                        return str.equals("CW") ? 73745 : 74898;
                    case 2165:
                        return str.equals("CX") ? 74896 : 74898;
                    case 2166:
                        return str.equals("CY") ? 65601 : 74898;
                    case 2167:
                        return str.equals("CZ") ? 69760 : 74898;
                    case 2177:
                        return str.equals("DE") ? 42248 : 74898;
                    case 2182:
                        return str.equals("DJ") ? 75476 : 74898;
                    case 2183:
                        return str.equals("DK") ? 65664 : 74898;
                    case 2185:
                        return str.equals("DM") ? 73745 : 74898;
                    case 2187:
                        return str.equals("DO") ? 76067 : 74898;
                    case 2198:
                        return str.equals("DZ") ? 76059 : 74898;
                    case 2206:
                        return str.equals("EC") ? 74393 : 74898;
                    case 2208:
                        return str.equals("EE") ? 65536 : 74898;
                    case 2210:
                        return str.equals("EG") ? 75491 : 74898;
                    case 2221:
                        return str.equals("ER") ? 74900 : 74898;
                    case 2222:
                        return str.equals("ES") ? 4096 : 74898;
                    case 2223:
                        return str.equals("ET") ? 84252 : 74898;
                    case 2243:
                        return str.equals("FI") ? 66048 : 74898;
                    case 2244:
                        return str.equals("FJ") ? 75411 : 74898;
                    case 2245:
                        return str.equals("FK") ? 74899 : 74898;
                    case 2247:
                        return str.equals("FM") ? 74004 : 74898;
                    case 2249:
                        return str.equals("FO") ? 73872 : 74898;
                    case 2252:
                        return str.equals("FR") ? 66121 : 74898;
                    case 2266:
                        return str.equals("GA") ? 73763 : 74898;
                    case 2267:
                        return str.equals("GB") ? 74953 : 74898;
                    case 2269:
                        return str.equals("GD") ? 73746 : 74898;
                    case 2270:
                        return str.equals("GE") ? 74761 : 74898;
                    case 2271:
                        return str.equals("GF") ? 75475 : 74898;
                    case 2272:
                        return str.equals("GG") ? 74320 : 74898;
                    case 2273:
                        return str.equals("GH") ? 74971 : 74898;
                    case 2274:
                        return str.equals("GI") ? 74256 : 74898;
                    case 2277:
                        return str.equals("GL") ? 73873 : 74898;
                    case 2278:
                        return str.equals("GM") ? 75932 : 74898;
                    case 2279:
                        return str.equals("GN") ? 75043 : 74898;
                    case 2281:
                        return str.equals("GP") ? 75338 : 74898;
                    case 2282:
                        return str.equals("GQ") ? 76068 : 74898;
                    case 2283:
                        return str.equals("GR") ? 69633 : 74898;
                    case 2285:
                        return str.equals("GT") ? 74378 : 74898;
                    case 2286:
                        return str.equals("GU") ? 79634 : 74898;
                    case 2288:
                        return str.equals("GW") ? 74852 : 74898;
                    case 2290:
                        return str.equals("GY") ? 75339 : 74898;
                    case 2307:
                        return str.equals("HK") ? 4616 : 74898;
                    case 2314:
                        return str.equals("HR") ? 65537 : 74898;
                    case 2316:
                        return str.equals("HT") ? 76068 : 74898;
                    case 2317:
                        return str.equals("HU") ? 65536 : 74898;
                    case 2331:
                        return str.equals("ID") ? 141003 : 74898;
                    case 2332:
                        return str.equals("IE") ? 70217 : 74898;
                    case 2339:
                        return str.equals("IL") ? 83601 : 74898;
                    case 2340:
                        return str.equals("IM") ? 74256 : 74898;
                    case 2341:
                        return str.equals("IN") ? 107721 : 74898;
                    case 2342:
                        return str.equals("IO") ? 73875 : 74898;
                    case 2344:
                        return str.equals("IQ") ? 74963 : 74898;
                    case 2345:
                        return str.equals("IR") ? 116436 : 74898;
                    case 2346:
                        return str.equals("IS") ? 65536 : 74898;
                    case 2347:
                        return str.equals("IT") ? 70728 : 74898;
                    case 2363:
                        return str.equals("JE") ? 74256 : 74898;
                    case 2371:
                        return str.equals("JM") ? 74466 : 74898;
                    case 2373:
                        return str.equals("JO") ? 74313 : 74898;
                    case 2374:
                        return str.equals("JP") ? 83608 : 74898;
                    case 2394:
                        return str.equals("KE") ? 70227 : 74898;
                    case 2396:
                        return str.equals("KG") ? 74826 : 74898;
                    case 2397:
                        return str.equals("KH") ? 75009 : 74898;
                    case 2398:
                        return str.equals("KI") ? 76052 : 74898;
                    case 2402:
                        return str.equals("KM") ? 74972 : 74898;
                    case 2403:
                        return str.equals("KN") ? 73745 : 74898;
                    case 2407:
                        return str.equals("KR") ? 149648 : 74898;
                    case 2412:
                        return str.equals("KW") ? 65537 : 74898;
                    case 2414:
                        return str.equals("KY") ? 73745 : 74898;
                    case 2415:
                        return str.equals("KZ") ? 78986 : 74898;
                    case 2421:
                        return str.equals("LA") ? 75345 : 74898;
                    case 2422:
                        return str.equals("LB") ? 74827 : 74898;
                    case 2423:
                        return str.equals("LC") ? 74322 : 74898;
                    case 2429:
                        return str.equals("LI") ? 74896 : 74898;
                    case 2431:
                        return str.equals("LK") ? 83667 : 74898;
                    case 2438:
                        return str.equals("LR") ? 76067 : 74898;
                    case 2439:
                        return str.equals("LS") ? 75484 : 74898;
                    case 2440:
                        return str.equals("LT") ? 66056 : 74898;
                    case 2441:
                        return str.equals("LU") ? 103620 : 74898;
                    case 2442:
                        return str.equals("LV") ? 65536 : 74898;
                    case 2445:
                        return str.equals("LY") ? 75476 : 74898;
                    case 2452:
                        return str.equals("MA") ? 74331 : 74898;
                    case 2454:
                        return str.equals("MC") ? 73873 : 74898;
                    case 2455:
                        return str.equals("MD") ? 73729 : 74898;
                    case 2456:
                        return str.equals("ME") ? 78338 : 74898;
                    case 2457:
                        return str.equals("MF") ? 75409 : 74898;
                    case 2458:
                        return str.equals("MG") ? 75491 : 74898;
                    case 2459:
                        return str.equals("MH") ? 75924 : 74898;
                    case 2462:
                        return str.equals("MK") ? 78337 : 74898;
                    case 2463:
                        return str.equals("ML") ? 74907 : 74898;
                    case 2464:
                        return str.equals("MM") ? 83667 : 74898;
                    case 2465:
                        return str.equals("MN") ? 74882 : 74898;
                    case 2466:
                        return str.equals("MO") ? 47376 : 74898;
                    case 2467:
                        return str.equals("MP") ? 74897 : 74898;
                    case 2468:
                        return str.equals("MQ") ? 75402 : 74898;
                    case 2469:
                        return str.equals("MR") ? 75996 : 74898;
                    case 2470:
                        return str.equals("MS") ? 74896 : 74898;
                    case 2471:
                        return str.equals("MT") ? 65536 : 74898;
                    case 2472:
                        return str.equals("MU") ? 74763 : 74898;
                    case 2473:
                        return str.equals("MV") ? 83539 : 74898;
                    case 2474:
                        return str.equals("MW") ? 74387 : 74898;
                    case 2475:
                        return str.equals("MX") ? 80162 : 74898;
                    case 2476:
                        return str.equals("MY") ? 4865 : 74898;
                    case 2477:
                        return str.equals("MZ") ? 74891 : 74898;
                    case 2483:
                        return str.equals("NA") ? 74979 : 74898;
                    case 2485:
                        return str.equals("NC") ? 75994 : 74898;
                    case 2487:
                        return str.equals("NE") ? 76068 : 74898;
                    case 2488:
                        return str.equals("NF") ? 74899 : 74898;
                    case 2489:
                        return str.equals("NG") ? 74403 : 74898;
                    case 2491:
                        return str.equals("NI") ? 76066 : 74898;
                    case 2494:
                        return str.equals("NL") ? 132874 : 74898;
                    case 2497:
                        return str.equals("NO") ? 65728 : 74898;
                    case 2498:
                        return str.equals("NP") ? 75538 : 74898;
                    case 2500:
                        return str.equals("NR") ? 76052 : 74898;
                    case MsgField.MSG_ON_DEVICE_IR_RESULT /* 2503 */:
                        return str.equals("NU") ? 74900 : 74898;
                    case MsgField.MSG_VOLUME_CLOSE /* 2508 */:
                        return str.equals("NZ") ? 83008 : 74898;
                    case 2526:
                        return str.equals("OM") ? 83034 : 74898;
                    case 2545:
                        return str.equals("PA") ? 75418 : 74898;
                    case 2549:
                        return str.equals("PE") ? 80145 : 74898;
                    case 2550:
                        return str.equals("PF") ? 74450 : 74898;
                    case 2551:
                        return str.equals("PG") ? 75484 : 74898;
                    case 2552:
                        return str.equals("PH") ? 42634 : 74898;
                    case 2555:
                        return str.equals("PK") ? 75483 : 74898;
                    case 2556:
                        return str.equals("PL") ? 148609 : 74898;
                    case 2557:
                        return str.equals("PM") ? 74896 : 74898;
                    case 2562:
                        return str.equals("PR") ? 8834 : 74898;
                    case 2563:
                        return str.equals("PS") ? 75363 : 74898;
                    case 2564:
                        return str.equals("PT") ? 69632 : 74898;
                    case 2567:
                        return str.equals("PW") ? 74514 : 74898;
                    case 2569:
                        return str.equals("PY") ? 74897 : 74898;
                    case 2576:
                        return str.equals("QA") ? 84257 : 74898;
                    case 2611:
                        return str.equals("RE") ? 71320 : 74898;
                    case 2621:
                        return str.equals("RO") ? 78400 : 74898;
                    case 2625:
                        return str.equals("RS") ? 74241 : 74898;
                    case 2627:
                        return str.equals("RU") ? 111105 : 74898;
                    case 2629:
                        return str.equals("RW") ? 73883 : 74898;
                    case 2638:
                        return str.equals("SA") ? 9291 : 74898;
                    case 2639:
                        return str.equals("SB") ? 75540 : 74898;
                    case 2640:
                        return str.equals("SC") ? 74900 : 74898;
                    case 2641:
                        return str.equals("SD") ? 76060 : 74898;
                    case 2642:
                        return str.equals("SE") ? 65536 : 74898;
                    case 2644:
                        return str.equals("SG") ? 38618 : 74898;
                    case 2645:
                        return str.equals("SH") ? 74900 : 74898;
                    case 2646:
                        return str.equals("SI") ? 69632 : 74898;
                    case 2647:
                        return str.equals("SJ") ? 74899 : 74898;
                    case 2648:
                        return str.equals("SK") ? 74312 : 74898;
                    case 2649:
                        return str.equals("SL") ? 75476 : 74898;
                    case 2650:
                        return str.equals("SM") ? 74896 : 74898;
                    case 2651:
                        return str.equals(SharedPreferencesUtils.LICENSE_LAST_SN) ? 74980 : 74898;
                    case 2652:
                        return str.equals("SO") ? 84178 : 74898;
                    case 2655:
                        return str.equals("SR") ? 74530 : 74898;
                    case 2656:
                        return str.equals("SS") ? 75932 : 74898;
                    case 2657:
                        return str.equals("ST") ? 74834 : 74898;
                    case 2659:
                        return str.equals("SV") ? 74394 : 74898;
                    case 2661:
                        return str.equals("SX") ? 73745 : 74898;
                    case 2662:
                        return str.equals("SY") ? 76060 : 74898;
                    case 2663:
                        return str.equals("SZ") ? 76004 : 74898;
                    case 2671:
                        return str.equals("TC") ? 74835 : 74898;
                    case 2672:
                        return str.equals("TD") ? 76060 : 74898;
                    case 2675:
                        return str.equals("TG") ? 73827 : 74898;
                    case 2676:
                        return str.equals("TH") ? 74888 : 74898;
                    case 2678:
                        return str.equals("TJ") ? 76059 : 74898;
                    case 2680:
                        return str.equals("TL") ? 76052 : 74898;
                    case 2681:
                        return str.equals("TM") ? 75924 : 74898;
                    case 2682:
                        return str.equals("TN") ? 74315 : 74898;
                    case 2683:
                        return str.equals("TO") ? 75539 : 74898;
                    case 2686:
                        return str.equals("TR") ? 74313 : 74898;
                    case 2688:
                        return str.equals("TT") ? 73826 : 74898;
                    case 2690:
                        return str.equals("TV") ? 75924 : 74898;
                    case 2691:
                        return str.equals("TW") ? 0 : 74898;
                    case 2694:
                        return str.equals("TZ") ? 78499 : 74898;
                    case FeatureCodes.DIGITAL /* 2700 */:
                        return str.equals("UA") ? 111696 : 74898;
                    case 2706:
                        return str.equals("UG") ? 83611 : 74898;
                    case 2718:
                        return str.equals("US") ? 45842 : 74898;
                    case 2724:
                        return str.equals("UY") ? 70730 : 74898;
                    case 2725:
                        return str.equals("UZ") ? 80081 : 74898;
                    case 2731:
                        return str.equals("VA") ? 74896 : 74898;
                    case 2733:
                        return str.equals("VC") ? 73745 : 74898;
                    case 2735:
                        return str.equals("VE") ? 76068 : 74898;
                    case 2737:
                        return str.equals("VG") ? 139858 : 74898;
                    case 2739:
                        return str.equals("VI") ? 74832 : 74898;
                    case 2744:
                        return str.equals("VN") ? 74816 : 74898;
                    case 2751:
                        return str.equals("VU") ? 74972 : 74898;
                    case 2767:
                        return str.equals("WF") ? 75924 : 74898;
                    case 2780:
                        return str.equals("WS") ? 74891 : 74898;
                    case 2803:
                        return str.equals("XK") ? 74321 : 74898;
                    case 2828:
                        return str.equals("YE") ? 76068 : 74898;
                    case 2843:
                        return str.equals("YT") ? 75994 : 74898;
                    case 2855:
                        return str.equals("ZA") ? 70306 : 74898;
                    case 2867:
                        return str.equals("ZM") ? 75556 : 74898;
                    case 2877:
                        return str.equals("ZW") ? 75540 : 74898;
                    default:
                        switch (iHashCode) {
                            case 2096:
                                return str.equals("AQ") ? 74900 : 74898;
                            case 2097:
                                return str.equals("AR") ? 70802 : 74898;
                            case 2098:
                                return str.equals("AS") ? 75474 : 74898;
                            case 2099:
                                return str.equals("AT") ? 65536 : 74898;
                            case FeatureCodes.TRACK_2D /* 2100 */:
                                return str.equals("AU") ? 12888 : 74898;
                            default:
                                switch (iHashCode) {
                                    case 2122:
                                        return str.equals("BL") ? 74897 : 74898;
                                    case 2123:
                                        return str.equals("BM") ? 73744 : 74898;
                                    case 2124:
                                        return str.equals("BN") ? 73747 : 74898;
                                    case 2125:
                                        return str.equals("BO") ? 76049 : 74898;
                                    default:
                                        switch (iHashCode) {
                                            case 2127:
                                                return str.equals("BQ") ? 73745 : 74898;
                                            case 2128:
                                                return str.equals("BR") ? 139849 : 74898;
                                            case 2129:
                                                return str.equals("BS") ? 74323 : 74898;
                                            case 2130:
                                                return str.equals("BT") ? 78987 : 74898;
                                            default:
                                                switch (iHashCode) {
                                                    case 2147:
                                                        return str.equals("CF") ? 75028 : 74898;
                                                    case 2148:
                                                        return str.equals("CG") ? 75491 : 74898;
                                                    case 2149:
                                                        return str.equals("CH") ? 65544 : 74898;
                                                    case 2150:
                                                        return str.equals("CI") ? 76002 : 74898;
                                                    default:
                                                        return 74898;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8914e1
    /* JADX INFO: renamed from: a */
    public final void mo48469a(InterfaceC8840c1 interfaceC8840c1) {
        this.f49580c.m46790b(interfaceC8840c1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8914e1
    /* JADX INFO: renamed from: b */
    public final void mo48470b(Handler handler, InterfaceC8840c1 interfaceC8840c1) {
        interfaceC8840c1.getClass();
        this.f49580c.m46789a(handler, interfaceC8840c1);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX INFO: renamed from: f */
    public final long m50558f(int i10) {
        long jLongValue;
        p94 p94Var = this.f49579b;
        Long lValueOf = (Long) p94Var.get(Integer.valueOf(i10));
        if (lValueOf == null) {
            lValueOf = (Long) p94Var.get(0);
        } else if (lValueOf.longValue() == -9223372036854775807L) {
            int iM50556j = m50556j(y64.m58145a(this.f49590m));
            if (i10 == 2) {
                jLongValue = ((Long) f49571n.get(iM50556j & 7)).longValue();
            } else if (i10 == 3) {
                jLongValue = ((Long) f49572o.get((iM50556j >> 3) & 7)).longValue();
            } else if (i10 == 4) {
                jLongValue = ((Long) f49573p.get((iM50556j >> 6) & 7)).longValue();
            } else if (i10 == 5) {
                jLongValue = ((Long) f49574q.get((iM50556j >> 9) & 7)).longValue();
            } else if (i10 == 7) {
                jLongValue = ((Long) f49571n.get(iM50556j & 7)).longValue();
            } else if (i10 == 9) {
                jLongValue = ((Long) f49576s.get(iM50556j >> 15)).longValue();
            } else if (i10 != 10) {
                jLongValue = 1000000;
            } else {
                jLongValue = ((Long) f49575r.get((iM50556j >> 12) & 7)).longValue();
            }
            lValueOf = Long.valueOf(jLongValue);
        }
        if (lValueOf == null) {
            lValueOf = 1000000L;
        }
        return lValueOf.longValue();
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: h */
    public final synchronized void mo46621h(ux4 ux4Var, z15 z15Var, boolean z10) {
        try {
            if (m50555g(z15Var, z10)) {
                g64.m49637h(this.f49582e > 0);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int i10 = (int) (jElapsedRealtime - this.f49583f);
                this.f49585h += (long) i10;
                long j10 = this.f49586i;
                long j11 = this.f49584g;
                this.f49586i = j10 + j11;
                if (i10 > 0) {
                    C9585w1 c9585w1 = this.f49581d;
                    c9585w1.m57205b((int) Math.sqrt(j11), (j11 * 8000.0f) / i10);
                    if (this.f49585h >= 2000 || this.f49586i >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                        this.f49587j = (long) c9585w1.m57206c(0.5f);
                    }
                    long j12 = this.f49584g;
                    long j13 = this.f49587j;
                    this.f49588k = j13;
                    this.f49580c.m46791c(i10, j12, j13);
                    this.f49583f = jElapsedRealtime;
                    this.f49584g = 0L;
                }
                this.f49582e--;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8914e1
    /* JADX INFO: renamed from: i */
    public final ni5 mo48471i() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: m */
    public final synchronized void mo46624m(ux4 ux4Var, z15 z15Var, boolean z10, int i10) {
        if (m50555g(z15Var, z10)) {
            this.f49584g += (long) i10;
        }
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: o */
    public final synchronized void mo46626o(ux4 ux4Var, z15 z15Var, boolean z10) {
        try {
            if (m50555g(z15Var, z10)) {
                if (this.f49582e == 0) {
                    this.f49583f = SystemClock.elapsedRealtime();
                }
                this.f49582e++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: p */
    public final void mo46627p(ux4 ux4Var, z15 z15Var, boolean z10) {
    }
}
