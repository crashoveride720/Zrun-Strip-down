package p384i3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.location.BDLocation;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.p055ar.base.MsgField;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.baidu.tts.tools.SharedPreferencesUtils;
import com.jieli.jl_rcsp.constant.Command;
import com.p259uc.crashsdk.export.ExitType;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.HashMap;
import java.util.Map;
import kg.AbstractC15348b0;
import kg.AbstractC15407z;
import okhttp3.internal.p524ws.WebSocketProtocol;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.math.Primes;
import p416jg.C14896s;
import p631t2.C18598a;
import p631t2.C18600b;
import p631t2.C18601b0;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p671v2.C19189m;
import p671v2.InterfaceC19176a0;
import p671v2.InterfaceC19182f;

/* JADX INFO: renamed from: i3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C14470h implements InterfaceC14466d, InterfaceC19176a0 {

    /* JADX INFO: renamed from: r */
    public static final AbstractC15407z<Long> f79520r = AbstractC15407z.m79724H(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* JADX INFO: renamed from: s */
    public static final AbstractC15407z<Long> f79521s = AbstractC15407z.m79724H(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* JADX INFO: renamed from: t */
    public static final AbstractC15407z<Long> f79522t = AbstractC15407z.m79724H(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* JADX INFO: renamed from: u */
    public static final AbstractC15407z<Long> f79523u = AbstractC15407z.m79724H(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* JADX INFO: renamed from: v */
    public static final AbstractC15407z<Long> f79524v = AbstractC15407z.m79724H(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* JADX INFO: renamed from: w */
    public static final AbstractC15407z<Long> f79525w = AbstractC15407z.m79724H(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* JADX INFO: renamed from: x */
    @SuppressLint({"NonFinalStaticField", "StaticFieldLeak"})
    public static C14470h f79526x;

    /* JADX INFO: renamed from: a */
    public final Context f79527a;

    /* JADX INFO: renamed from: b */
    public final AbstractC15348b0<Integer, Long> f79528b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14466d.a.C21714a f79529c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18614i f79530d;

    /* JADX INFO: renamed from: e */
    public final boolean f79531e;

    /* JADX INFO: renamed from: f */
    public final C14477o f79532f;

    /* JADX INFO: renamed from: g */
    public int f79533g;

    /* JADX INFO: renamed from: h */
    public long f79534h;

    /* JADX INFO: renamed from: i */
    public long f79535i;

    /* JADX INFO: renamed from: j */
    public long f79536j;

    /* JADX INFO: renamed from: k */
    public long f79537k;

    /* JADX INFO: renamed from: l */
    public long f79538l;

    /* JADX INFO: renamed from: m */
    public long f79539m;

    /* JADX INFO: renamed from: n */
    public int f79540n;

    /* JADX INFO: renamed from: o */
    public boolean f79541o;

    /* JADX INFO: renamed from: p */
    public int f79542p;

    /* JADX INFO: renamed from: q */
    public String f79543q;

    /* JADX INFO: renamed from: i3.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Context f79544a;

        /* JADX INFO: renamed from: b */
        public final Map<Integer, Long> f79545b;

        /* JADX INFO: renamed from: c */
        public int f79546c;

        /* JADX INFO: renamed from: d */
        public InterfaceC18614i f79547d;

        /* JADX INFO: renamed from: e */
        public boolean f79548e;

        public b(Context context) {
            this.f79544a = context == null ? null : context.getApplicationContext();
            this.f79546c = 2000;
            this.f79547d = InterfaceC18614i.f94451a;
            this.f79548e = true;
            HashMap map = new HashMap(8);
            this.f79545b = map;
            map.put(0, 1000000L);
            map.put(2, -9223372036854775807L);
            map.put(3, -9223372036854775807L);
            map.put(4, -9223372036854775807L);
            map.put(5, -9223372036854775807L);
            map.put(10, -9223372036854775807L);
            map.put(9, -9223372036854775807L);
            map.put(7, -9223372036854775807L);
        }

        /* JADX INFO: renamed from: a */
        public C14470h m75732a() {
            return new C14470h(this.f79544a, this.f79545b, this.f79546c, this.f79547d, this.f79548e);
        }
    }

    public C14470h(Context context, Map<Integer, Long> map, int i10, InterfaceC18614i interfaceC18614i, boolean z10) {
        this.f79527a = context == null ? null : context.getApplicationContext();
        this.f79528b = AbstractC15348b0.m79336e(map);
        this.f79529c = new InterfaceC14466d.a.C21714a();
        this.f79532f = new C14477o(i10);
        this.f79530d = interfaceC18614i;
        this.f79531e = z10;
        if (context == null) {
            this.f79540n = 0;
            this.f79538l = 1000000L;
            return;
        }
        C18601b0 c18601b0M90027e = C18601b0.m90027e(context);
        int iM90030g = c18601b0M90027e.m90030g();
        this.f79540n = iM90030g;
        this.f79538l = m75729j(iM90030g);
        c18601b0M90027e.m90033k(new C18601b0.c() { // from class: i3.g
            @Override // p631t2.C18601b0.c
            /* JADX INFO: renamed from: a */
            public final void mo75719a(int i11) throws Throwable {
                this.f79519a.m75731o(i11);
            }
        }, C18600b.m90022a());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: i */
    public static int[] m75721i(String str) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 2083:
                if (str.equals("AD")) {
                    b10 = 0;
                }
                break;
            case 2084:
                if (str.equals("AE")) {
                    b10 = 1;
                }
                break;
            case 2085:
                if (str.equals("AF")) {
                    b10 = 2;
                }
                break;
            case 2086:
                if (str.equals("AG")) {
                    b10 = 3;
                }
                break;
            case 2088:
                if (str.equals("AI")) {
                    b10 = 4;
                }
                break;
            case 2091:
                if (str.equals("AL")) {
                    b10 = 5;
                }
                break;
            case 2092:
                if (str.equals("AM")) {
                    b10 = 6;
                }
                break;
            case 2094:
                if (str.equals("AO")) {
                    b10 = 7;
                }
                break;
            case 2096:
                if (str.equals("AQ")) {
                    b10 = 8;
                }
                break;
            case 2097:
                if (str.equals("AR")) {
                    b10 = 9;
                }
                break;
            case 2098:
                if (str.equals("AS")) {
                    b10 = 10;
                }
                break;
            case 2099:
                if (str.equals("AT")) {
                    b10 = 11;
                }
                break;
            case FeatureCodes.TRACK_2D /* 2100 */:
                if (str.equals("AU")) {
                    b10 = 12;
                }
                break;
            case 2102:
                if (str.equals("AW")) {
                    b10 = 13;
                }
                break;
            case 2103:
                if (str.equals("AX")) {
                    b10 = 14;
                }
                break;
            case MsgField.MSG_ID_TRACK_MSG_ID_TRACK_LOST /* 2105 */:
                if (str.equals("AZ")) {
                    b10 = 15;
                }
                break;
            case 2111:
                if (str.equals("BA")) {
                    b10 = 16;
                }
                break;
            case 2112:
                if (str.equals("BB")) {
                    b10 = 17;
                }
                break;
            case 2114:
                if (str.equals("BD")) {
                    b10 = 18;
                }
                break;
            case 2115:
                if (str.equals("BE")) {
                    b10 = 19;
                }
                break;
            case 2116:
                if (str.equals("BF")) {
                    b10 = 20;
                }
                break;
            case 2117:
                if (str.equals("BG")) {
                    b10 = 21;
                }
                break;
            case 2118:
                if (str.equals("BH")) {
                    b10 = 22;
                }
                break;
            case 2119:
                if (str.equals("BI")) {
                    b10 = BTConstants.NOTIFY_TYPE_XMLY;
                }
                break;
            case 2120:
                if (str.equals("BJ")) {
                    b10 = BTConstants.NOTIFY_TYPE_MEITUAN;
                }
                break;
            case 2122:
                if (str.equals("BL")) {
                    b10 = 25;
                }
                break;
            case 2123:
                if (str.equals("BM")) {
                    b10 = 26;
                }
                break;
            case 2124:
                if (str.equals("BN")) {
                    b10 = CommandCode.COMMAND_SET_BRIGHT_SCREEN;
                }
                break;
            case 2125:
                if (str.equals("BO")) {
                    b10 = CommandCode.COMMAND_SET_PUSH_DIAL;
                }
                break;
            case 2127:
                if (str.equals("BQ")) {
                    b10 = CommandCode.COMMAND_SET_TEMP_DETECT;
                }
                break;
            case 2128:
                if (str.equals("BR")) {
                    b10 = CommandCode.COMMAND_SET_SPORT_MODE;
                }
                break;
            case 2129:
                if (str.equals("BS")) {
                    b10 = BTConstants.NOTIFY_TYPE_OTHER;
                }
                break;
            case 2130:
                if (str.equals("BT")) {
                    b10 = CommandCode.COMMAND_SET_REAL_SYNCH;
                }
                break;
            case 2133:
                if (str.equals("BW")) {
                    b10 = CommandCode.COMMAND_RET_SYNCH_STATE;
                }
                break;
            case 2135:
                if (str.equals("BY")) {
                    b10 = CommandCode.COMMAND_RET_STEP_DATA;
                }
                break;
            case 2136:
                if (str.equals("BZ")) {
                    b10 = CommandCode.COMMAND_RET_SLEEP_DATA;
                }
                break;
            case 2142:
                if (str.equals("CA")) {
                    b10 = CommandCode.COMMAND_RET_HR_DATA;
                }
                break;
            case 2145:
                if (str.equals("CD")) {
                    b10 = CommandCode.COMMAND_RET_PRESSURE_DATA;
                }
                break;
            case 2147:
                if (str.equals("CF")) {
                    b10 = CommandCode.COMMAND_RET_OXYGEN_DATA;
                }
                break;
            case 2148:
                if (str.equals("CG")) {
                    b10 = CommandCode.COMMAND_RET_BATTERY_DATA;
                }
                break;
            case 2149:
                if (str.equals("CH")) {
                    b10 = CommandCode.COMMAND_RET_FIRMWA_DATA;
                }
                break;
            case 2150:
                if (str.equals("CI")) {
                    b10 = CommandCode.COMMAND_REQ_DATA;
                }
                break;
            case 2152:
                if (str.equals("CK")) {
                    b10 = CommandCode.COMMAND_SEND_HEALTH_DETECT;
                }
                break;
            case 2153:
                if (str.equals("CL")) {
                    b10 = CommandCode.COMMAND_SEND_WEATHER;
                }
                break;
            case 2154:
                if (str.equals("CM")) {
                    b10 = 44;
                }
                break;
            case 2155:
                if (str.equals("CN")) {
                    b10 = CommandCode.COMMAND_REQ_SPORT_DATA;
                }
                break;
            case 2156:
                if (str.equals("CO")) {
                    b10 = 46;
                }
                break;
            case 2159:
                if (str.equals("CR")) {
                    b10 = 47;
                }
                break;
            case 2162:
                if (str.equals("CU")) {
                    b10 = 48;
                }
                break;
            case 2163:
                if (str.equals("CV")) {
                    b10 = 49;
                }
                break;
            case 2164:
                if (str.equals("CW")) {
                    b10 = 50;
                }
                break;
            case 2165:
                if (str.equals("CX")) {
                    b10 = CommandCode.COMMAND_REQ_TEMP_TEST;
                }
                break;
            case 2166:
                if (str.equals("CY")) {
                    b10 = CommandCode.COMMAND_SET_ALIPAY_INFO;
                }
                break;
            case 2167:
                if (str.equals("CZ")) {
                    b10 = CommandCode.COMMAND_SET_PAYMENT_INFO;
                }
                break;
            case 2177:
                if (str.equals("DE")) {
                    b10 = CommandCode.COMMAND_RET_BS_DATA;
                }
                break;
            case 2182:
                if (str.equals("DJ")) {
                    b10 = CommandCode.COMMAND_RET_UA_DATA;
                }
                break;
            case 2183:
                if (str.equals("DK")) {
                    b10 = CommandCode.COMMAND_RET_BF_DATA;
                }
                break;
            case 2185:
                if (str.equals("DM")) {
                    b10 = 57;
                }
                break;
            case 2187:
                if (str.equals("DO")) {
                    b10 = 58;
                }
                break;
            case 2198:
                if (str.equals("DZ")) {
                    b10 = 59;
                }
                break;
            case 2206:
                if (str.equals("EC")) {
                    b10 = 60;
                }
                break;
            case 2208:
                if (str.equals("EE")) {
                    b10 = 61;
                }
                break;
            case 2210:
                if (str.equals("EG")) {
                    b10 = 62;
                }
                break;
            case 2221:
                if (str.equals("ER")) {
                    b10 = 63;
                }
                break;
            case 2222:
                if (str.equals("ES")) {
                    b10 = CommandCode.COMMAND_SET_NOTIFY;
                }
                break;
            case 2223:
                if (str.equals("ET")) {
                    b10 = CommandCode.COMMAND_SEND_NOTIFY;
                }
                break;
            case 2243:
                if (str.equals("FI")) {
                    b10 = CommandCode.COMMAND_GET_NOTIFY_TYPE;
                }
                break;
            case 2244:
                if (str.equals("FJ")) {
                    b10 = CommandCode.COMMAND_GET_NOTIFY_STATE;
                }
                break;
            case 2245:
                if (str.equals("FK")) {
                    b10 = 68;
                }
                break;
            case 2247:
                if (str.equals("FM")) {
                    b10 = CommandCode.COMMAND_SEND_STOCK_CONTENT;
                }
                break;
            case 2249:
                if (str.equals("FO")) {
                    b10 = CommandCode.COMMAND_SEND_NEWS_CONTENT;
                }
                break;
            case 2252:
                if (str.equals("FR")) {
                    b10 = CommandCode.COMMAND_QUERY_QR_CODE;
                }
                break;
            case 2266:
                if (str.equals("GA")) {
                    b10 = CommandCode.COMMAND_BIND_QR_CODE;
                }
                break;
            case 2267:
                if (str.equals("GB")) {
                    b10 = CommandCode.COMMAND_GET_VIDEO_DIAL_INFO;
                }
                break;
            case 2269:
                if (str.equals("GD")) {
                    b10 = CommandCode.COMMAND_GET_VIDEO_ALTITUDE;
                }
                break;
            case 2270:
                if (str.equals("GE")) {
                    b10 = CommandCode.COMMAND_MASSIVE_DIAL_INFO;
                }
                break;
            case 2271:
                if (str.equals("GF")) {
                    b10 = CommandCode.COMMAND_OPERATE_MASSIVE_DIAL;
                }
                break;
            case 2272:
                if (str.equals("GG")) {
                    b10 = 77;
                }
                break;
            case 2273:
                if (str.equals("GH")) {
                    b10 = 78;
                }
                break;
            case 2274:
                if (str.equals("GI")) {
                    b10 = 79;
                }
                break;
            case 2277:
                if (str.equals("GL")) {
                    b10 = CommandCode.COMMAND_SEND_CONTACTS;
                }
                break;
            case 2278:
                if (str.equals("GM")) {
                    b10 = 81;
                }
                break;
            case 2279:
                if (str.equals("GN")) {
                    b10 = CommandCode.COMMAND_GET_CONTACTS;
                }
                break;
            case 2281:
                if (str.equals("GP")) {
                    b10 = CommandCode.COMMAND_SHAVE_SWITCH;
                }
                break;
            case 2282:
                if (str.equals("GQ")) {
                    b10 = CommandCode.COMMAND_SEND_SOS_CONTACTS;
                }
                break;
            case 2283:
                if (str.equals("GR")) {
                    b10 = CommandCode.COMMAND_GET_SOS_MAX_COUNT;
                }
                break;
            case 2285:
                if (str.equals("GT")) {
                    b10 = CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH;
                }
                break;
            case 2286:
                if (str.equals("GU")) {
                    b10 = 87;
                }
                break;
            case 2288:
                if (str.equals("GW")) {
                    b10 = 88;
                }
                break;
            case 2290:
                if (str.equals("GY")) {
                    b10 = 89;
                }
                break;
            case 2307:
                if (str.equals("HK")) {
                    b10 = 90;
                }
                break;
            case 2314:
                if (str.equals("HR")) {
                    b10 = 91;
                }
                break;
            case 2316:
                if (str.equals("HT")) {
                    b10 = 92;
                }
                break;
            case 2317:
                if (str.equals("HU")) {
                    b10 = 93;
                }
                break;
            case 2331:
                if (str.equals("ID")) {
                    b10 = 94;
                }
                break;
            case 2332:
                if (str.equals("IE")) {
                    b10 = 95;
                }
                break;
            case 2339:
                if (str.equals("IL")) {
                    b10 = CommandCode.COMMAND_REQ_BIND;
                }
                break;
            case 2340:
                if (str.equals("IM")) {
                    b10 = CommandCode.COMMAND_RET_BIND;
                }
                break;
            case 2341:
                if (str.equals("IN")) {
                    b10 = CommandCode.COMMAND_REQ_UNBIND;
                }
                break;
            case 2342:
                if (str.equals("IO")) {
                    b10 = 99;
                }
                break;
            case 2344:
                if (str.equals("IQ")) {
                    b10 = 100;
                }
                break;
            case 2345:
                if (str.equals("IR")) {
                    b10 = 101;
                }
                break;
            case 2346:
                if (str.equals("IS")) {
                    b10 = 102;
                }
                break;
            case 2347:
                if (str.equals("IT")) {
                    b10 = 103;
                }
                break;
            case 2363:
                if (str.equals("JE")) {
                    b10 = 104;
                }
                break;
            case 2371:
                if (str.equals("JM")) {
                    b10 = 105;
                }
                break;
            case 2373:
                if (str.equals("JO")) {
                    b10 = 106;
                }
                break;
            case 2374:
                if (str.equals("JP")) {
                    b10 = 107;
                }
                break;
            case 2394:
                if (str.equals("KE")) {
                    b10 = 108;
                }
                break;
            case 2396:
                if (str.equals("KG")) {
                    b10 = 109;
                }
                break;
            case 2397:
                if (str.equals("KH")) {
                    b10 = 110;
                }
                break;
            case 2398:
                if (str.equals("KI")) {
                    b10 = 111;
                }
                break;
            case 2402:
                if (str.equals("KM")) {
                    b10 = CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO;
                }
                break;
            case 2403:
                if (str.equals("KN")) {
                    b10 = CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO;
                }
                break;
            case 2407:
                if (str.equals("KR")) {
                    b10 = CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO;
                }
                break;
            case 2412:
                if (str.equals("KW")) {
                    b10 = CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO;
                }
                break;
            case 2414:
                if (str.equals("KY")) {
                    b10 = CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE;
                }
                break;
            case 2415:
                if (str.equals("KZ")) {
                    b10 = 117;
                }
                break;
            case 2421:
                if (str.equals("LA")) {
                    b10 = 118;
                }
                break;
            case 2422:
                if (str.equals("LB")) {
                    b10 = 119;
                }
                break;
            case 2423:
                if (str.equals("LC")) {
                    b10 = 120;
                }
                break;
            case 2429:
                if (str.equals("LI")) {
                    b10 = 121;
                }
                break;
            case 2431:
                if (str.equals("LK")) {
                    b10 = 122;
                }
                break;
            case 2438:
                if (str.equals("LR")) {
                    b10 = 123;
                }
                break;
            case 2439:
                if (str.equals("LS")) {
                    b10 = 124;
                }
                break;
            case 2440:
                if (str.equals("LT")) {
                    b10 = 125;
                }
                break;
            case 2441:
                if (str.equals("LU")) {
                    b10 = 126;
                }
                break;
            case 2442:
                if (str.equals("LV")) {
                    b10 = 127;
                }
                break;
            case 2445:
                if (str.equals("LY")) {
                    b10 = 128;
                }
                break;
            case 2452:
                if (str.equals("MA")) {
                    b10 = 129;
                }
                break;
            case 2454:
                if (str.equals("MC")) {
                    b10 = CommandCode.COMMAND_CON_MUSIC;
                }
                break;
            case 2455:
                if (str.equals("MD")) {
                    b10 = CommandCode.COMMAND_CON_CALL;
                }
                break;
            case 2456:
                if (str.equals("ME")) {
                    b10 = CommandCode.COMMAND_CON_UPGRADE;
                }
                break;
            case 2457:
                if (str.equals("MF")) {
                    b10 = CommandCode.COMMAND_CON_MAPS;
                }
                break;
            case 2458:
                if (str.equals("MG")) {
                    b10 = CommandCode.COMMAND_CONRQ_GeoInfo;
                }
                break;
            case 2459:
                if (str.equals("MH")) {
                    b10 = CommandCode.COMMAND_CON_SendFileSt;
                }
                break;
            case 2462:
                if (str.equals("MK")) {
                    b10 = CommandCode.COMMAND_CON_TRANSLATOR;
                }
                break;
            case 2463:
                if (str.equals("ML")) {
                    b10 = 137;
                }
                break;
            case 2464:
                if (str.equals("MM")) {
                    b10 = CommandCode.COMMAND_SET_BOOT_ANI;
                }
                break;
            case 2465:
                if (str.equals("MN")) {
                    b10 = CommandCode.COMMAND_RET_PAY_AUTH_STATUS;
                }
                break;
            case 2466:
                if (str.equals("MO")) {
                    b10 = CommandCode.COMMAND_CON_AI_RECORD;
                }
                break;
            case 2467:
                if (str.equals("MP")) {
                    b10 = CommandCode.COMMAND_CON_INTERPRETATION;
                }
                break;
            case 2468:
                if (str.equals("MQ")) {
                    b10 = CommandCode.COMMAND_CON_AI_CONFIG;
                }
                break;
            case 2469:
                if (str.equals("MR")) {
                    b10 = CommandCode.COMMAND_CON_AI_SCHEDULE;
                }
                break;
            case 2470:
                if (str.equals("MS")) {
                    b10 = CommandCode.COMMAND_CON_NEW_AI_RECORD;
                }
                break;
            case 2471:
                if (str.equals("MT")) {
                    b10 = 145;
                }
                break;
            case 2472:
                if (str.equals("MU")) {
                    b10 = 146;
                }
                break;
            case 2473:
                if (str.equals("MV")) {
                    b10 = 147;
                }
                break;
            case 2474:
                if (str.equals("MW")) {
                    b10 = 148;
                }
                break;
            case 2475:
                if (str.equals("MX")) {
                    b10 = 149;
                }
                break;
            case 2476:
                if (str.equals("MY")) {
                    b10 = 150;
                }
                break;
            case 2477:
                if (str.equals("MZ")) {
                    b10 = 151;
                }
                break;
            case 2483:
                if (str.equals("NA")) {
                    b10 = 152;
                }
                break;
            case 2485:
                if (str.equals("NC")) {
                    b10 = 153;
                }
                break;
            case 2487:
                if (str.equals("NE")) {
                    b10 = 154;
                }
                break;
            case 2488:
                if (str.equals("NF")) {
                    b10 = 155;
                }
                break;
            case 2489:
                if (str.equals("NG")) {
                    b10 = 156;
                }
                break;
            case 2491:
                if (str.equals("NI")) {
                    b10 = 157;
                }
                break;
            case 2494:
                if (str.equals("NL")) {
                    b10 = CommandCode.COMMAND_MARK;
                }
                break;
            case 2497:
                if (str.equals("NO")) {
                    b10 = 159;
                }
                break;
            case 2498:
                if (str.equals("NP")) {
                    b10 = CommandCode.COMMAND_SET_TEST_MODE;
                }
                break;
            case 2500:
                if (str.equals("NR")) {
                    b10 = CommandCode.COMMAND_TEST_MOTOR;
                }
                break;
            case MsgField.MSG_ON_DEVICE_IR_RESULT /* 2503 */:
                if (str.equals("NU")) {
                    b10 = CommandCode.COMMAND_TEST_LOED;
                }
                break;
            case MsgField.MSG_VOLUME_CLOSE /* 2508 */:
                if (str.equals("NZ")) {
                    b10 = CommandCode.COMMAND_TEST_GSENSOR;
                }
                break;
            case 2526:
                if (str.equals("OM")) {
                    b10 = 164;
                }
                break;
            case 2545:
                if (str.equals("PA")) {
                    b10 = CommandCode.COMMAND_TEST_RESTORE;
                }
                break;
            case 2549:
                if (str.equals("PE")) {
                    b10 = CommandCode.COMMAND_TEST_CLOSE;
                }
                break;
            case 2550:
                if (str.equals("PF")) {
                    b10 = CommandCode.COMMAND_TEST_UNTIED;
                }
                break;
            case 2551:
                if (str.equals("PG")) {
                    b10 = CommandCode.COMMAND_TEST_RESTART;
                }
                break;
            case 2552:
                if (str.equals("PH")) {
                    b10 = CommandCode.COMMAND_TEST_GET_MEMORY;
                }
                break;
            case 2555:
                if (str.equals("PK")) {
                    b10 = CommandCode.COMMAND_TEST_GET_FLASH;
                }
                break;
            case 2556:
                if (str.equals("PL")) {
                    b10 = CommandCode.COMMAND_TEST_GET_FLASH_RECORD1;
                }
                break;
            case 2557:
                if (str.equals("PM")) {
                    b10 = CommandCode.COMMAND_TEST_GET_FLASH_RECORD2;
                }
                break;
            case 2562:
                if (str.equals("PR")) {
                    b10 = CommandCode.COMMAND_TEST_GET_FLASH_RECORD3;
                }
                break;
            case 2563:
                if (str.equals("PS")) {
                    b10 = CommandCode.COMMAND_TEST_GET_RAM;
                }
                break;
            case 2564:
                if (str.equals("PT")) {
                    b10 = CommandCode.COMMAND_TEST_GET_USER_CONFIG;
                }
                break;
            case 2567:
                if (str.equals("PW")) {
                    b10 = CommandCode.COMMAND_TEST_SET_MOTION_STATE;
                }
                break;
            case 2569:
                if (str.equals("PY")) {
                    b10 = 177;
                }
                break;
            case 2576:
                if (str.equals("QA")) {
                    b10 = CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA;
                }
                break;
            case 2611:
                if (str.equals("RE")) {
                    b10 = CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA;
                }
                break;
            case 2621:
                if (str.equals("RO")) {
                    b10 = CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE;
                }
                break;
            case 2625:
                if (str.equals("RS")) {
                    b10 = CommandCode.COMMAND_TEST_RESPONSE_GSENSOR;
                }
                break;
            case 2627:
                if (str.equals("RU")) {
                    b10 = CommandCode.COMMAND_TEST_SET_BROADCAST_DATA;
                }
                break;
            case 2629:
                if (str.equals("RW")) {
                    b10 = CommandCode.COMMAND_TEST_SET_ADDRESS;
                }
                break;
            case 2638:
                if (str.equals("SA")) {
                    b10 = CommandCode.COMMAND_TEST_REQUEST;
                }
                break;
            case 2639:
                if (str.equals("SB")) {
                    b10 = CommandCode.COMMAND_TEST_RESPONSE;
                }
                break;
            case 2640:
                if (str.equals("SC")) {
                    b10 = 186;
                }
                break;
            case 2641:
                if (str.equals("SD")) {
                    b10 = 187;
                }
                break;
            case 2642:
                if (str.equals("SE")) {
                    b10 = PSSSigner.TRAILER_IMPLICIT;
                }
                break;
            case 2644:
                if (str.equals("SG")) {
                    b10 = 189;
                }
                break;
            case 2645:
                if (str.equals("SH")) {
                    b10 = 190;
                }
                break;
            case 2646:
                if (str.equals("SI")) {
                    b10 = 191;
                }
                break;
            case 2647:
                if (str.equals("SJ")) {
                    b10 = CommandCode.COMMAND_REQ_UPDATE;
                }
                break;
            case 2648:
                if (str.equals("SK")) {
                    b10 = CommandCode.COMMAND_RET_UPDATE;
                }
                break;
            case 2649:
                if (str.equals("SL")) {
                    b10 = 194;
                }
                break;
            case 2650:
                if (str.equals("SM")) {
                    b10 = CommandCode.COMMAND_RET_UPDATE_DATA;
                }
                break;
            case 2651:
                if (str.equals(SharedPreferencesUtils.LICENSE_LAST_SN)) {
                    b10 = CommandCode.COMMAND_REQ_UPDATE_CON;
                }
                break;
            case 2652:
                if (str.equals("SO")) {
                    b10 = CommandCode.COMMAND_RET_UPDATE_RESULT;
                }
                break;
            case 2655:
                if (str.equals("SR")) {
                    b10 = CommandCode.COMMAND_REQ_BADGE_INFO;
                }
                break;
            case 2656:
                if (str.equals("SS")) {
                    b10 = CommandCode.COMMAND_REP_BADGE_INFO;
                }
                break;
            case 2657:
                if (str.equals("ST")) {
                    b10 = 200;
                }
                break;
            case 2659:
                if (str.equals("SV")) {
                    b10 = 201;
                }
                break;
            case 2661:
                if (str.equals("SX")) {
                    b10 = 202;
                }
                break;
            case 2662:
                if (str.equals("SY")) {
                    b10 = 203;
                }
                break;
            case 2663:
                if (str.equals("SZ")) {
                    b10 = 204;
                }
                break;
            case 2671:
                if (str.equals("TC")) {
                    b10 = 205;
                }
                break;
            case 2672:
                if (str.equals("TD")) {
                    b10 = 206;
                }
                break;
            case 2675:
                if (str.equals("TG")) {
                    b10 = 207;
                }
                break;
            case 2676:
                if (str.equals("TH")) {
                    b10 = 208;
                }
                break;
            case 2678:
                if (str.equals("TJ")) {
                    b10 = 209;
                }
                break;
            case 2680:
                if (str.equals("TL")) {
                    b10 = 210;
                }
                break;
            case 2681:
                if (str.equals("TM")) {
                    b10 = 211;
                }
                break;
            case 2682:
                if (str.equals("TN")) {
                    b10 = 212;
                }
                break;
            case 2683:
                if (str.equals("TO")) {
                    b10 = 213;
                }
                break;
            case 2686:
                if (str.equals("TR")) {
                    b10 = CommandCode.COMMAND_REQ_ALARM_RING;
                }
                break;
            case 2688:
                if (str.equals("TT")) {
                    b10 = CommandCode.COMMAND_SET_MENS_CYCLE;
                }
                break;
            case 2690:
                if (str.equals("TV")) {
                    b10 = CommandCode.COMMAND_SET_GeoInfo;
                }
                break;
            case 2691:
                if (str.equals("TW")) {
                    b10 = 217;
                }
                break;
            case 2694:
                if (str.equals("TZ")) {
                    b10 = CommandCode.COMMAND_REQ_PICTURE_SIZE;
                }
                break;
            case FeatureCodes.DIGITAL /* 2700 */:
                if (str.equals("UA")) {
                    b10 = 219;
                }
                break;
            case 2706:
                if (str.equals("UG")) {
                    b10 = 220;
                }
                break;
            case 2718:
                if (str.equals("US")) {
                    b10 = 221;
                }
                break;
            case 2724:
                if (str.equals("UY")) {
                    b10 = 222;
                }
                break;
            case 2725:
                if (str.equals("UZ")) {
                    b10 = CommandCode.COMMAND_SEND_NAVIGATION;
                }
                break;
            case 2731:
                if (str.equals("VA")) {
                    b10 = CommandCode.COMMAND_RET_CHATAI;
                }
                break;
            case 2733:
                if (str.equals("VC")) {
                    b10 = CommandCode.COMMAND_RET_CHATAI_VSTREAM;
                }
                break;
            case 2735:
                if (str.equals("VE")) {
                    b10 = 226;
                }
                break;
            case 2737:
                if (str.equals("VG")) {
                    b10 = CommandCode.COMMAND_SEND_CHATAI_OPST;
                }
                break;
            case 2739:
                if (str.equals("VI")) {
                    b10 = CommandCode.COMMAND_SEND_CHATAI_REQTXT;
                }
                break;
            case 2744:
                if (str.equals("VN")) {
                    b10 = CommandCode.COMMAND_SEND_CHATAI_RESTXT;
                }
                break;
            case 2751:
                if (str.equals("VU")) {
                    b10 = 230;
                }
                break;
            case 2767:
                if (str.equals("WF")) {
                    b10 = 231;
                }
                break;
            case 2780:
                if (str.equals("WS")) {
                    b10 = CommandCode.COMMAND_RET_AI_DIAL_CMD;
                }
                break;
            case 2803:
                if (str.equals("XK")) {
                    b10 = CommandCode.COMMAND_RET_AI_DIAL_STYLE;
                }
                break;
            case 2828:
                if (str.equals("YE")) {
                    b10 = CommandCode.COMMAND_RET_AI_DIAL_INFO;
                }
                break;
            case 2843:
                if (str.equals("YT")) {
                    b10 = CommandCode.COMMAND_RET_AI_DIAL_VTXT;
                }
                break;
            case 2855:
                if (str.equals("ZA")) {
                    b10 = CommandCode.COMMAND_RET_AI_DIAL_MAKE;
                }
                break;
            case 2867:
                if (str.equals("ZM")) {
                    b10 = CommandCode.COMMAND_RET_AI_DIAL_MAKEST;
                }
                break;
            case 2877:
                if (str.equals("ZW")) {
                    b10 = 238;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 4:
            case 17:
            case 29:
            case 50:
            case 57:
            case 113:
            case 116:
            case 202:
            case 225:
                return new int[]{1, 2, 0, 0, 2, 2};
            case 1:
                return new int[]{1, 4, 2, 3, 4, 1};
            case 2:
            case 204:
                return new int[]{4, 4, 3, 4, 2, 2};
            case 3:
            case 41:
                return new int[]{2, 4, 3, 4, 2, 2};
            case 5:
                return new int[]{1, 1, 1, 2, 2, 2};
            case 6:
            case Command.CMD_HEALTH_SETTING /* 165 */:
                return new int[]{2, 3, 2, 3, 2, 2};
            case 7:
                return new int[]{3, 4, 4, 3, 2, 2};
            case 8:
            case 63:
            case 162:
            case 186:
            case 190:
                return new int[]{4, 2, 2, 2, 2, 2};
            case 9:
                return new int[]{2, 2, 2, 2, 1, 2};
            case 10:
                return new int[]{2, 2, 3, 3, 2, 2};
            case 11:
            case 61:
            case 93:
            case 102:
            case 127:
            case 145:
            case 188:
                return new int[]{0, 0, 0, 0, 0, 2};
            case 12:
                return new int[]{0, 3, 1, 1, 3, 0};
            case 13:
                return new int[]{2, 2, 3, 4, 2, 2};
            case 14:
            case 51:
            case UMErrorCode.E_UM_BE_EMPTY_URL_PATH /* 121 */:
            case 144:
            case 172:
            case 195:
            case 224:
                return new int[]{0, 2, 2, 2, 2, 2};
            case 15:
            case 55:
            case 128:
            case 194:
                return new int[]{4, 2, 3, 3, 2, 2};
            case 16:
            case 106:
            case Command.CMD_GET_EXTERNAL_FLASH_MSG /* 214 */:
                return new int[]{1, 1, 1, 1, 2, 2};
            case 18:
                return new int[]{2, 1, 3, 2, 4, 2};
            case 19:
                return new int[]{0, 0, 1, 0, 1, 2};
            case 20:
            case 187:
            case 203:
            case FAUEnum.PR_TRACK_ERROR /* 206 */:
                return new int[]{4, 3, 4, 4, 2, 2};
            case 21:
            case 175:
            case 191:
                return new int[]{0, 0, 0, 0, 1, 2};
            case 22:
                return new int[]{1, 3, 1, 3, 4, 2};
            case 23:
            case PoiResult.Contents.FAV_BUBBLE_FIELD_NUMBER /* 84 */:
            case 92:
            case 154:
            case 226:
            case 234:
                return new int[]{4, 4, 4, 4, 2, 2};
            case 24:
                return new int[]{4, 4, 2, 3, 2, 2};
            case 25:
            case 141:
            case 177:
                return new int[]{1, 2, 2, 2, 2, 2};
            case 26:
                return new int[]{0, 2, 0, 0, 2, 2};
            case 27:
                return new int[]{3, 2, 0, 0, 2, 2};
            case 28:
                return new int[]{1, 2, 4, 4, 2, 2};
            case 30:
                return new int[]{1, 1, 1, 1, 2, 4};
            case 31:
                return new int[]{3, 2, 1, 1, 2, 2};
            case 32:
                return new int[]{3, 1, 2, 2, 3, 2};
            case 33:
                return new int[]{3, 2, 1, 0, 2, 2};
            case 34:
                return new int[]{1, 2, 3, 3, 2, 2};
            case 35:
            case 42:
                return new int[]{2, 2, 2, 1, 2, 2};
            case 36:
            case 219:
                return new int[]{0, 2, 1, 2, 3, 3};
            case 37:
            case 137:
                return new int[]{3, 3, 2, 2, 2, 2};
            case 38:
                return new int[]{4, 2, 4, 2, 2, 2};
            case 39:
            case 62:
            case 134:
                return new int[]{3, 4, 3, 3, 2, 2};
            case 40:
                return new int[]{0, 1, 0, 0, 0, 2};
            case 43:
            case 208:
                return new int[]{0, 1, 2, 2, 2, 2};
            case 44:
            case 143:
                return new int[]{4, 3, 3, 4, 2, 2};
            case 45:
                return new int[]{2, 0, 1, 1, 3, 1};
            case 46:
                return new int[]{2, 3, 3, 2, 2, 2};
            case 47:
            case 157:
                return new int[]{2, 4, 4, 4, 2, 2};
            case 48:
            case 111:
            case 161:
            case 210:
                return new int[]{4, 2, 4, 4, 2, 2};
            case 49:
                return new int[]{2, 3, 0, 1, 2, 2};
            case 52:
                return new int[]{1, 0, 1, 0, 0, 2};
            case 53:
                return new int[]{0, 0, 2, 0, 1, 2};
            case 54:
                return new int[]{0, 1, 4, 2, 2, 1};
            case 56:
                return new int[]{0, 0, 2, 0, 0, 2};
            case 58:
            case 123:
                return new int[]{3, 4, 4, 4, 2, 2};
            case 59:
            case 209:
                return new int[]{3, 3, 4, 4, 2, 2};
            case 60:
                return new int[]{1, 3, 2, 1, 2, 2};
            case 64:
                return new int[]{0, 0, 0, 0, 1, 0};
            case 65:
                return new int[]{4, 3, 4, 4, 4, 2};
            case 66:
                return new int[]{0, 0, 0, 1, 0, 2};
            case 67:
                return new int[]{3, 2, 2, 3, 2, 2};
            case 68:
            case 155:
            case 192:
                return new int[]{3, 2, 2, 2, 2, 2};
            case 69:
                return new int[]{4, 2, 4, 0, 2, 2};
            case 70:
                return new int[]{0, 2, 2, 0, 2, 2};
            case 71:
                return new int[]{1, 1, 1, 1, 0, 2};
            case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                return new int[]{3, 4, 0, 0, 2, 2};
            case PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER /* 73 */:
                return new int[]{1, 1, 3, 2, 2, 2};
            case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                return new int[]{2, 2, 0, 0, 2, 2};
            case PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER /* 75 */:
                return new int[]{1, 1, 0, 2, 2, 2};
            case PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER /* 76 */:
                return new int[]{3, 2, 3, 3, 2, 2};
            case PoiResult.Contents.CARD_TYPE_FIELD_NUMBER /* 77 */:
                return new int[]{0, 2, 1, 1, 2, 2};
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                return new int[]{3, 3, 3, 2, 2, 2};
            case PoiResult.Contents.FOUR_STATE_SWITCH_FIELD_NUMBER /* 79 */:
            case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
            case 104:
                return new int[]{0, 2, 0, 1, 2, 2};
            case PoiResult.Contents.ADS_DATA_FIELD_NUMBER /* 80 */:
            case 130:
                return new int[]{1, 2, 2, 0, 2, 2};
            case 81:
            case 199:
                return new int[]{4, 3, 2, 4, 2, 2};
            case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                return new int[]{3, 4, 4, 2, 2, 2};
            case 83:
                return new int[]{2, 1, 1, 3, 2, 2};
            case PoiResult.Contents.GUILD_BUTTON_FIELD_NUMBER /* 85 */:
                return new int[]{1, 0, 0, 0, 1, 2};
            case PoiResult.Contents.BOUND_FIELD_NUMBER /* 86 */:
                return new int[]{2, 1, 2, 1, 2, 2};
            case 87:
                return new int[]{2, 2, 4, 3, 3, 2};
            case PoiResult.Contents.GROUP_TYPE_FIELD_NUMBER /* 88 */:
                return new int[]{4, 4, 1, 2, 2, 2};
            case 89:
                return new int[]{3, 1, 1, 3, 2, 2};
            case 90:
                return new int[]{0, 1, 0, 1, 1, 0};
            case 91:
            case 115:
                return new int[]{1, 0, 0, 0, 0, 2};
            case 94:
                return new int[]{3, 1, 3, 3, 2, 4};
            case 95:
                return new int[]{1, 1, 1, 1, 1, 2};
            case 96:
                return new int[]{1, 2, 2, 3, 4, 2};
            case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
                return new int[]{1, 1, 3, 2, 2, 3};
            case RGLaneInfoModel.DEFAULT_ERROR_ID /* 99 */:
                return new int[]{3, 2, 2, 0, 2, 2};
            case 100:
                return new int[]{3, 2, 3, 2, 2, 2};
            case 101:
                return new int[]{4, 2, 3, 3, 4, 3};
            case 103:
                return new int[]{0, 1, 1, 2, 1, 2};
            case 105:
                return new int[]{2, 4, 3, 1, 2, 2};
            case 107:
                return new int[]{0, 3, 2, 3, 4, 2};
            case 108:
                return new int[]{3, 2, 1, 1, 1, 2};
            case 109:
                return new int[]{2, 1, 1, 2, 2, 2};
            case 110:
                return new int[]{1, 0, 4, 2, 2, 2};
            case 112:
            case 230:
                return new int[]{4, 3, 3, 2, 2, 2};
            case 114:
                return new int[]{0, 2, 2, 4, 4, 4};
            case 117:
                return new int[]{2, 1, 2, 2, 3, 2};
            case 118:
                return new int[]{1, 2, 1, 3, 2, 2};
            case 119:
                return new int[]{3, 1, 1, 2, 2, 2};
            case UMErrorCode.E_UM_BE_NOT_MAINPROCESS /* 120 */:
                return new int[]{2, 2, 1, 1, 2, 2};
            case UMErrorCode.E_UM_BE_ERROR_WORK_MODE /* 122 */:
            case 138:
                return new int[]{3, 2, 3, 3, 4, 2};
            case 124:
            case 168:
                return new int[]{4, 3, 3, 3, 2, 2};
            case 125:
                return new int[]{0, 1, 0, 1, 0, 2};
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                return new int[]{4, 0, 3, 2, 1, 3};
            case 129:
                return new int[]{3, 3, 1, 1, 2, 2};
            case 131:
                return new int[]{1, 0, 0, 0, 2, 2};
            case 132:
                return new int[]{2, 0, 0, 1, 3, 2};
            case 133:
                return new int[]{1, 2, 2, 3, 2, 2};
            case 135:
            case Primes.SMALL_FACTOR_LIMIT /* 211 */:
            case Command.CMD_SET_DEVICE_STORAGE /* 216 */:
            case 231:
                return new int[]{4, 2, 2, 4, 2, 2};
            case 136:
                return new int[]{1, 0, 0, 1, 3, 2};
            case 139:
                return new int[]{2, 0, 2, 2, 2, 2};
            case 140:
                return new int[]{0, 2, 4, 4, 3, 1};
            case 142:
                return new int[]{2, 1, 2, 3, 2, 2};
            case 146:
                return new int[]{3, 1, 0, 2, 2, 2};
            case 147:
                return new int[]{3, 2, 1, 3, 4, 2};
            case 148:
                return new int[]{3, 2, 2, 1, 2, 2};
            case 149:
                return new int[]{2, 4, 4, 4, 3, 2};
            case BNExpandConstraintLayout.MIN_DISTANCE /* 150 */:
                return new int[]{1, 0, 4, 1, 1, 0};
            case 151:
            case 232:
                return new int[]{3, 1, 2, 2, 2, 2};
            case 152:
                return new int[]{3, 4, 3, 2, 2, 2};
            case 153:
            case 235:
                return new int[]{2, 3, 3, 4, 2, 2};
            case 156:
                return new int[]{3, 4, 2, 1, 2, 2};
            case 158:
                return new int[]{2, 1, 4, 3, 0, 4};
            case 159:
                return new int[]{0, 0, 3, 0, 0, 2};
            case 160:
                return new int[]{2, 2, 4, 3, 2, 2};
            case Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP /* 163 */:
                return new int[]{0, 0, 1, 2, 4, 2};
            case Command.CMD_NFC_OPERATION /* 164 */:
                return new int[]{2, 3, 1, 2, 4, 2};
            case Command.CMD_SPORTS_INFO_STATUS_SYNC /* 166 */:
                return new int[]{1, 2, 4, 4, 3, 2};
            case BDLocation.TypeServerError /* 167 */:
                return new int[]{2, 2, 3, 1, 2, 2};
            case 169:
                return new int[]{2, 1, 2, 3, 2, 1};
            case 170:
                return new int[]{3, 3, 3, 3, 2, 2};
            case 171:
                return new int[]{1, 0, 2, 2, 4, 4};
            case 173:
                return new int[]{2, 0, 2, 1, 2, 0};
            case 174:
                return new int[]{3, 4, 1, 3, 2, 2};
            case 176:
                return new int[]{2, 2, 4, 1, 2, 2};
            case 178:
                return new int[]{1, 4, 4, 4, 4, 2};
            case 179:
                return new int[]{0, 3, 2, 3, 1, 2};
            case 180:
                return new int[]{0, 0, 1, 1, 3, 2};
            case 181:
                return new int[]{1, 0, 0, 1, 2, 2};
            case 182:
                return new int[]{1, 0, 0, 1, 3, 3};
            case 183:
                return new int[]{3, 3, 2, 0, 2, 2};
            case 184:
                return new int[]{3, 1, 1, 2, 2, 0};
            case 185:
            case 238:
                return new int[]{4, 2, 4, 3, 2, 2};
            case 189:
                return new int[]{2, 3, 3, 3, 1, 1};
            case Command.CMD_ADV_GET_INFO /* 193 */:
                return new int[]{0, 1, 1, 1, 2, 2};
            case 196:
                return new int[]{4, 4, 3, 2, 2, 2};
            case 197:
                return new int[]{2, 2, 3, 4, 4, 2};
            case 198:
                return new int[]{2, 4, 4, 1, 2, 2};
            case 200:
                return new int[]{2, 2, 1, 2, 2, 2};
            case 201:
                return new int[]{2, 3, 2, 1, 2, 2};
            case FAUEnum.PR_TRACK_FAILED /* 205 */:
                return new int[]{3, 2, 1, 2, 2, 2};
            case FAUEnum.PR_TRACK_NO_RESULT /* 207 */:
                return new int[]{3, 4, 1, 0, 2, 2};
            case 212:
                return new int[]{3, 1, 1, 1, 2, 2};
            case Command.CMD_GET_LOW_LATENCY_SETTINGS /* 213 */:
                return new int[]{3, 2, 4, 3, 2, 2};
            case 215:
                return new int[]{2, 4, 1, 0, 2, 2};
            case Command.CMD_GET_DEVICE_CONFIG_INFO /* 217 */:
                return new int[]{0, 0, 0, 0, 0, 0};
            case 218:
                return new int[]{3, 4, 2, 1, 3, 2};
            case 220:
                return new int[]{3, 3, 2, 3, 4, 2};
            case 221:
                return new int[]{2, 2, 4, 1, 3, 1};
            case 222:
                return new int[]{2, 1, 1, 2, 1, 2};
            case 223:
                return new int[]{1, 2, 3, 4, 3, 2};
            case 227:
                return new int[]{2, 2, 1, 1, 2, 4};
            case 228:
                return new int[]{0, 2, 1, 2, 2, 2};
            case 229:
                return new int[]{0, 0, 1, 2, 2, 2};
            case 233:
                return new int[]{1, 2, 1, 1, 2, 2};
            case 236:
                return new int[]{2, 4, 2, 1, 1, 2};
            case 237:
                return new int[]{4, 4, 4, 3, 2, 2};
            default:
                return new int[]{2, 2, 2, 2, 2, 2};
        }
    }

    /* JADX INFO: renamed from: k */
    public static long m75722k(String str, int i10) {
        int[] iArrM75721i = m75721i(C14896s.m77321d(str));
        if (i10 != 2) {
            if (i10 == 3) {
                return f79521s.get(iArrM75721i[1]).longValue();
            }
            if (i10 == 4) {
                return f79522t.get(iArrM75721i[2]).longValue();
            }
            if (i10 == 5) {
                return f79523u.get(iArrM75721i[3]).longValue();
            }
            if (i10 != 7) {
                if (i10 == 9) {
                    return f79525w.get(iArrM75721i[5]).longValue();
                }
                if (i10 != 10) {
                    return 1000000L;
                }
                return f79524v.get(iArrM75721i[4]).longValue();
            }
        }
        return f79520r.get(iArrM75721i[0]).longValue();
    }

    /* JADX INFO: renamed from: l */
    public static synchronized C14470h m75723l(Context context) {
        try {
            if (f79526x == null) {
                f79526x = new b(context).m75732a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f79526x;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m75724m(C19189m c19189m, boolean z10) {
        return z10 && !c19189m.m92690d(8);
    }

    @Override // p384i3.InterfaceC14466d
    /* JADX INFO: renamed from: a */
    public InterfaceC19176a0 mo75704a() {
        return this;
    }

    @Override // p671v2.InterfaceC19176a0
    /* JADX INFO: renamed from: b */
    public void mo75725b(InterfaceC19182f interfaceC19182f, C19189m c19189m, boolean z10) {
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #1 {all -> 0x0072, blocks: (B:3:0x0001, B:7:0x0009, B:11:0x0011, B:13:0x002e, B:23:0x0060, B:22:0x0055), top: B:38:0x0001 }] */
    @Override // p671v2.InterfaceC19176a0
    /* JADX INFO: renamed from: c */
    public synchronized void mo75726c(InterfaceC19182f interfaceC19182f, C19189m c19189m, boolean z10) throws Throwable {
        Throwable th2;
        C14470h c14470h;
        try {
            try {
                if (m75724m(c19189m, z10)) {
                    C18598a.m90018g(this.f79533g > 0);
                    long jMo90077a = this.f79530d.mo90077a();
                    int i10 = (int) (jMo90077a - this.f79534h);
                    this.f79536j += (long) i10;
                    long j10 = this.f79537k;
                    long j11 = this.f79535i;
                    this.f79537k = j10 + j11;
                    if (i10 > 0) {
                        this.f79532f.m75761c((int) Math.sqrt(j11), (j11 * 8000.0f) / i10);
                        if (this.f79536j < 2000) {
                            try {
                                if (this.f79537k >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                                    this.f79538l = (long) this.f79532f.m75764f(0.5f);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                            }
                        } else {
                            this.f79538l = (long) this.f79532f.m75764f(0.5f);
                        }
                        c14470h = this;
                        c14470h.m75730n(i10, this.f79535i, this.f79538l);
                        c14470h.f79534h = jMo90077a;
                        c14470h.f79535i = 0L;
                    } else {
                        c14470h = this;
                    }
                    c14470h.f79533g--;
                    return;
                }
                return;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        throw th2;
    }

    @Override // p671v2.InterfaceC19176a0
    /* JADX INFO: renamed from: d */
    public synchronized void mo75727d(InterfaceC19182f interfaceC19182f, C19189m c19189m, boolean z10) {
        try {
            if (m75724m(c19189m, z10)) {
                if (this.f79533g == 0) {
                    this.f79534h = this.f79530d.mo90077a();
                }
                this.f79533g++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p384i3.InterfaceC14466d
    /* JADX INFO: renamed from: e */
    public void mo75705e(Handler handler, InterfaceC14466d.a aVar) {
        C18598a.m90016e(handler);
        C18598a.m90016e(aVar);
        this.f79529c.m75709b(handler, aVar);
    }

    @Override // p671v2.InterfaceC19176a0
    /* JADX INFO: renamed from: f */
    public synchronized void mo75728f(InterfaceC19182f interfaceC19182f, C19189m c19189m, boolean z10, int i10) {
        if (m75724m(c19189m, z10)) {
            this.f79535i += (long) i10;
        }
    }

    @Override // p384i3.InterfaceC14466d
    /* JADX INFO: renamed from: g */
    public void mo75706g(InterfaceC14466d.a aVar) {
        this.f79529c.m75711d(aVar);
    }

    /* JADX INFO: renamed from: j */
    public final long m75729j(int i10) {
        Long lValueOf = this.f79528b.get(Integer.valueOf(i10));
        if (lValueOf == null) {
            lValueOf = this.f79528b.get(0);
        } else if (lValueOf.longValue() == -9223372036854775807L) {
            lValueOf = Long.valueOf(m75722k(this.f79543q, i10));
        }
        if (lValueOf == null) {
            lValueOf = 1000000L;
        }
        return lValueOf.longValue();
    }

    /* JADX INFO: renamed from: n */
    public final void m75730n(int i10, long j10, long j11) {
        if (i10 == 0 && j10 == 0 && j11 == this.f79539m) {
            return;
        }
        this.f79539m = j11;
        this.f79529c.m75710c(i10, j10, j11);
    }

    /* JADX INFO: renamed from: o */
    public final synchronized void m75731o(int i10) throws Throwable {
        Throwable th2;
        try {
            try {
                int i11 = this.f79540n;
                if (i11 != 0) {
                    try {
                        if (!this.f79531e) {
                            return;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                if (this.f79541o) {
                    i10 = this.f79542p;
                }
                if (i11 != i10 || this.f79543q == null) {
                    this.f79540n = i10;
                    if (i10 == 1 || i10 == 0 || i10 == 8) {
                        return;
                    }
                    if (this.f79543q == null) {
                        this.f79543q = C18643w0.m90380P(this.f79527a);
                    }
                    this.f79538l = m75729j(i10);
                    long jMo90077a = this.f79530d.mo90077a();
                    m75730n(this.f79533g > 0 ? (int) (jMo90077a - this.f79534h) : 0, this.f79535i, this.f79538l);
                    this.f79534h = jMo90077a;
                    this.f79535i = 0L;
                    this.f79537k = 0L;
                    this.f79536j = 0L;
                    this.f79532f.m75765g();
                    return;
                }
                return;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
        }
        throw th2;
    }
}
