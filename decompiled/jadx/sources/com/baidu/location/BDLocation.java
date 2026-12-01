package com.baidu.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.baidu.location.p075e.C3746h;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class BDLocation implements Parcelable {
    public static final String BDLOCATION_BD09LL_TO_GCJ02 = "bd09ll2gcj";
    public static final String BDLOCATION_BD09_TO_GCJ02 = "bd092gcj";
    public static final String BDLOCATION_COOR_TYPE_BD09LL = "bd09";
    public static final String BDLOCATION_COOR_TYPE_BD09MC = "bd09mc";
    public static final String BDLOCATION_COOR_TYPE_GCJ02 = "gcj02";
    public static final String BDLOCATION_COOR_TYPE_GCJ03 = "gcj03";
    public static final String BDLOCATION_COOR_TYPE_WGS84 = "wgs84";
    public static final String BDLOCATION_GCJ02_TO_BD09 = "bd09";
    public static final String BDLOCATION_GCJ02_TO_BD09LL = "bd09ll";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU = "bd_beidou";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM = "system";
    public static final String BDLOCATION_WGS84_TO_GCJ02 = "gps2gcj";
    public static final Parcelable.Creator<BDLocation> CREATOR = new Parcelable.Creator<BDLocation>() { // from class: com.baidu.location.BDLocation.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BDLocation createFromParcel(Parcel parcel) {
            return new BDLocation(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BDLocation[] newArray(int i10) {
            return new BDLocation[i10];
        }
    };
    public static final int GNSS_ACCURACY_BAD = 3;
    public static final int GNSS_ACCURACY_GOOD = 1;
    public static final int GNSS_ACCURACY_MID = 2;
    public static final int GNSS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_ACCURACY_BAD = 3;
    public static final int GPS_ACCURACY_GOOD = 1;
    public static final int GPS_ACCURACY_MID = 2;
    public static final int GPS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_RECTIFY_INDOOR = 1;
    public static final int GPS_RECTIFY_NONE = 0;
    public static final int GPS_RECTIFY_OUTDOOR = 2;
    public static final int INDOOR_LOCATION_NEARBY_SURPPORT_TRUE = 2;
    public static final int INDOOR_LOCATION_SOURCE_BLUETOOTH = 4;
    public static final int INDOOR_LOCATION_SOURCE_MAGNETIC = 2;
    public static final int INDOOR_LOCATION_SOURCE_SMALLCELLSTATION = 8;
    public static final int INDOOR_LOCATION_SOURCE_UNKNOWN = 0;
    public static final int INDOOR_LOCATION_SOURCE_WIFI = 1;
    public static final int INDOOR_LOCATION_SURPPORT_FALSE = 0;
    public static final int INDOOR_LOCATION_SURPPORT_TRUE = 1;
    public static final int INDOOR_NETWORK_STATE_HIGH = 2;
    public static final int INDOOR_NETWORK_STATE_LOW = 0;
    public static final int INDOOR_NETWORK_STATE_MIDDLE = 1;
    public static final int LOCATION_WHERE_IN_CN = 1;
    public static final int LOCATION_WHERE_OUT_CN = 0;
    public static final int LOCATION_WHERE_UNKNOW = 2;
    public static final int MOCK_GNSS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GNSS_PROBABILITY_LOW = 1;
    public static final int MOCK_GNSS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GNSS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GNSS_PROBABILITY_ZERO = 0;
    public static final int MOCK_GPS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GPS_PROBABILITY_LOW = 1;
    public static final int MOCK_GPS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GPS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GPS_PROBABILITY_ZERO = 0;
    public static final int OPERATORS_TYPE_MOBILE = 1;
    public static final int OPERATORS_TYPE_TELECOMU = 3;
    public static final int OPERATORS_TYPE_UNICOM = 2;
    public static final int OPERATORS_TYPE_UNKONW = 0;
    public static final int TYPE_BMS_HD_LOCATION = 602;
    public static final int TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL = 69;
    public static final int TYPE_HD_LOCATION = 601;
    public static final int TYPE_LANE_HD_LOCATION = 603;
    public static final int TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL = 71;
    public static final int TYPE_NO_PERMISSION_LOCATION_FAIL = 70;
    public static final int TypeCacheLocation = 65;
    public static final int TypeCoarseLocation = 160;
    public static final int TypeCriteriaException = 62;
    public static final int TypeGnssLocation = 61;
    public static final int TypeGpsLocation = 61;
    public static final int TypeNetWorkException = 63;
    public static final int TypeNetWorkLocation = 161;
    public static final int TypeNone = 0;
    public static final int TypeOffLineLocation = 66;
    public static final int TypeOffLineLocationFail = 67;
    public static final int TypeOffLineLocationNetworkFail = 68;
    public static final int TypeServerCheckFlowError = 506;
    public static final int TypeServerCheckKeyError = 505;
    public static final int TypeServerDecryptError = 162;
    public static final int TypeServerError = 167;
    public static final int USER_INDDOR_TRUE = 1;
    public static final int USER_INDOOR_FALSE = 0;
    public static final int USER_INDOOR_UNKNOW = -1;

    /* JADX INFO: renamed from: A */
    private String f16559A;

    /* JADX INFO: renamed from: B */
    private String f16560B;

    /* JADX INFO: renamed from: C */
    private String f16561C;

    /* JADX INFO: renamed from: D */
    private double f16562D;

    /* JADX INFO: renamed from: E */
    private boolean f16563E;

    /* JADX INFO: renamed from: F */
    private int f16564F;

    /* JADX INFO: renamed from: G */
    private int f16565G;

    /* JADX INFO: renamed from: H */
    private String f16566H;

    /* JADX INFO: renamed from: I */
    private int f16567I;

    /* JADX INFO: renamed from: J */
    private String f16568J;

    /* JADX INFO: renamed from: K */
    private int f16569K;

    /* JADX INFO: renamed from: L */
    private int f16570L;

    /* JADX INFO: renamed from: M */
    private int f16571M;

    /* JADX INFO: renamed from: N */
    private int f16572N;

    /* JADX INFO: renamed from: O */
    private String f16573O;

    /* JADX INFO: renamed from: P */
    private String f16574P;

    /* JADX INFO: renamed from: Q */
    private String f16575Q;

    /* JADX INFO: renamed from: R */
    private int f16576R;

    /* JADX INFO: renamed from: S */
    private List<Poi> f16577S;

    /* JADX INFO: renamed from: T */
    private String f16578T;

    /* JADX INFO: renamed from: U */
    private String f16579U;

    /* JADX INFO: renamed from: V */
    private String f16580V;

    /* JADX INFO: renamed from: W */
    private Bundle f16581W;

    /* JADX INFO: renamed from: X */
    private int f16582X;

    /* JADX INFO: renamed from: Y */
    private int f16583Y;

    /* JADX INFO: renamed from: Z */
    private long f16584Z;

    /* JADX INFO: renamed from: a */
    private int f16585a;

    /* JADX INFO: renamed from: aa */
    private String f16586aa;

    /* JADX INFO: renamed from: ab */
    private String f16587ab;

    /* JADX INFO: renamed from: ac */
    private double f16588ac;

    /* JADX INFO: renamed from: ad */
    private double f16589ad;

    /* JADX INFO: renamed from: ae */
    private boolean f16590ae;

    /* JADX INFO: renamed from: af */
    private PoiRegion f16591af;

    /* JADX INFO: renamed from: ag */
    private float f16592ag;

    /* JADX INFO: renamed from: ah */
    private double f16593ah;

    /* JADX INFO: renamed from: ai */
    private int f16594ai;

    /* JADX INFO: renamed from: aj */
    private int f16595aj;

    /* JADX INFO: renamed from: ak */
    private BDLocation f16596ak;

    /* JADX INFO: renamed from: al */
    private Bundle f16597al;

    /* JADX INFO: renamed from: am */
    private String f16598am;

    /* JADX INFO: renamed from: an */
    private long f16599an;

    /* JADX INFO: renamed from: b */
    private String f16600b;

    /* JADX INFO: renamed from: c */
    private double f16601c;

    /* JADX INFO: renamed from: d */
    private double f16602d;

    /* JADX INFO: renamed from: e */
    private boolean f16603e;

    /* JADX INFO: renamed from: f */
    private double f16604f;

    /* JADX INFO: renamed from: g */
    private boolean f16605g;

    /* JADX INFO: renamed from: h */
    private float f16606h;

    /* JADX INFO: renamed from: i */
    private boolean f16607i;

    /* JADX INFO: renamed from: j */
    private float f16608j;

    /* JADX INFO: renamed from: k */
    private String f16609k;

    /* JADX INFO: renamed from: l */
    private float f16610l;

    /* JADX INFO: renamed from: m */
    private int f16611m;

    /* JADX INFO: renamed from: n */
    private float f16612n;

    /* JADX INFO: renamed from: o */
    private boolean f16613o;

    /* JADX INFO: renamed from: p */
    private int f16614p;

    /* JADX INFO: renamed from: q */
    private float f16615q;

    /* JADX INFO: renamed from: r */
    private String f16616r;

    /* JADX INFO: renamed from: s */
    private boolean f16617s;

    /* JADX INFO: renamed from: t */
    private String f16618t;

    /* JADX INFO: renamed from: u */
    private String f16619u;

    /* JADX INFO: renamed from: v */
    private String f16620v;

    /* JADX INFO: renamed from: w */
    private String f16621w;

    /* JADX INFO: renamed from: x */
    private String f16622x;

    /* JADX INFO: renamed from: y */
    private boolean f16623y;

    /* JADX INFO: renamed from: z */
    private Address f16624z;

    /* JADX WARN: Code duplicated, block: B:229:0x04c0 A[Catch: Error -> 0x0148, Exception -> 0x014b, TRY_LEAVE, TryCatch #1 {Exception -> 0x014b, blocks: (B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:34:0x01b4, B:37:0x01c3, B:40:0x01d8, B:43:0x01e9, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:227:0x04aa), top: B:383:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:236:0x0518 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0526 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0536 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0542 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0555 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0563 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x056e A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x057c A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x0587 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:260:0x0595 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x05a0 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x05b0 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x05bc A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x05c0 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:277:0x05e9 A[Catch: Error -> 0x0148, Exception -> 0x05fe, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:279:0x05f9 A[Catch: Error -> 0x0148, Exception -> 0x05fe, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x0601  */
    /* JADX WARN: Code duplicated, block: B:284:0x0604 A[Catch: Error -> 0x0148, Exception -> 0x05fe, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:287:0x060f A[Catch: Error -> 0x0148, Exception -> 0x05fe, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:290:0x0628 A[Catch: Error -> 0x0148, Exception -> 0x05fe, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:293:0x0638 A[Catch: Error -> 0x0148, Exception -> 0x05fe, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x0648 A[Catch: Error -> 0x0148, Exception -> 0x05fe, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0669 A[Catch: Error -> 0x0148, Exception -> 0x0687, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x0673 A[Catch: Error -> 0x0148, Exception -> 0x0687, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:309:0x068f A[Catch: Error -> 0x0148, Exception -> 0x05fe, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x069b A[Catch: Error -> 0x0148, Exception -> 0x05fe, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:312:0x069f A[Catch: Error -> 0x0148, Exception -> 0x05fe, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:313:0x06a4 A[Catch: Error -> 0x0148, Exception -> 0x05fe, TRY_LEAVE, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:275:0x05db, B:277:0x05e9, B:279:0x05f9, B:284:0x0604, B:285:0x0607, B:287:0x060f, B:288:0x0620, B:290:0x0628, B:291:0x0630, B:293:0x0638, B:294:0x0640, B:296:0x0648, B:297:0x0651, B:299:0x0659, B:301:0x0669, B:303:0x0673, B:305:0x0677, B:307:0x0687, B:309:0x068f, B:311:0x069b, B:312:0x069f, B:313:0x06a4, B:316:0x06ac, B:318:0x06b4, B:320:0x06c2, B:322:0x06c8, B:323:0x06d4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:386:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:318:0x06b4 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x06be A[Catch: Error -> 0x0148, Exception -> 0x052a, TRY_LEAVE, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:322:0x06c8 A[Catch: Error -> 0x0148, Exception -> 0x06d8, TryCatch #3 {Exception -> 0x06d8, blocks: (B:320:0x06c2, B:322:0x06c8, B:323:0x06d4), top: B:385:0x06c2 }] */
    /* JADX WARN: Code duplicated, block: B:323:0x06d4 A[Catch: Error -> 0x0148, Exception -> 0x06d8, TRY_LEAVE, TryCatch #3 {Exception -> 0x06d8, blocks: (B:320:0x06c2, B:322:0x06c8, B:323:0x06d4), top: B:385:0x06c2 }] */
    /* JADX WARN: Code duplicated, block: B:326:0x06dc A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:327:0x06e0 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:330:0x06ed A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:333:0x06fd A[Catch: Error -> 0x0148, Exception -> 0x052a, TRY_LEAVE, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:338:0x070d A[Catch: all -> 0x0732, TryCatch #10 {all -> 0x0732, blocks: (B:336:0x0707, B:338:0x070d, B:340:0x0713, B:342:0x0717, B:344:0x072f), top: B:396:0x0707 }] */
    /* JADX WARN: Code duplicated, block: B:344:0x072f A[Catch: all -> 0x0732, TRY_LEAVE, TryCatch #10 {all -> 0x0732, blocks: (B:336:0x0707, B:338:0x070d, B:340:0x0713, B:342:0x0717, B:344:0x072f), top: B:396:0x0707 }] */
    /* JADX WARN: Code duplicated, block: B:352:0x074c A[Catch: all -> 0x0769, TryCatch #5 {all -> 0x0769, blocks: (B:350:0x073e, B:352:0x074c, B:354:0x0754), top: B:387:0x073e }] */
    /* JADX WARN: Code duplicated, block: B:354:0x0754 A[Catch: all -> 0x0769, TRY_LEAVE, TryCatch #5 {all -> 0x0769, blocks: (B:350:0x073e, B:352:0x074c, B:354:0x0754), top: B:387:0x073e }] */
    /* JADX WARN: Code duplicated, block: B:360:0x0777 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:268:0x05bc, B:269:0x05c0, B:272:0x05c9, B:273:0x05d3, B:316:0x06ac, B:318:0x06b4, B:324:0x06d8, B:326:0x06dc, B:328:0x06e5, B:330:0x06ed, B:331:0x06f5, B:333:0x06fd, B:347:0x0733, B:348:0x0736, B:358:0x076f, B:360:0x0777, B:357:0x076b, B:327:0x06e0, B:319:0x06be, B:315:0x06a9, B:233:0x050a, B:368:0x0791, B:369:0x0796), top: B:384:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:387:0x073e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:0x05db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x0659 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x0684 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v122 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    public BDLocation(String str) {
        boolean z10;
        ?? r10;
        boolean z11;
        JSONObject jSONObject;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        boolean z12;
        String string;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        JSONObject jSONObject2;
        int i10;
        String[] strArrSplit;
        int iOptInt;
        int iIntValue;
        JSONObject jSONObject3;
        String str18;
        String str19;
        String string2;
        String str20;
        String[] strArrSplit2;
        int iIntValue2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        this.f16585a = 0;
        this.f16600b = null;
        this.f16601c = Double.MIN_VALUE;
        this.f16602d = Double.MIN_VALUE;
        this.f16603e = false;
        this.f16604f = Double.MIN_VALUE;
        this.f16605g = false;
        this.f16606h = LlmConfig.TEMPERATURE_MIN;
        this.f16607i = false;
        this.f16608j = LlmConfig.TEMPERATURE_MIN;
        this.f16610l = LlmConfig.TEMPERATURE_MIN;
        this.f16611m = -1;
        this.f16612n = LlmConfig.TEMPERATURE_MIN;
        this.f16613o = false;
        this.f16614p = -1;
        this.f16615q = -1.0f;
        this.f16616r = null;
        this.f16617s = false;
        this.f16618t = null;
        this.f16619u = null;
        this.f16620v = null;
        this.f16621w = null;
        this.f16622x = null;
        this.f16623y = false;
        this.f16624z = new Address.Builder().build();
        this.f16559A = null;
        this.f16560B = null;
        this.f16561C = null;
        this.f16563E = false;
        this.f16564F = 0;
        this.f16565G = 1;
        this.f16566H = null;
        this.f16568J = "";
        this.f16569K = -1;
        this.f16570L = 0;
        this.f16571M = 2;
        this.f16572N = 0;
        this.f16573O = null;
        this.f16574P = null;
        this.f16575Q = null;
        this.f16576R = -1;
        this.f16577S = null;
        this.f16578T = null;
        this.f16579U = null;
        this.f16580V = null;
        this.f16581W = new Bundle();
        this.f16582X = 0;
        this.f16583Y = 0;
        this.f16584Z = 0L;
        this.f16586aa = null;
        this.f16587ab = null;
        this.f16588ac = Double.MIN_VALUE;
        this.f16589ad = Double.MIN_VALUE;
        this.f16590ae = false;
        this.f16591af = null;
        this.f16592ag = -1.0f;
        this.f16593ah = -1.0d;
        this.f16594ai = 0;
        this.f16595aj = -1;
        this.f16597al = null;
        this.f16598am = null;
        this.f16599an = -1L;
        if (str == null || str.equals("")) {
            return;
        }
        try {
            try {
                try {
                    JSONObject jSONObject4 = new JSONObject(str);
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("result");
                    int i11 = Integer.parseInt(jSONObject5.getString(C11869f.f67394U));
                    setLocType(i11);
                    setTime(jSONObject5.getString("time"));
                    String str21 = "x";
                    try {
                        if (i11 == 61) {
                            JSONObject jSONObject6 = jSONObject4.getJSONObject("content");
                            JSONObject jSONObject7 = jSONObject6.getJSONObject("point");
                            setLatitude(Double.parseDouble(jSONObject7.getString("y")));
                            setLongitude(Double.parseDouble(jSONObject7.getString("x")));
                            setRadius(Float.parseFloat(jSONObject6.getString("radius")));
                            setSpeed(Float.parseFloat(jSONObject6.getString("s")));
                            setDirection(Float.parseFloat(jSONObject6.getString("d")));
                            setSatelliteNumber(Integer.parseInt(jSONObject6.getString("n")));
                            if (jSONObject6.has("is_mock")) {
                                setMockGpsStrategy(jSONObject6.getInt("is_mock"));
                            }
                            if (jSONObject6.has(C11807bt.f67029aM)) {
                                try {
                                    setAltitude(jSONObject6.getDouble(C11807bt.f67029aM));
                                } catch (Exception unused) {
                                }
                            }
                            try {
                                if (jSONObject6.has("in_cn")) {
                                    setLocationWhere(Integer.parseInt(jSONObject6.getString("in_cn")));
                                } else {
                                    setLocationWhere(1);
                                }
                            } catch (Exception unused2) {
                            }
                            if (this.f16565G == 0) {
                                setCoorType("wgs84");
                                return;
                            } else {
                                setCoorType("gcj02");
                                return;
                            }
                        }
                        if (i11 != 161) {
                            if (i11 != 66 && i11 != 68) {
                                if (i11 == 167) {
                                    setLocationWhere(2);
                                    return;
                                }
                                return;
                            }
                            JSONObject jSONObject8 = jSONObject4.getJSONObject("content");
                            JSONObject jSONObject9 = jSONObject8.getJSONObject("point");
                            setLatitude(Double.parseDouble(jSONObject9.getString("y")));
                            setLongitude(Double.parseDouble(jSONObject9.getString("x")));
                            setRadius(Float.parseFloat(jSONObject8.getString("radius")));
                            m15674a(Boolean.valueOf(Boolean.parseBoolean(jSONObject8.getString("isCellChanged"))));
                            setCoorType("gcj02");
                            return;
                        }
                        JSONObject jSONObject10 = jSONObject4.getJSONObject("content");
                        JSONObject jSONObject11 = jSONObject10.getJSONObject("point");
                        setLatitude(Double.parseDouble(jSONObject11.getString("y")));
                        setLongitude(Double.parseDouble(jSONObject11.getString("x")));
                        setRadius(Float.parseFloat(jSONObject10.getString("radius")));
                        if (jSONObject10.has(C11869f.f67379F)) {
                            setTraffic(jSONObject10.getString(C11869f.f67379F));
                        }
                        if (jSONObject10.has("traffic_prop")) {
                            setTrafficConfidence(Float.parseFloat(jSONObject10.optString("traffic_prop")));
                        }
                        if (jSONObject10.has("is_station")) {
                            setIsTrafficStation(jSONObject10.optInt("is_station"));
                        }
                        if (jSONObject10.has("traffic_skip_prop")) {
                            setTrafficSkipProb(Float.parseFloat(jSONObject10.optString("traffic_skip_prop")));
                        }
                        if (jSONObject10.has("sema")) {
                            JSONObject jSONObject12 = jSONObject10.getJSONObject("sema");
                            if (jSONObject12.has("aptag")) {
                                String string9 = jSONObject12.getString("aptag");
                                if (TextUtils.isEmpty(string9)) {
                                    this.f16620v = "";
                                } else {
                                    this.f16620v = string9;
                                }
                            }
                            if (jSONObject12.has("aptagd")) {
                                JSONArray jSONArray = jSONObject12.getJSONObject("aptagd").getJSONArray("pois");
                                ArrayList arrayList = new ArrayList();
                                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                                    JSONObject jSONObject13 = jSONArray.getJSONObject(i12);
                                    arrayList.add(new Poi(jSONObject13.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID), jSONObject13.getString("pname"), jSONObject13.getDouble("pr"), jSONObject13.has("tags") ? jSONObject13.getString("tags") : "", jSONObject13.has("addr") ? jSONObject13.getString("addr") : ""));
                                }
                                this.f16577S = arrayList;
                            }
                            if (jSONObject12.has("poiregion")) {
                                String string10 = jSONObject12.getString("poiregion");
                                if (!TextUtils.isEmpty(string10)) {
                                    this.f16621w = string10;
                                }
                            }
                            if (jSONObject12.has("poi_regions")) {
                                JSONObject jSONObject14 = jSONObject12.getJSONObject("poi_regions");
                                this.f16591af = new PoiRegion(jSONObject14.has("direction_desc") ? jSONObject14.getString("direction_desc") : "", jSONObject14.has("name") ? jSONObject14.getString("name") : "", jSONObject14.has(MapItem.KEY_CLICK_TAG) ? jSONObject14.getString(MapItem.KEY_CLICK_TAG) : "", jSONObject14.has("uid") ? jSONObject14.getString("uid") : "", jSONObject14.has(MapBundleKey.MapObjKey.OBJ_BID) ? jSONObject14.getString(MapBundleKey.MapObjKey.OBJ_BID) : "");
                            }
                            if (jSONObject12.has("regular")) {
                                String string11 = jSONObject12.getString("regular");
                                if (!TextUtils.isEmpty(string11)) {
                                    this.f16622x = string11;
                                }
                            }
                        }
                        boolean zHas = jSONObject10.has("addr");
                        String str22 = SystemInfoUtil.COMMA;
                        if (zHas) {
                            try {
                                jSONObject = jSONObject10.getJSONObject("addr");
                                z11 = true;
                            } catch (Exception unused3) {
                                z11 = false;
                                jSONObject = null;
                            }
                            if (jSONObject != null) {
                                String string12 = jSONObject.has("city") ? jSONObject.getString("city") : "";
                                String string13 = jSONObject.has("city_code") ? jSONObject.getString("city_code") : "";
                                string = jSONObject.has(C11807bt.f67004O) ? jSONObject.getString(C11807bt.f67004O) : "";
                                String string14 = jSONObject.has("country_code") ? jSONObject.getString("country_code") : "";
                                String string15 = jSONObject.has("province") ? jSONObject.getString("province") : "";
                                String str23 = string12;
                                String string16 = jSONObject.has("district") ? jSONObject.getString("district") : "";
                                String string17 = jSONObject.has("street") ? jSONObject.getString("street") : "";
                                String string18 = jSONObject.has("street_number") ? jSONObject.getString("street_number") : "";
                                String string19 = jSONObject.has("adcode") ? jSONObject.getString("adcode") : "";
                                String string20 = jSONObject.has("town") ? jSONObject.getString("town") : null;
                                String string21 = jSONObject.has("town_code") ? jSONObject.getString("town_code") : "";
                                String str24 = string18;
                                z12 = z11;
                                str15 = string21;
                                str6 = str24;
                                str10 = str23;
                                str12 = string14;
                                str11 = "y";
                                str13 = string15;
                                str5 = string16;
                                str7 = string13;
                                str3 = string17;
                                str16 = string19;
                                str14 = string20;
                            } else {
                                try {
                                    String[] strArrSplit3 = jSONObject10.getString("addr").split(SystemInfoUtil.COMMA);
                                    int length = strArrSplit3.length;
                                    str2 = length > 0 ? strArrSplit3[0] : null;
                                    if (length > 1) {
                                        try {
                                            str4 = strArrSplit3[1];
                                        } catch (Exception e10) {
                                            e = e10;
                                            str3 = null;
                                            str4 = null;
                                            str5 = null;
                                            str6 = null;
                                            str7 = null;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            z12 = false;
                                            string = str8;
                                            str12 = str9;
                                            str13 = str2;
                                            str14 = null;
                                            str15 = null;
                                            str16 = null;
                                            if (z12) {
                                                this.f16624z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                this.f16617s = true;
                                            }
                                            if (jSONObject10.has("floor")) {
                                                string8 = jSONObject10.getString("floor");
                                                this.f16559A = string8;
                                                if (TextUtils.isEmpty(string8)) {
                                                    this.f16559A = null;
                                                }
                                            }
                                            if (jSONObject10.has("indoor")) {
                                                string7 = jSONObject10.getString("indoor");
                                                if (!TextUtils.isEmpty(string7)) {
                                                    setUserIndoorState(Integer.valueOf(string7).intValue());
                                                }
                                            }
                                            if (jSONObject10.has("loctp")) {
                                                string6 = jSONObject10.getString("loctp");
                                                this.f16566H = string6;
                                                if (TextUtils.isEmpty(string6)) {
                                                    this.f16566H = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldgid")) {
                                                string5 = jSONObject10.getString("bldgid");
                                                this.f16560B = string5;
                                                if (TextUtils.isEmpty(string5)) {
                                                    this.f16560B = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldg")) {
                                                string4 = jSONObject10.getString("bldg");
                                                this.f16561C = string4;
                                                if (TextUtils.isEmpty(string4)) {
                                                    this.f16561C = null;
                                                }
                                            }
                                            if (jSONObject10.has("acc")) {
                                                this.f16562D = jSONObject10.getDouble("acc");
                                            }
                                            if (jSONObject10.has("ibav")) {
                                                string3 = jSONObject10.getString("ibav");
                                                if (TextUtils.isEmpty(string3)) {
                                                    this.f16564F = 0;
                                                } else {
                                                    this.f16564F = Integer.valueOf(string3).intValue();
                                                }
                                            }
                                            if (jSONObject10.has("indoorflags")) {
                                                try {
                                                    jSONObject2 = jSONObject10.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.f16573O = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.f16574P = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        try {
                                                            for (String str25 : jSONObject2.getString("ret_fields").split("\\|")) {
                                                                strArrSplit = str25.split("=");
                                                                if (strArrSplit == null) {
                                                                }
                                                            }
                                                        } catch (Exception unused4) {
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                } catch (Exception e11) {
                                                    e11.printStackTrace();
                                                }
                                            }
                                            if (jSONObject10.has("gpscs")) {
                                                setGpsCheckStatus(jSONObject10.getInt("gpscs"));
                                            } else {
                                                setGpsCheckStatus(0);
                                            }
                                            if (jSONObject10.has("in_cn")) {
                                                setLocationWhere(Integer.parseInt(jSONObject10.getString("in_cn")));
                                            } else {
                                                setLocationWhere(1);
                                            }
                                            if (this.f16565G == 0) {
                                                setCoorType("wgs84");
                                            } else {
                                                setCoorType("gcj02");
                                            }
                                            if (jSONObject10.has(MapItem.KEY_IS_MAP_ITEM)) {
                                                this.f16586aa = jSONObject10.getString(MapItem.KEY_IS_MAP_ITEM);
                                            }
                                            if (jSONObject10.has("navi_client")) {
                                                str20 = str22;
                                                try {
                                                    if (string2.contains(str20)) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f16590ae = true;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th2.printStackTrace();
                                                }
                                            }
                                            if (jSONObject10.has("nrl_point")) {
                                                try {
                                                    jSONObject3 = jSONObject10.getJSONObject("nrl_point");
                                                    str18 = str21;
                                                    if (jSONObject3.has(str18)) {
                                                        str19 = str11;
                                                        if (jSONObject3.has(str19)) {
                                                            this.f16588ac = Double.parseDouble(jSONObject3.getString(str19));
                                                            this.f16589ad = Double.parseDouble(jSONObject3.getString(str18));
                                                        }
                                                    }
                                                } catch (Throwable unused5) {
                                                    this.f16588ac = Double.MIN_VALUE;
                                                    this.f16589ad = Double.MIN_VALUE;
                                                }
                                            }
                                            if (jSONObject10.has("loc_nlp")) {
                                                setSemanticParams(jSONObject10.getString("loc_nlp"));
                                            }
                                        }
                                    } else {
                                        str4 = null;
                                    }
                                    if (length > 2) {
                                        try {
                                            str5 = strArrSplit3[2];
                                        } catch (Exception e12) {
                                            e = e12;
                                            str3 = null;
                                            str5 = null;
                                            str6 = null;
                                            str7 = null;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            z12 = false;
                                            string = str8;
                                            str12 = str9;
                                            str13 = str2;
                                            str14 = null;
                                            str15 = null;
                                            str16 = null;
                                            if (z12) {
                                                this.f16624z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                this.f16617s = true;
                                            }
                                            if (jSONObject10.has("floor")) {
                                                string8 = jSONObject10.getString("floor");
                                                this.f16559A = string8;
                                                if (TextUtils.isEmpty(string8)) {
                                                    this.f16559A = null;
                                                }
                                            }
                                            if (jSONObject10.has("indoor")) {
                                                string7 = jSONObject10.getString("indoor");
                                                if (!TextUtils.isEmpty(string7)) {
                                                    setUserIndoorState(Integer.valueOf(string7).intValue());
                                                }
                                            }
                                            if (jSONObject10.has("loctp")) {
                                                string6 = jSONObject10.getString("loctp");
                                                this.f16566H = string6;
                                                if (TextUtils.isEmpty(string6)) {
                                                    this.f16566H = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldgid")) {
                                                string5 = jSONObject10.getString("bldgid");
                                                this.f16560B = string5;
                                                if (TextUtils.isEmpty(string5)) {
                                                    this.f16560B = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldg")) {
                                                string4 = jSONObject10.getString("bldg");
                                                this.f16561C = string4;
                                                if (TextUtils.isEmpty(string4)) {
                                                    this.f16561C = null;
                                                }
                                            }
                                            if (jSONObject10.has("acc")) {
                                                this.f16562D = jSONObject10.getDouble("acc");
                                            }
                                            if (jSONObject10.has("ibav")) {
                                                string3 = jSONObject10.getString("ibav");
                                                if (TextUtils.isEmpty(string3)) {
                                                    this.f16564F = 0;
                                                } else {
                                                    this.f16564F = Integer.valueOf(string3).intValue();
                                                }
                                            }
                                            if (jSONObject10.has("indoorflags")) {
                                                jSONObject2 = jSONObject10.getJSONObject("indoorflags");
                                                if (jSONObject2.has("area")) {
                                                    iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                    if (iIntValue == 0) {
                                                        setIndoorLocationSurpport(2);
                                                    } else if (iIntValue == 1) {
                                                        setIndoorLocationSurpport(1);
                                                    }
                                                }
                                                if (jSONObject2.has("support")) {
                                                    setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                }
                                                if (jSONObject2.has("inbldg")) {
                                                    this.f16573O = jSONObject2.getString("inbldg");
                                                }
                                                if (jSONObject2.has("inbldgid")) {
                                                    this.f16574P = jSONObject2.getString("inbldgid");
                                                }
                                                if (jSONObject2.has("polygon")) {
                                                    setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                }
                                                if (jSONObject2.has("ret_fields")) {
                                                    while (i10 < r4) {
                                                        strArrSplit = str25.split("=");
                                                        if (strArrSplit == null) {
                                                        }
                                                    }
                                                }
                                                if (jSONObject2.has("inout_ble")) {
                                                    iOptInt = jSONObject2.optInt("inout_ble");
                                                    setInOutStatus(iOptInt);
                                                    if (iOptInt == 1) {
                                                        setIsInIndoorPark(true);
                                                    } else {
                                                        setIsInIndoorPark(false);
                                                    }
                                                } else {
                                                    setInOutStatus(-1);
                                                }
                                            }
                                            if (jSONObject10.has("gpscs")) {
                                                setGpsCheckStatus(jSONObject10.getInt("gpscs"));
                                            } else {
                                                setGpsCheckStatus(0);
                                            }
                                            if (jSONObject10.has("in_cn")) {
                                                setLocationWhere(Integer.parseInt(jSONObject10.getString("in_cn")));
                                            } else {
                                                setLocationWhere(1);
                                            }
                                            if (this.f16565G == 0) {
                                                setCoorType("wgs84");
                                            } else {
                                                setCoorType("gcj02");
                                            }
                                            if (jSONObject10.has(MapItem.KEY_IS_MAP_ITEM)) {
                                                this.f16586aa = jSONObject10.getString(MapItem.KEY_IS_MAP_ITEM);
                                            }
                                            if (jSONObject10.has("navi_client")) {
                                                str20 = str22;
                                                if (string2.contains(str20)) {
                                                    iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                    Integer.valueOf(strArrSplit2[1]).getClass();
                                                    if (iIntValue2 > 0) {
                                                        this.f16590ae = true;
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("nrl_point")) {
                                                jSONObject3 = jSONObject10.getJSONObject("nrl_point");
                                                str18 = str21;
                                                if (jSONObject3.has(str18)) {
                                                    str19 = str11;
                                                    if (jSONObject3.has(str19)) {
                                                        this.f16588ac = Double.parseDouble(jSONObject3.getString(str19));
                                                        this.f16589ad = Double.parseDouble(jSONObject3.getString(str18));
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("loc_nlp")) {
                                                setSemanticParams(jSONObject10.getString("loc_nlp"));
                                            }
                                        }
                                    } else {
                                        str5 = null;
                                    }
                                    if (length > 3) {
                                        try {
                                            str3 = strArrSplit3[3];
                                        } catch (Exception e13) {
                                            e = e13;
                                            str3 = null;
                                            str6 = null;
                                            str7 = null;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            z12 = false;
                                            string = str8;
                                            str12 = str9;
                                            str13 = str2;
                                            str14 = null;
                                            str15 = null;
                                            str16 = null;
                                            if (z12) {
                                                this.f16624z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                this.f16617s = true;
                                            }
                                            if (jSONObject10.has("floor")) {
                                                string8 = jSONObject10.getString("floor");
                                                this.f16559A = string8;
                                                if (TextUtils.isEmpty(string8)) {
                                                    this.f16559A = null;
                                                }
                                            }
                                            if (jSONObject10.has("indoor")) {
                                                string7 = jSONObject10.getString("indoor");
                                                if (!TextUtils.isEmpty(string7)) {
                                                    setUserIndoorState(Integer.valueOf(string7).intValue());
                                                }
                                            }
                                            if (jSONObject10.has("loctp")) {
                                                string6 = jSONObject10.getString("loctp");
                                                this.f16566H = string6;
                                                if (TextUtils.isEmpty(string6)) {
                                                    this.f16566H = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldgid")) {
                                                string5 = jSONObject10.getString("bldgid");
                                                this.f16560B = string5;
                                                if (TextUtils.isEmpty(string5)) {
                                                    this.f16560B = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldg")) {
                                                string4 = jSONObject10.getString("bldg");
                                                this.f16561C = string4;
                                                if (TextUtils.isEmpty(string4)) {
                                                    this.f16561C = null;
                                                }
                                            }
                                            if (jSONObject10.has("acc")) {
                                                this.f16562D = jSONObject10.getDouble("acc");
                                            }
                                            if (jSONObject10.has("ibav")) {
                                                string3 = jSONObject10.getString("ibav");
                                                if (TextUtils.isEmpty(string3)) {
                                                    this.f16564F = 0;
                                                } else {
                                                    this.f16564F = Integer.valueOf(string3).intValue();
                                                }
                                            }
                                            if (jSONObject10.has("indoorflags")) {
                                                jSONObject2 = jSONObject10.getJSONObject("indoorflags");
                                                if (jSONObject2.has("area")) {
                                                    iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                    if (iIntValue == 0) {
                                                        setIndoorLocationSurpport(2);
                                                    } else if (iIntValue == 1) {
                                                        setIndoorLocationSurpport(1);
                                                    }
                                                }
                                                if (jSONObject2.has("support")) {
                                                    setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                }
                                                if (jSONObject2.has("inbldg")) {
                                                    this.f16573O = jSONObject2.getString("inbldg");
                                                }
                                                if (jSONObject2.has("inbldgid")) {
                                                    this.f16574P = jSONObject2.getString("inbldgid");
                                                }
                                                if (jSONObject2.has("polygon")) {
                                                    setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                }
                                                if (jSONObject2.has("ret_fields")) {
                                                    while (i10 < r4) {
                                                        strArrSplit = str25.split("=");
                                                        if (strArrSplit == null) {
                                                        }
                                                    }
                                                }
                                                if (jSONObject2.has("inout_ble")) {
                                                    iOptInt = jSONObject2.optInt("inout_ble");
                                                    setInOutStatus(iOptInt);
                                                    if (iOptInt == 1) {
                                                        setIsInIndoorPark(true);
                                                    } else {
                                                        setIsInIndoorPark(false);
                                                    }
                                                } else {
                                                    setInOutStatus(-1);
                                                }
                                            }
                                            if (jSONObject10.has("gpscs")) {
                                                setGpsCheckStatus(jSONObject10.getInt("gpscs"));
                                            } else {
                                                setGpsCheckStatus(0);
                                            }
                                            if (jSONObject10.has("in_cn")) {
                                                setLocationWhere(Integer.parseInt(jSONObject10.getString("in_cn")));
                                            } else {
                                                setLocationWhere(1);
                                            }
                                            if (this.f16565G == 0) {
                                                setCoorType("wgs84");
                                            } else {
                                                setCoorType("gcj02");
                                            }
                                            if (jSONObject10.has(MapItem.KEY_IS_MAP_ITEM)) {
                                                this.f16586aa = jSONObject10.getString(MapItem.KEY_IS_MAP_ITEM);
                                            }
                                            if (jSONObject10.has("navi_client")) {
                                                str20 = str22;
                                                if (string2.contains(str20)) {
                                                    iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                    Integer.valueOf(strArrSplit2[1]).getClass();
                                                    if (iIntValue2 > 0) {
                                                        this.f16590ae = true;
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("nrl_point")) {
                                                jSONObject3 = jSONObject10.getJSONObject("nrl_point");
                                                str18 = str21;
                                                if (jSONObject3.has(str18)) {
                                                    str19 = str11;
                                                    if (jSONObject3.has(str19)) {
                                                        this.f16588ac = Double.parseDouble(jSONObject3.getString(str19));
                                                        this.f16589ad = Double.parseDouble(jSONObject3.getString(str18));
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("loc_nlp")) {
                                                setSemanticParams(jSONObject10.getString("loc_nlp"));
                                            }
                                        }
                                    } else {
                                        str3 = null;
                                    }
                                    if (length > 4) {
                                        try {
                                            str6 = strArrSplit3[4];
                                        } catch (Exception e14) {
                                            e = e14;
                                            str6 = null;
                                            str7 = null;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            z12 = false;
                                            string = str8;
                                            str12 = str9;
                                            str13 = str2;
                                            str14 = null;
                                            str15 = null;
                                            str16 = null;
                                            if (z12) {
                                                this.f16624z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                this.f16617s = true;
                                            }
                                            if (jSONObject10.has("floor")) {
                                                string8 = jSONObject10.getString("floor");
                                                this.f16559A = string8;
                                                if (TextUtils.isEmpty(string8)) {
                                                    this.f16559A = null;
                                                }
                                            }
                                            if (jSONObject10.has("indoor")) {
                                                string7 = jSONObject10.getString("indoor");
                                                if (!TextUtils.isEmpty(string7)) {
                                                    setUserIndoorState(Integer.valueOf(string7).intValue());
                                                }
                                            }
                                            if (jSONObject10.has("loctp")) {
                                                string6 = jSONObject10.getString("loctp");
                                                this.f16566H = string6;
                                                if (TextUtils.isEmpty(string6)) {
                                                    this.f16566H = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldgid")) {
                                                string5 = jSONObject10.getString("bldgid");
                                                this.f16560B = string5;
                                                if (TextUtils.isEmpty(string5)) {
                                                    this.f16560B = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldg")) {
                                                string4 = jSONObject10.getString("bldg");
                                                this.f16561C = string4;
                                                if (TextUtils.isEmpty(string4)) {
                                                    this.f16561C = null;
                                                }
                                            }
                                            if (jSONObject10.has("acc")) {
                                                this.f16562D = jSONObject10.getDouble("acc");
                                            }
                                            if (jSONObject10.has("ibav")) {
                                                string3 = jSONObject10.getString("ibav");
                                                if (TextUtils.isEmpty(string3)) {
                                                    this.f16564F = 0;
                                                } else {
                                                    this.f16564F = Integer.valueOf(string3).intValue();
                                                }
                                            }
                                            if (jSONObject10.has("indoorflags")) {
                                                jSONObject2 = jSONObject10.getJSONObject("indoorflags");
                                                if (jSONObject2.has("area")) {
                                                    iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                    if (iIntValue == 0) {
                                                        setIndoorLocationSurpport(2);
                                                    } else if (iIntValue == 1) {
                                                        setIndoorLocationSurpport(1);
                                                    }
                                                }
                                                if (jSONObject2.has("support")) {
                                                    setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                }
                                                if (jSONObject2.has("inbldg")) {
                                                    this.f16573O = jSONObject2.getString("inbldg");
                                                }
                                                if (jSONObject2.has("inbldgid")) {
                                                    this.f16574P = jSONObject2.getString("inbldgid");
                                                }
                                                if (jSONObject2.has("polygon")) {
                                                    setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                }
                                                if (jSONObject2.has("ret_fields")) {
                                                    while (i10 < r4) {
                                                        strArrSplit = str25.split("=");
                                                        if (strArrSplit == null) {
                                                        }
                                                    }
                                                }
                                                if (jSONObject2.has("inout_ble")) {
                                                    iOptInt = jSONObject2.optInt("inout_ble");
                                                    setInOutStatus(iOptInt);
                                                    if (iOptInt == 1) {
                                                        setIsInIndoorPark(true);
                                                    } else {
                                                        setIsInIndoorPark(false);
                                                    }
                                                } else {
                                                    setInOutStatus(-1);
                                                }
                                            }
                                            if (jSONObject10.has("gpscs")) {
                                                setGpsCheckStatus(jSONObject10.getInt("gpscs"));
                                            } else {
                                                setGpsCheckStatus(0);
                                            }
                                            if (jSONObject10.has("in_cn")) {
                                                setLocationWhere(Integer.parseInt(jSONObject10.getString("in_cn")));
                                            } else {
                                                setLocationWhere(1);
                                            }
                                            if (this.f16565G == 0) {
                                                setCoorType("wgs84");
                                            } else {
                                                setCoorType("gcj02");
                                            }
                                            if (jSONObject10.has(MapItem.KEY_IS_MAP_ITEM)) {
                                                this.f16586aa = jSONObject10.getString(MapItem.KEY_IS_MAP_ITEM);
                                            }
                                            if (jSONObject10.has("navi_client")) {
                                                str20 = str22;
                                                if (string2.contains(str20)) {
                                                    iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                    Integer.valueOf(strArrSplit2[1]).getClass();
                                                    if (iIntValue2 > 0) {
                                                        this.f16590ae = true;
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("nrl_point")) {
                                                jSONObject3 = jSONObject10.getJSONObject("nrl_point");
                                                str18 = str21;
                                                if (jSONObject3.has(str18)) {
                                                    str19 = str11;
                                                    if (jSONObject3.has(str19)) {
                                                        this.f16588ac = Double.parseDouble(jSONObject3.getString(str19));
                                                        this.f16589ad = Double.parseDouble(jSONObject3.getString(str18));
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("loc_nlp")) {
                                                setSemanticParams(jSONObject10.getString("loc_nlp"));
                                            }
                                        }
                                    } else {
                                        str6 = null;
                                    }
                                    if (length > 5) {
                                        try {
                                            str7 = strArrSplit3[5];
                                        } catch (Exception e15) {
                                            e = e15;
                                            str7 = null;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            z12 = false;
                                            string = str8;
                                            str12 = str9;
                                            str13 = str2;
                                            str14 = null;
                                            str15 = null;
                                            str16 = null;
                                            if (z12) {
                                                this.f16624z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                this.f16617s = true;
                                            }
                                            if (jSONObject10.has("floor")) {
                                                string8 = jSONObject10.getString("floor");
                                                this.f16559A = string8;
                                                if (TextUtils.isEmpty(string8)) {
                                                    this.f16559A = null;
                                                }
                                            }
                                            if (jSONObject10.has("indoor")) {
                                                string7 = jSONObject10.getString("indoor");
                                                if (!TextUtils.isEmpty(string7)) {
                                                    setUserIndoorState(Integer.valueOf(string7).intValue());
                                                }
                                            }
                                            if (jSONObject10.has("loctp")) {
                                                string6 = jSONObject10.getString("loctp");
                                                this.f16566H = string6;
                                                if (TextUtils.isEmpty(string6)) {
                                                    this.f16566H = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldgid")) {
                                                string5 = jSONObject10.getString("bldgid");
                                                this.f16560B = string5;
                                                if (TextUtils.isEmpty(string5)) {
                                                    this.f16560B = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldg")) {
                                                string4 = jSONObject10.getString("bldg");
                                                this.f16561C = string4;
                                                if (TextUtils.isEmpty(string4)) {
                                                    this.f16561C = null;
                                                }
                                            }
                                            if (jSONObject10.has("acc")) {
                                                this.f16562D = jSONObject10.getDouble("acc");
                                            }
                                            if (jSONObject10.has("ibav")) {
                                                string3 = jSONObject10.getString("ibav");
                                                if (TextUtils.isEmpty(string3)) {
                                                    this.f16564F = 0;
                                                } else {
                                                    this.f16564F = Integer.valueOf(string3).intValue();
                                                }
                                            }
                                            if (jSONObject10.has("indoorflags")) {
                                                jSONObject2 = jSONObject10.getJSONObject("indoorflags");
                                                if (jSONObject2.has("area")) {
                                                    iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                    if (iIntValue == 0) {
                                                        setIndoorLocationSurpport(2);
                                                    } else if (iIntValue == 1) {
                                                        setIndoorLocationSurpport(1);
                                                    }
                                                }
                                                if (jSONObject2.has("support")) {
                                                    setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                }
                                                if (jSONObject2.has("inbldg")) {
                                                    this.f16573O = jSONObject2.getString("inbldg");
                                                }
                                                if (jSONObject2.has("inbldgid")) {
                                                    this.f16574P = jSONObject2.getString("inbldgid");
                                                }
                                                if (jSONObject2.has("polygon")) {
                                                    setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                }
                                                if (jSONObject2.has("ret_fields")) {
                                                    while (i10 < r4) {
                                                        strArrSplit = str25.split("=");
                                                        if (strArrSplit == null) {
                                                        }
                                                    }
                                                }
                                                if (jSONObject2.has("inout_ble")) {
                                                    iOptInt = jSONObject2.optInt("inout_ble");
                                                    setInOutStatus(iOptInt);
                                                    if (iOptInt == 1) {
                                                        setIsInIndoorPark(true);
                                                    } else {
                                                        setIsInIndoorPark(false);
                                                    }
                                                } else {
                                                    setInOutStatus(-1);
                                                }
                                            }
                                            if (jSONObject10.has("gpscs")) {
                                                setGpsCheckStatus(jSONObject10.getInt("gpscs"));
                                            } else {
                                                setGpsCheckStatus(0);
                                            }
                                            if (jSONObject10.has("in_cn")) {
                                                setLocationWhere(Integer.parseInt(jSONObject10.getString("in_cn")));
                                            } else {
                                                setLocationWhere(1);
                                            }
                                            if (this.f16565G == 0) {
                                                setCoorType("wgs84");
                                            } else {
                                                setCoorType("gcj02");
                                            }
                                            if (jSONObject10.has(MapItem.KEY_IS_MAP_ITEM)) {
                                                this.f16586aa = jSONObject10.getString(MapItem.KEY_IS_MAP_ITEM);
                                            }
                                            if (jSONObject10.has("navi_client")) {
                                                str20 = str22;
                                                if (string2.contains(str20)) {
                                                    iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                    Integer.valueOf(strArrSplit2[1]).getClass();
                                                    if (iIntValue2 > 0) {
                                                        this.f16590ae = true;
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("nrl_point")) {
                                                jSONObject3 = jSONObject10.getJSONObject("nrl_point");
                                                str18 = str21;
                                                if (jSONObject3.has(str18)) {
                                                    str19 = str11;
                                                    if (jSONObject3.has(str19)) {
                                                        this.f16588ac = Double.parseDouble(jSONObject3.getString(str19));
                                                        this.f16589ad = Double.parseDouble(jSONObject3.getString(str18));
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("loc_nlp")) {
                                                setSemanticParams(jSONObject10.getString("loc_nlp"));
                                            }
                                        }
                                    } else {
                                        str7 = null;
                                    }
                                    String str26 = str2;
                                    if (length > 6) {
                                        try {
                                            str8 = strArrSplit3[6];
                                        } catch (Exception e16) {
                                            e = e16;
                                            str2 = str26;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            z12 = false;
                                            string = str8;
                                            str12 = str9;
                                            str13 = str2;
                                            str14 = null;
                                            str15 = null;
                                            str16 = null;
                                            if (z12) {
                                                this.f16624z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                this.f16617s = true;
                                            }
                                            if (jSONObject10.has("floor")) {
                                                string8 = jSONObject10.getString("floor");
                                                this.f16559A = string8;
                                                if (TextUtils.isEmpty(string8)) {
                                                    this.f16559A = null;
                                                }
                                            }
                                            if (jSONObject10.has("indoor")) {
                                                string7 = jSONObject10.getString("indoor");
                                                if (!TextUtils.isEmpty(string7)) {
                                                    setUserIndoorState(Integer.valueOf(string7).intValue());
                                                }
                                            }
                                            if (jSONObject10.has("loctp")) {
                                                string6 = jSONObject10.getString("loctp");
                                                this.f16566H = string6;
                                                if (TextUtils.isEmpty(string6)) {
                                                    this.f16566H = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldgid")) {
                                                string5 = jSONObject10.getString("bldgid");
                                                this.f16560B = string5;
                                                if (TextUtils.isEmpty(string5)) {
                                                    this.f16560B = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldg")) {
                                                string4 = jSONObject10.getString("bldg");
                                                this.f16561C = string4;
                                                if (TextUtils.isEmpty(string4)) {
                                                    this.f16561C = null;
                                                }
                                            }
                                            if (jSONObject10.has("acc")) {
                                                this.f16562D = jSONObject10.getDouble("acc");
                                            }
                                            if (jSONObject10.has("ibav")) {
                                                string3 = jSONObject10.getString("ibav");
                                                if (TextUtils.isEmpty(string3)) {
                                                    this.f16564F = 0;
                                                } else {
                                                    this.f16564F = Integer.valueOf(string3).intValue();
                                                }
                                            }
                                            if (jSONObject10.has("indoorflags")) {
                                                jSONObject2 = jSONObject10.getJSONObject("indoorflags");
                                                if (jSONObject2.has("area")) {
                                                    iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                    if (iIntValue == 0) {
                                                        setIndoorLocationSurpport(2);
                                                    } else if (iIntValue == 1) {
                                                        setIndoorLocationSurpport(1);
                                                    }
                                                }
                                                if (jSONObject2.has("support")) {
                                                    setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                }
                                                if (jSONObject2.has("inbldg")) {
                                                    this.f16573O = jSONObject2.getString("inbldg");
                                                }
                                                if (jSONObject2.has("inbldgid")) {
                                                    this.f16574P = jSONObject2.getString("inbldgid");
                                                }
                                                if (jSONObject2.has("polygon")) {
                                                    setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                }
                                                if (jSONObject2.has("ret_fields")) {
                                                    while (i10 < r4) {
                                                        strArrSplit = str25.split("=");
                                                        if (strArrSplit == null) {
                                                        }
                                                    }
                                                }
                                                if (jSONObject2.has("inout_ble")) {
                                                    iOptInt = jSONObject2.optInt("inout_ble");
                                                    setInOutStatus(iOptInt);
                                                    if (iOptInt == 1) {
                                                        setIsInIndoorPark(true);
                                                    } else {
                                                        setIsInIndoorPark(false);
                                                    }
                                                } else {
                                                    setInOutStatus(-1);
                                                }
                                            }
                                            if (jSONObject10.has("gpscs")) {
                                                setGpsCheckStatus(jSONObject10.getInt("gpscs"));
                                            } else {
                                                setGpsCheckStatus(0);
                                            }
                                            if (jSONObject10.has("in_cn")) {
                                                setLocationWhere(Integer.parseInt(jSONObject10.getString("in_cn")));
                                            } else {
                                                setLocationWhere(1);
                                            }
                                            if (this.f16565G == 0) {
                                                setCoorType("wgs84");
                                            } else {
                                                setCoorType("gcj02");
                                            }
                                            if (jSONObject10.has(MapItem.KEY_IS_MAP_ITEM)) {
                                                this.f16586aa = jSONObject10.getString(MapItem.KEY_IS_MAP_ITEM);
                                            }
                                            if (jSONObject10.has("navi_client")) {
                                                str20 = str22;
                                                if (string2.contains(str20)) {
                                                    iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                    Integer.valueOf(strArrSplit2[1]).getClass();
                                                    if (iIntValue2 > 0) {
                                                        this.f16590ae = true;
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("nrl_point")) {
                                                jSONObject3 = jSONObject10.getJSONObject("nrl_point");
                                                str18 = str21;
                                                if (jSONObject3.has(str18)) {
                                                    str19 = str11;
                                                    if (jSONObject3.has(str19)) {
                                                        this.f16588ac = Double.parseDouble(jSONObject3.getString(str19));
                                                        this.f16589ad = Double.parseDouble(jSONObject3.getString(str18));
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("loc_nlp")) {
                                                setSemanticParams(jSONObject10.getString("loc_nlp"));
                                            }
                                        }
                                    } else {
                                        str8 = null;
                                    }
                                    if (length > 7) {
                                        try {
                                            str9 = strArrSplit3[7];
                                        } catch (Exception e17) {
                                            e = e17;
                                            str2 = str26;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            z12 = false;
                                            string = str8;
                                            str12 = str9;
                                            str13 = str2;
                                            str14 = null;
                                            str15 = null;
                                            str16 = null;
                                            if (z12) {
                                                this.f16624z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                this.f16617s = true;
                                            }
                                            if (jSONObject10.has("floor")) {
                                                string8 = jSONObject10.getString("floor");
                                                this.f16559A = string8;
                                                if (TextUtils.isEmpty(string8)) {
                                                    this.f16559A = null;
                                                }
                                            }
                                            if (jSONObject10.has("indoor")) {
                                                string7 = jSONObject10.getString("indoor");
                                                if (!TextUtils.isEmpty(string7)) {
                                                    setUserIndoorState(Integer.valueOf(string7).intValue());
                                                }
                                            }
                                            if (jSONObject10.has("loctp")) {
                                                string6 = jSONObject10.getString("loctp");
                                                this.f16566H = string6;
                                                if (TextUtils.isEmpty(string6)) {
                                                    this.f16566H = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldgid")) {
                                                string5 = jSONObject10.getString("bldgid");
                                                this.f16560B = string5;
                                                if (TextUtils.isEmpty(string5)) {
                                                    this.f16560B = null;
                                                }
                                            }
                                            if (jSONObject10.has("bldg")) {
                                                string4 = jSONObject10.getString("bldg");
                                                this.f16561C = string4;
                                                if (TextUtils.isEmpty(string4)) {
                                                    this.f16561C = null;
                                                }
                                            }
                                            if (jSONObject10.has("acc")) {
                                                this.f16562D = jSONObject10.getDouble("acc");
                                            }
                                            if (jSONObject10.has("ibav")) {
                                                string3 = jSONObject10.getString("ibav");
                                                if (TextUtils.isEmpty(string3)) {
                                                    this.f16564F = 0;
                                                } else {
                                                    this.f16564F = Integer.valueOf(string3).intValue();
                                                }
                                            }
                                            if (jSONObject10.has("indoorflags")) {
                                                jSONObject2 = jSONObject10.getJSONObject("indoorflags");
                                                if (jSONObject2.has("area")) {
                                                    iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                    if (iIntValue == 0) {
                                                        setIndoorLocationSurpport(2);
                                                    } else if (iIntValue == 1) {
                                                        setIndoorLocationSurpport(1);
                                                    }
                                                }
                                                if (jSONObject2.has("support")) {
                                                    setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                }
                                                if (jSONObject2.has("inbldg")) {
                                                    this.f16573O = jSONObject2.getString("inbldg");
                                                }
                                                if (jSONObject2.has("inbldgid")) {
                                                    this.f16574P = jSONObject2.getString("inbldgid");
                                                }
                                                if (jSONObject2.has("polygon")) {
                                                    setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                }
                                                if (jSONObject2.has("ret_fields")) {
                                                    while (i10 < r4) {
                                                        strArrSplit = str25.split("=");
                                                        if (strArrSplit == null) {
                                                        }
                                                    }
                                                }
                                                if (jSONObject2.has("inout_ble")) {
                                                    iOptInt = jSONObject2.optInt("inout_ble");
                                                    setInOutStatus(iOptInt);
                                                    if (iOptInt == 1) {
                                                        setIsInIndoorPark(true);
                                                    } else {
                                                        setIsInIndoorPark(false);
                                                    }
                                                } else {
                                                    setInOutStatus(-1);
                                                }
                                            }
                                            if (jSONObject10.has("gpscs")) {
                                                setGpsCheckStatus(jSONObject10.getInt("gpscs"));
                                            } else {
                                                setGpsCheckStatus(0);
                                            }
                                            if (jSONObject10.has("in_cn")) {
                                                setLocationWhere(Integer.parseInt(jSONObject10.getString("in_cn")));
                                            } else {
                                                setLocationWhere(1);
                                            }
                                            if (this.f16565G == 0) {
                                                setCoorType("wgs84");
                                            } else {
                                                setCoorType("gcj02");
                                            }
                                            if (jSONObject10.has(MapItem.KEY_IS_MAP_ITEM)) {
                                                this.f16586aa = jSONObject10.getString(MapItem.KEY_IS_MAP_ITEM);
                                            }
                                            if (jSONObject10.has("navi_client")) {
                                                str20 = str22;
                                                if (string2.contains(str20)) {
                                                    iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                    Integer.valueOf(strArrSplit2[1]).getClass();
                                                    if (iIntValue2 > 0) {
                                                        this.f16590ae = true;
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("nrl_point")) {
                                                jSONObject3 = jSONObject10.getJSONObject("nrl_point");
                                                str18 = str21;
                                                if (jSONObject3.has(str18)) {
                                                    str19 = str11;
                                                    if (jSONObject3.has(str19)) {
                                                        this.f16588ac = Double.parseDouble(jSONObject3.getString(str19));
                                                        this.f16589ad = Double.parseDouble(jSONObject3.getString(str18));
                                                    }
                                                }
                                            }
                                            if (jSONObject10.has("loc_nlp")) {
                                                setSemanticParams(jSONObject10.getString("loc_nlp"));
                                            }
                                        }
                                    } else {
                                        str9 = null;
                                    }
                                    if (length > 8) {
                                        try {
                                            str17 = strArrSplit3[8];
                                        } catch (Exception e18) {
                                            e = e18;
                                            str2 = str26;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            z12 = false;
                                            string = str8;
                                            str12 = str9;
                                            str13 = str2;
                                            str14 = null;
                                            str15 = null;
                                            str16 = null;
                                        }
                                    } else {
                                        str17 = null;
                                    }
                                    str13 = str26;
                                    str11 = "y";
                                    str10 = str4;
                                    string = str8;
                                    str15 = null;
                                    z12 = true;
                                    str16 = str17;
                                    str12 = str9;
                                    str14 = null;
                                } catch (Exception e19) {
                                    e = e19;
                                    str2 = null;
                                }
                            }
                            if (z12) {
                                this.f16624z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                this.f16617s = true;
                            }
                        } else {
                            str22 = SystemInfoUtil.COMMA;
                            str11 = "y";
                            str21 = "x";
                            this.f16617s = false;
                            setAddrStr(null);
                        }
                        if (jSONObject10.has("floor")) {
                            string8 = jSONObject10.getString("floor");
                            this.f16559A = string8;
                            if (TextUtils.isEmpty(string8)) {
                                this.f16559A = null;
                            }
                        }
                        if (jSONObject10.has("indoor")) {
                            string7 = jSONObject10.getString("indoor");
                            if (!TextUtils.isEmpty(string7)) {
                                setUserIndoorState(Integer.valueOf(string7).intValue());
                            }
                        }
                        if (jSONObject10.has("loctp")) {
                            string6 = jSONObject10.getString("loctp");
                            this.f16566H = string6;
                            if (TextUtils.isEmpty(string6)) {
                                this.f16566H = null;
                            }
                        }
                        if (jSONObject10.has("bldgid")) {
                            string5 = jSONObject10.getString("bldgid");
                            this.f16560B = string5;
                            if (TextUtils.isEmpty(string5)) {
                                this.f16560B = null;
                            }
                        }
                        if (jSONObject10.has("bldg")) {
                            string4 = jSONObject10.getString("bldg");
                            this.f16561C = string4;
                            if (TextUtils.isEmpty(string4)) {
                                this.f16561C = null;
                            }
                        }
                        if (jSONObject10.has("acc")) {
                            this.f16562D = jSONObject10.getDouble("acc");
                        }
                        if (jSONObject10.has("ibav")) {
                            string3 = jSONObject10.getString("ibav");
                            if (TextUtils.isEmpty(string3) && !string3.equals("0")) {
                                this.f16564F = Integer.valueOf(string3).intValue();
                            } else {
                                this.f16564F = 0;
                            }
                        }
                        if (jSONObject10.has("indoorflags")) {
                            jSONObject2 = jSONObject10.getJSONObject("indoorflags");
                            if (jSONObject2.has("area")) {
                                iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                if (iIntValue == 0) {
                                    setIndoorLocationSurpport(2);
                                } else if (iIntValue == 1) {
                                    setIndoorLocationSurpport(1);
                                }
                            }
                            if (jSONObject2.has("support")) {
                                setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                            }
                            if (jSONObject2.has("inbldg")) {
                                this.f16573O = jSONObject2.getString("inbldg");
                            }
                            if (jSONObject2.has("inbldgid")) {
                                this.f16574P = jSONObject2.getString("inbldgid");
                            }
                            if (jSONObject2.has("polygon")) {
                                setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                            }
                            if (jSONObject2.has("ret_fields")) {
                                while (i10 < r4) {
                                    strArrSplit = str25.split("=");
                                    if (strArrSplit == null && strArrSplit.length >= 2) {
                                        this.f16581W.putString(strArrSplit[0], strArrSplit[1]);
                                    }
                                }
                            }
                            if (jSONObject2.has("inout_ble")) {
                                iOptInt = jSONObject2.optInt("inout_ble");
                                setInOutStatus(iOptInt);
                                if (iOptInt == 1) {
                                    setIsInIndoorPark(true);
                                } else {
                                    setIsInIndoorPark(false);
                                }
                            } else {
                                setInOutStatus(-1);
                            }
                        }
                        if (jSONObject10.has("gpscs")) {
                            setGpsCheckStatus(jSONObject10.getInt("gpscs"));
                        } else {
                            setGpsCheckStatus(0);
                        }
                        try {
                            if (jSONObject10.has("in_cn")) {
                                setLocationWhere(Integer.parseInt(jSONObject10.getString("in_cn")));
                            } else {
                                setLocationWhere(1);
                            }
                        } catch (Exception unused6) {
                        }
                        if (this.f16565G == 0) {
                            setCoorType("wgs84");
                        } else {
                            setCoorType("gcj02");
                        }
                        if (jSONObject10.has(MapItem.KEY_IS_MAP_ITEM)) {
                            this.f16586aa = jSONObject10.getString(MapItem.KEY_IS_MAP_ITEM);
                        }
                        if (jSONObject10.has("navi_client") && (string2 = jSONObject10.getString("navi_client")) != null) {
                            str20 = str22;
                            if (string2.contains(str20) && (strArrSplit2 = string2.split(str20)) != null && strArrSplit2.length >= 2) {
                                iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                Integer.valueOf(strArrSplit2[1]).getClass();
                                if (iIntValue2 > 0) {
                                    this.f16590ae = true;
                                }
                            }
                        }
                        if (jSONObject10.has("nrl_point")) {
                            jSONObject3 = jSONObject10.getJSONObject("nrl_point");
                            str18 = str21;
                            if (jSONObject3.has(str18)) {
                                str19 = str11;
                                if (jSONObject3.has(str19)) {
                                    this.f16588ac = Double.parseDouble(jSONObject3.getString(str19));
                                    this.f16589ad = Double.parseDouble(jSONObject3.getString(str18));
                                }
                            }
                        }
                        if (jSONObject10.has("loc_nlp")) {
                            setSemanticParams(jSONObject10.getString("loc_nlp"));
                        }
                    } catch (Exception e20) {
                        e = e20;
                        z10 = false;
                        e.printStackTrace();
                        r10 = z10;
                        this.f16585a = r10;
                        this.f16617s = r10;
                    }
                } catch (Exception e21) {
                    e = e21;
                    z10 = false;
                }
            } catch (Error e22) {
                e22.printStackTrace();
                r10 = 0;
                this.f16585a = r10;
                this.f16617s = r10;
            }
        } catch (Exception e23) {
            e = e23;
            z10 = false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15674a(Boolean bool) {
        this.f16623y = bool.booleanValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getAcc() {
        return this.f16562D;
    }

    public String getAdCode() {
        return this.f16624z.adcode;
    }

    public String getAddrStr() {
        return this.f16624z.address;
    }

    public Address getAddress() {
        return this.f16624z;
    }

    public double getAltitude() {
        return this.f16604f;
    }

    public String getBuildingID() {
        return this.f16560B;
    }

    public String getBuildingName() {
        return this.f16561C;
    }

    public String getCity() {
        return this.f16624z.city;
    }

    public String getCityCode() {
        return this.f16624z.cityCode;
    }

    public String getCoorType() {
        return this.f16616r;
    }

    public String getCountry() {
        return this.f16624z.country;
    }

    public String getCountryCode() {
        return this.f16624z.countryCode;
    }

    public long getDelayTime() {
        return this.f16584Z;
    }

    @Deprecated
    public float getDerect() {
        return this.f16615q;
    }

    public float getDirection() {
        return this.f16615q;
    }

    public double getDisToRealLocation() {
        return this.f16593ah;
    }

    public String getDistrict() {
        return this.f16624z.district;
    }

    public Bundle getExtraInfo() {
        return this.f16597al;
    }

    public Location getExtraLocation(String str) {
        Bundle bundle = this.f16581W;
        if (bundle == null) {
            return null;
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (parcelable instanceof Location) {
            return (Location) parcelable;
        }
        return null;
    }

    public String getFloor() {
        return this.f16559A;
    }

    public double[] getFusionLocInfo(String str) {
        return this.f16581W.getDoubleArray(str);
    }

    public int getGnssAccuracyStatus() {
        return this.f16582X;
    }

    public float getGnssBiasProb() {
        return this.f16592ag;
    }

    public int getGnssCheckStatus() {
        return this.f16583Y;
    }

    public String getGnssProvider() {
        return this.f16598am;
    }

    @Deprecated
    public int getGpsAccuracyStatus() {
        return this.f16582X;
    }

    @Deprecated
    public float getGpsBiasProb() {
        return this.f16592ag;
    }

    @Deprecated
    public int getGpsCheckStatus() {
        return this.f16583Y;
    }

    public int getInOutStatus() {
        return this.f16576R;
    }

    public int getIndoorLocationSource() {
        return this.f16572N;
    }

    public int getIndoorLocationSurpport() {
        return this.f16570L;
    }

    public String getIndoorLocationSurpportBuidlingID() {
        return this.f16574P;
    }

    public String getIndoorLocationSurpportBuidlingName() {
        return this.f16573O;
    }

    public int getIndoorNetworkState() {
        return this.f16571M;
    }

    public String getIndoorSurpportPolygon() {
        return this.f16575Q;
    }

    public double getLatitude() {
        return this.f16601c;
    }

    public int getLocType() {
        return this.f16585a;
    }

    public String getLocTypeDescription() {
        return this.f16578T;
    }

    public String getLocationDescribe() {
        return this.f16620v;
    }

    public String getLocationID() {
        return this.f16579U;
    }

    public int getLocationWhere() {
        return this.f16565G;
    }

    public double getLongitude() {
        return this.f16602d;
    }

    public int getMockGnssProbability() {
        return this.f16595aj;
    }

    public int getMockGnssStrategy() {
        return this.f16594ai;
    }

    @Deprecated
    public int getMockGpsProbability() {
        return this.f16595aj;
    }

    @Deprecated
    public int getMockGpsStrategy() {
        return this.f16594ai;
    }

    public String getNetworkLocationType() {
        return this.f16566H;
    }

    public double getNrlLat() {
        return this.f16588ac;
    }

    public double getNrlLon() {
        return this.f16589ad;
    }

    public String getNrlResult() {
        return this.f16586aa;
    }

    @Deprecated
    public int getOperators() {
        return this.f16567I;
    }

    public List<Poi> getPoiList() {
        return this.f16577S;
    }

    public PoiRegion getPoiRegion() {
        return this.f16591af;
    }

    public String getProvince() {
        return this.f16624z.province;
    }

    public float getRadius() {
        return this.f16608j;
    }

    public BDLocation getReallLocation() {
        if (getMockGpsStrategy() > 0) {
            return this.f16596ak;
        }
        return null;
    }

    public String getRetFields(String str) {
        return this.f16581W.getString(str);
    }

    public String getRoadLocString() {
        return this.f16580V;
    }

    public int getSatelliteNumber() {
        this.f16613o = true;
        return this.f16614p;
    }

    @Deprecated
    public String getSemaAptag() {
        return this.f16620v;
    }

    public String getSemanticParams() {
        return this.f16619u;
    }

    public float getSpeed() {
        return this.f16606h;
    }

    public String getStreet() {
        return this.f16624z.street;
    }

    public String getStreetNumber() {
        return this.f16624z.streetNumber;
    }

    public String getTime() {
        return this.f16600b;
    }

    public long getTimeStamp() {
        return this.f16599an;
    }

    public String getTown() {
        return this.f16624z.town;
    }

    public String getTownCode() {
        return this.f16624z.townCode;
    }

    public String getTraffic() {
        return this.f16609k;
    }

    public float getTrafficConfidence() {
        return this.f16610l;
    }

    public float getTrafficSkipProb() {
        return this.f16612n;
    }

    public int getUserIndoorState() {
        return this.f16569K;
    }

    public String getVdrJsonString() {
        Bundle bundle = this.f16581W;
        if (bundle == null || !bundle.containsKey("vdr")) {
            return null;
        }
        return this.f16581W.getString("vdr");
    }

    public String getViaductResult() {
        return this.f16587ab;
    }

    public boolean hasAddr() {
        return this.f16617s;
    }

    public boolean hasAltitude() {
        return this.f16603e;
    }

    public boolean hasRadius() {
        return this.f16607i;
    }

    public boolean hasSateNumber() {
        return this.f16613o;
    }

    public boolean hasSpeed() {
        return this.f16605g;
    }

    public boolean isCellChangeFlag() {
        return this.f16623y;
    }

    public boolean isInIndoorPark() {
        return this.f16590ae;
    }

    public boolean isIndoorLocMode() {
        return this.f16563E;
    }

    public boolean isNrlAvailable() {
        return (this.f16589ad == Double.MIN_VALUE || this.f16588ac == Double.MIN_VALUE) ? false : true;
    }

    public int isParkAvailable() {
        return this.f16564F;
    }

    public int isTrafficStation() {
        return this.f16611m;
    }

    public void setAcc(double d10) {
        this.f16562D = d10;
    }

    public void setAddr(Address address) {
        if (address != null) {
            this.f16624z = address;
            this.f16617s = true;
        }
    }

    public void setAddrStr(String str) {
        this.f16618t = str;
        this.f16617s = str != null;
    }

    public void setAltitude(double d10) {
        if (d10 < 9999.0d) {
            this.f16604f = d10;
            this.f16603e = true;
        }
    }

    public void setBuildingID(String str) {
        this.f16560B = str;
    }

    public void setBuildingName(String str) {
        this.f16561C = str;
    }

    public void setCoorType(String str) {
        this.f16616r = str;
    }

    public void setDelayTime(long j10) {
        this.f16584Z = j10;
    }

    public void setDirection(float f10) {
        this.f16615q = f10;
    }

    public void setDisToRealLocation(double d10) {
        this.f16593ah = d10;
    }

    public void setExtraLocation(String str, Location location) {
        if (this.f16581W == null) {
            this.f16581W = new Bundle();
        }
        this.f16581W.putParcelable(str, location);
    }

    public void setExtrainfo(Bundle bundle) {
        this.f16597al = bundle == null ? null : new Bundle(bundle);
    }

    public void setFloor(String str) {
        this.f16559A = str;
    }

    public void setFusionLocInfo(String str, double[] dArr) {
        if (this.f16581W == null) {
            this.f16581W = new Bundle();
        }
        this.f16581W.putDoubleArray(str, dArr);
    }

    public void setGnssAccuracyStatus(int i10) {
        this.f16582X = i10;
    }

    public void setGnssBiasProb(float f10) {
        this.f16592ag = f10;
    }

    public void setGnssCheckStatus(int i10) {
        this.f16583Y = i10;
    }

    public void setGnssProvider(String str) {
        this.f16598am = str;
    }

    @Deprecated
    public void setGpsAccuracyStatus(int i10) {
        this.f16582X = i10;
    }

    @Deprecated
    public void setGpsBiasProb(float f10) {
        this.f16592ag = f10;
    }

    @Deprecated
    public void setGpsCheckStatus(int i10) {
        this.f16583Y = i10;
    }

    public void setInOutStatus(int i10) {
        this.f16576R = i10;
    }

    public void setIndoorLocMode(boolean z10) {
        this.f16563E = z10;
    }

    public void setIndoorLocationSource(int i10) {
        this.f16572N = i10;
    }

    public void setIndoorLocationSurpport(int i10) {
        this.f16570L = i10;
    }

    public void setIndoorNetworkState(int i10) {
        this.f16571M = i10;
    }

    public void setIndoorSurpportPolygon(String str) {
        this.f16575Q = str;
    }

    public void setIsInIndoorPark(boolean z10) {
        this.f16590ae = z10;
    }

    public void setIsTrafficStation(int i10) {
        this.f16611m = i10;
    }

    public void setLatitude(double d10) {
        this.f16601c = d10;
    }

    public void setLocType(int i10) {
        this.f16585a = i10;
        if (i10 == 66) {
            setLocTypeDescription("Offline location successful!");
            return;
        }
        if (i10 != 67) {
            if (i10 == 167) {
                setLocTypeDescription("NetWork location failed because baidu location service can not caculate the location!");
                return;
            }
            if (i10 == 505) {
                setLocTypeDescription("NetWork location failed because baidu location service check the key is unlegal, please check the key in AndroidManifest.xml !");
                return;
            }
            switch (i10) {
                case 61:
                    setLocTypeDescription("GPS location successful!");
                    setUserIndoorState(0);
                    setGnssProvider(BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM);
                    break;
                case 62:
                    setLocTypeDescription("Location failed beacuse we can not get any loc information!");
                    break;
                case 63:
                    break;
                default:
                    switch (i10) {
                        case 69:
                            setLocTypeDescription("Location failed because the location service switch is not on");
                            break;
                        case 70:
                            setLocTypeDescription("Location failed because the location permission is not enabled");
                            break;
                        case 71:
                            setLocTypeDescription("Location failed because the location service switch is not on and the location permission is not enabled");
                            break;
                        default:
                            switch (i10) {
                                case 160:
                                    setLocTypeDescription("Coarse location successful");
                                    break;
                                case 161:
                                    setLocTypeDescription("NetWork location successful!");
                                    break;
                                case 162:
                                    setLocTypeDescription("NetWork location failed because baidu location service can not decrypt the request query, please check the so file !");
                                    break;
                                default:
                                    setLocTypeDescription("UnKnown!");
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        setLocTypeDescription("Offline location failed, please check the net (wifi/cell)!");
    }

    public void setLocTypeDescription(String str) {
        this.f16578T = str;
    }

    public void setLocationDescribe(String str) {
        this.f16620v = str;
    }

    public void setLocationID(String str) {
        this.f16579U = str;
    }

    public void setLocationWhere(int i10) {
        this.f16565G = i10;
    }

    public void setLongitude(double d10) {
        this.f16602d = d10;
    }

    public void setMockGnssProbability(int i10) {
        this.f16595aj = i10;
    }

    public void setMockGnssStrategy(int i10) {
        this.f16594ai = i10;
    }

    @Deprecated
    public void setMockGpsProbability(int i10) {
        this.f16595aj = i10;
    }

    @Deprecated
    public void setMockGpsStrategy(int i10) {
        this.f16594ai = i10;
    }

    public void setNetworkLocationType(String str) {
        this.f16566H = str;
    }

    public void setNrlData(String str) {
        this.f16586aa = str;
    }

    public void setOperators(int i10) {
        this.f16567I = i10;
    }

    public void setParkAvailable(int i10) {
        this.f16564F = i10;
    }

    public void setPoiList(List<Poi> list) {
        this.f16577S = list;
    }

    public void setPoiRegion(PoiRegion poiRegion) {
        this.f16591af = poiRegion;
    }

    public void setRadius(float f10) {
        this.f16608j = f10;
        this.f16607i = true;
    }

    public void setReallLocation(BDLocation bDLocation) {
        if (getMockGpsStrategy() > 0) {
            this.f16596ak = bDLocation;
        }
    }

    public void setRetFields(String str, String str2) {
        if (this.f16581W == null) {
            this.f16581W = new Bundle();
        }
        this.f16581W.putString(str, str2);
    }

    public void setRoadLocString(float f10, float f11, String str, String str2) {
        String str3;
        String str4 = ((double) f10) > 0.001d ? String.format("%.2f", Float.valueOf(f10)) : "";
        String str5 = ((double) f11) > 0.001d ? String.format("%.2f", Float.valueOf(f11)) : "";
        String str6 = this.f16586aa;
        if (str6 != null) {
            Locale locale = Locale.US;
            str3 = String.format(locale, "%s|%s,%s", str6, str4, str5);
            String str7 = this.f16587ab;
            if (str7 != null) {
                str3 = String.format(locale, "%s|%s", str3, str7);
            }
        } else {
            str3 = null;
        }
        if (str == null) {
            str = str3;
        } else if (str3 != null) {
            str = String.format(Locale.US, "%s|%s", str3, str);
        }
        if (str2 == null) {
            str2 = str;
        } else if (str != null) {
            str2 = String.format(Locale.US, "%s|%s", str, str2);
        }
        this.f16580V = str2;
    }

    public void setSatelliteNumber(int i10) {
        this.f16614p = i10;
    }

    public void setSemanticParams(String str) {
        this.f16619u = str;
    }

    public void setSpeed(float f10) {
        this.f16606h = f10;
        this.f16605g = true;
    }

    public void setTime(String str) {
        this.f16600b = str;
        setLocationID(C3746h.m16469a(str));
    }

    public void setTimeStamp(long j10) {
        this.f16599an = j10;
    }

    public void setTraffic(String str) {
        this.f16609k = str;
    }

    public void setTrafficConfidence(float f10) {
        this.f16610l = f10;
    }

    public void setTrafficSkipProb(float f10) {
        this.f16612n = f10;
    }

    public void setUserIndoorState(int i10) {
        this.f16569K = i10;
    }

    public void setVdrJsonValue(String str) {
        try {
            if (this.f16581W == null) {
                this.f16581W = new Bundle();
            }
            this.f16581W.putString("vdr", str);
        } catch (Exception unused) {
        }
    }

    public void setViaductData(String str) {
        this.f16587ab = str;
    }

    public String toString() {
        return "&loctype=" + getLocType() + "&lat=" + getLatitude() + "&lon=" + getLongitude() + "&radius=" + getRadius() + "&biasprob=" + getGpsBiasProb() + "&altitude=" + getAltitude() + "&speed=" + getSpeed() + "&time=" + getTimeStamp() + "&extrainfo=" + getExtraInfo();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f16585a);
        parcel.writeString(this.f16600b);
        parcel.writeLong(this.f16599an);
        parcel.writeDouble(this.f16601c);
        parcel.writeDouble(this.f16602d);
        parcel.writeDouble(this.f16604f);
        parcel.writeFloat(this.f16606h);
        parcel.writeFloat(this.f16608j);
        parcel.writeString(this.f16609k);
        parcel.writeFloat(this.f16610l);
        parcel.writeInt(this.f16611m);
        parcel.writeFloat(this.f16612n);
        parcel.writeInt(this.f16614p);
        parcel.writeFloat(this.f16615q);
        parcel.writeString(this.f16559A);
        parcel.writeInt(this.f16564F);
        parcel.writeString(this.f16560B);
        parcel.writeString(this.f16561C);
        parcel.writeDouble(this.f16562D);
        parcel.writeString(this.f16566H);
        parcel.writeString(this.f16624z.province);
        parcel.writeString(this.f16624z.city);
        parcel.writeString(this.f16624z.district);
        parcel.writeString(this.f16624z.street);
        parcel.writeString(this.f16624z.streetNumber);
        parcel.writeString(this.f16624z.cityCode);
        parcel.writeString(this.f16624z.address);
        parcel.writeString(this.f16624z.country);
        parcel.writeString(this.f16624z.countryCode);
        parcel.writeString(this.f16624z.adcode);
        parcel.writeString(this.f16624z.town);
        parcel.writeString(this.f16624z.townCode);
        parcel.writeInt(this.f16567I);
        parcel.writeString(this.f16568J);
        parcel.writeString(this.f16620v);
        parcel.writeString(this.f16621w);
        parcel.writeString(this.f16622x);
        parcel.writeInt(this.f16565G);
        parcel.writeString(this.f16578T);
        parcel.writeInt(this.f16569K);
        parcel.writeInt(this.f16570L);
        parcel.writeInt(this.f16571M);
        parcel.writeInt(this.f16572N);
        parcel.writeString(this.f16573O);
        parcel.writeString(this.f16574P);
        parcel.writeString(this.f16575Q);
        parcel.writeInt(this.f16576R);
        parcel.writeInt(this.f16582X);
        parcel.writeString(this.f16579U);
        parcel.writeInt(this.f16583Y);
        parcel.writeString(this.f16580V);
        parcel.writeString(this.f16586aa);
        parcel.writeString(this.f16587ab);
        parcel.writeLong(this.f16584Z);
        parcel.writeDouble(this.f16588ac);
        parcel.writeDouble(this.f16589ad);
        parcel.writeFloat(this.f16592ag);
        parcel.writeDouble(this.f16593ah);
        parcel.writeInt(this.f16594ai);
        parcel.writeInt(this.f16595aj);
        parcel.writeString(this.f16616r);
        parcel.writeString(this.f16598am);
        parcel.writeString(this.f16619u);
        parcel.writeParcelable(this.f16596ak, i10);
        parcel.writeBooleanArray(new boolean[]{this.f16603e, this.f16605g, this.f16607i, this.f16613o, this.f16617s, this.f16623y, this.f16563E, this.f16590ae});
        parcel.writeList(this.f16577S);
        parcel.writeBundle(this.f16581W);
        parcel.writeBundle(this.f16597al);
        parcel.writeParcelable(this.f16591af, i10);
    }

    private BDLocation(Parcel parcel) {
        this.f16585a = 0;
        this.f16600b = null;
        this.f16601c = Double.MIN_VALUE;
        this.f16602d = Double.MIN_VALUE;
        this.f16603e = false;
        this.f16604f = Double.MIN_VALUE;
        this.f16605g = false;
        this.f16606h = LlmConfig.TEMPERATURE_MIN;
        this.f16607i = false;
        this.f16608j = LlmConfig.TEMPERATURE_MIN;
        this.f16610l = LlmConfig.TEMPERATURE_MIN;
        this.f16611m = -1;
        this.f16612n = LlmConfig.TEMPERATURE_MIN;
        this.f16613o = false;
        this.f16614p = -1;
        this.f16615q = -1.0f;
        this.f16616r = null;
        this.f16617s = false;
        this.f16618t = null;
        this.f16619u = null;
        this.f16620v = null;
        this.f16621w = null;
        this.f16622x = null;
        this.f16623y = false;
        this.f16624z = new Address.Builder().build();
        this.f16559A = null;
        this.f16560B = null;
        this.f16561C = null;
        this.f16563E = false;
        this.f16564F = 0;
        this.f16565G = 1;
        this.f16566H = null;
        this.f16568J = "";
        this.f16569K = -1;
        this.f16570L = 0;
        this.f16571M = 2;
        this.f16572N = 0;
        this.f16573O = null;
        this.f16574P = null;
        this.f16575Q = null;
        this.f16576R = -1;
        this.f16577S = null;
        this.f16578T = null;
        this.f16579U = null;
        this.f16580V = null;
        this.f16581W = new Bundle();
        this.f16582X = 0;
        this.f16583Y = 0;
        this.f16584Z = 0L;
        this.f16586aa = null;
        this.f16587ab = null;
        this.f16588ac = Double.MIN_VALUE;
        this.f16589ad = Double.MIN_VALUE;
        this.f16590ae = false;
        this.f16591af = null;
        this.f16592ag = -1.0f;
        this.f16593ah = -1.0d;
        this.f16594ai = 0;
        this.f16595aj = -1;
        this.f16597al = null;
        this.f16598am = null;
        this.f16599an = -1L;
        this.f16585a = parcel.readInt();
        this.f16600b = parcel.readString();
        this.f16599an = parcel.readLong();
        this.f16601c = parcel.readDouble();
        this.f16602d = parcel.readDouble();
        this.f16604f = parcel.readDouble();
        this.f16606h = parcel.readFloat();
        this.f16608j = parcel.readFloat();
        this.f16609k = parcel.readString();
        this.f16610l = parcel.readFloat();
        this.f16611m = parcel.readInt();
        this.f16612n = parcel.readFloat();
        this.f16614p = parcel.readInt();
        this.f16615q = parcel.readFloat();
        this.f16559A = parcel.readString();
        this.f16564F = parcel.readInt();
        this.f16560B = parcel.readString();
        this.f16561C = parcel.readString();
        this.f16562D = parcel.readDouble();
        this.f16566H = parcel.readString();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        this.f16624z = new Address.Builder().country(string7).countryCode(string8).province(string).city(string2).cityCode(string6).district(string3).street(string4).streetNumber(string5).adcode(string9).town(string10).townCode(parcel.readString()).build();
        boolean[] zArr = new boolean[8];
        this.f16567I = parcel.readInt();
        this.f16568J = parcel.readString();
        this.f16620v = parcel.readString();
        this.f16621w = parcel.readString();
        this.f16622x = parcel.readString();
        this.f16565G = parcel.readInt();
        this.f16578T = parcel.readString();
        this.f16569K = parcel.readInt();
        this.f16570L = parcel.readInt();
        this.f16571M = parcel.readInt();
        this.f16572N = parcel.readInt();
        this.f16573O = parcel.readString();
        this.f16574P = parcel.readString();
        this.f16575Q = parcel.readString();
        this.f16576R = parcel.readInt();
        this.f16582X = parcel.readInt();
        this.f16579U = parcel.readString();
        this.f16583Y = parcel.readInt();
        this.f16580V = parcel.readString();
        this.f16586aa = parcel.readString();
        this.f16587ab = parcel.readString();
        this.f16584Z = parcel.readLong();
        this.f16588ac = parcel.readDouble();
        this.f16589ad = parcel.readDouble();
        this.f16592ag = parcel.readFloat();
        this.f16593ah = parcel.readDouble();
        this.f16594ai = parcel.readInt();
        this.f16595aj = parcel.readInt();
        this.f16616r = parcel.readString();
        this.f16598am = parcel.readString();
        this.f16619u = parcel.readString();
        try {
            this.f16596ak = (BDLocation) parcel.readParcelable(BDLocation.class.getClassLoader());
        } catch (Exception e10) {
            this.f16596ak = null;
            e10.printStackTrace();
        }
        try {
            parcel.readBooleanArray(zArr);
            this.f16603e = zArr[0];
            this.f16605g = zArr[1];
            this.f16607i = zArr[2];
            this.f16613o = zArr[3];
            this.f16617s = zArr[4];
            this.f16623y = zArr[5];
            this.f16563E = zArr[6];
            this.f16590ae = zArr[7];
        } catch (Exception unused) {
        }
        ArrayList arrayList = new ArrayList();
        try {
            parcel.readList(arrayList, Poi.class.getClassLoader());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (arrayList.size() == 0) {
            this.f16577S = null;
        } else {
            this.f16577S = arrayList;
        }
        try {
            this.f16581W = parcel.readBundle();
        } catch (Exception e12) {
            e12.printStackTrace();
            this.f16581W = new Bundle();
        }
        try {
            this.f16597al = parcel.readBundle();
        } catch (Exception e13) {
            e13.printStackTrace();
            this.f16597al = new Bundle();
        }
        try {
            this.f16591af = (PoiRegion) parcel.readParcelable(PoiRegion.class.getClassLoader());
        } catch (Exception e14) {
            this.f16591af = null;
            e14.printStackTrace();
        }
    }

    public BDLocation(BDLocation bDLocation) {
        this.f16585a = 0;
        ArrayList arrayList = null;
        this.f16600b = null;
        this.f16601c = Double.MIN_VALUE;
        this.f16602d = Double.MIN_VALUE;
        this.f16603e = false;
        this.f16604f = Double.MIN_VALUE;
        this.f16605g = false;
        this.f16606h = LlmConfig.TEMPERATURE_MIN;
        this.f16607i = false;
        this.f16608j = LlmConfig.TEMPERATURE_MIN;
        this.f16610l = LlmConfig.TEMPERATURE_MIN;
        this.f16611m = -1;
        this.f16612n = LlmConfig.TEMPERATURE_MIN;
        this.f16613o = false;
        this.f16614p = -1;
        this.f16615q = -1.0f;
        this.f16616r = null;
        this.f16617s = false;
        this.f16618t = null;
        this.f16619u = null;
        this.f16620v = null;
        this.f16621w = null;
        this.f16622x = null;
        this.f16623y = false;
        this.f16624z = new Address.Builder().build();
        this.f16559A = null;
        this.f16560B = null;
        this.f16561C = null;
        this.f16563E = false;
        this.f16564F = 0;
        this.f16565G = 1;
        this.f16566H = null;
        this.f16568J = "";
        this.f16569K = -1;
        this.f16570L = 0;
        this.f16571M = 2;
        this.f16572N = 0;
        this.f16573O = null;
        this.f16574P = null;
        this.f16575Q = null;
        this.f16576R = -1;
        this.f16577S = null;
        this.f16578T = null;
        this.f16579U = null;
        this.f16580V = null;
        this.f16581W = new Bundle();
        this.f16582X = 0;
        this.f16583Y = 0;
        this.f16584Z = 0L;
        this.f16586aa = null;
        this.f16587ab = null;
        this.f16588ac = Double.MIN_VALUE;
        this.f16589ad = Double.MIN_VALUE;
        this.f16590ae = false;
        this.f16591af = null;
        this.f16592ag = -1.0f;
        this.f16593ah = -1.0d;
        this.f16594ai = 0;
        this.f16595aj = -1;
        this.f16597al = null;
        this.f16598am = null;
        this.f16599an = -1L;
        this.f16585a = bDLocation.f16585a;
        this.f16600b = bDLocation.f16600b;
        this.f16599an = bDLocation.f16599an;
        this.f16601c = bDLocation.f16601c;
        this.f16602d = bDLocation.f16602d;
        this.f16603e = bDLocation.f16603e;
        this.f16604f = bDLocation.f16604f;
        this.f16605g = bDLocation.f16605g;
        this.f16606h = bDLocation.f16606h;
        this.f16607i = bDLocation.f16607i;
        this.f16608j = bDLocation.f16608j;
        this.f16609k = bDLocation.f16609k;
        this.f16610l = bDLocation.f16610l;
        this.f16611m = bDLocation.f16611m;
        this.f16612n = bDLocation.f16612n;
        this.f16613o = bDLocation.f16613o;
        this.f16614p = bDLocation.f16614p;
        this.f16615q = bDLocation.f16615q;
        this.f16616r = bDLocation.f16616r;
        this.f16617s = bDLocation.f16617s;
        this.f16618t = bDLocation.f16618t;
        this.f16623y = bDLocation.f16623y;
        this.f16624z = new Address.Builder().country(bDLocation.f16624z.country).countryCode(bDLocation.f16624z.countryCode).province(bDLocation.f16624z.province).city(bDLocation.f16624z.city).cityCode(bDLocation.f16624z.cityCode).district(bDLocation.f16624z.district).street(bDLocation.f16624z.street).streetNumber(bDLocation.f16624z.streetNumber).adcode(bDLocation.f16624z.adcode).town(bDLocation.f16624z.town).townCode(bDLocation.f16624z.townCode).build();
        this.f16559A = bDLocation.f16559A;
        this.f16560B = bDLocation.f16560B;
        this.f16561C = bDLocation.f16561C;
        this.f16562D = bDLocation.f16562D;
        this.f16565G = bDLocation.f16565G;
        this.f16564F = bDLocation.f16564F;
        this.f16563E = bDLocation.f16563E;
        this.f16566H = bDLocation.f16566H;
        this.f16567I = bDLocation.f16567I;
        this.f16568J = bDLocation.f16568J;
        this.f16620v = bDLocation.f16620v;
        this.f16621w = bDLocation.f16621w;
        this.f16622x = bDLocation.f16622x;
        this.f16569K = bDLocation.f16569K;
        this.f16570L = bDLocation.f16570L;
        this.f16571M = bDLocation.f16570L;
        this.f16572N = bDLocation.f16572N;
        this.f16573O = bDLocation.f16573O;
        this.f16574P = bDLocation.f16574P;
        this.f16575Q = bDLocation.f16575Q;
        this.f16576R = bDLocation.f16576R;
        this.f16582X = bDLocation.f16582X;
        this.f16580V = bDLocation.f16580V;
        this.f16586aa = bDLocation.f16586aa;
        this.f16587ab = bDLocation.f16587ab;
        this.f16588ac = bDLocation.f16588ac;
        this.f16589ad = bDLocation.f16589ad;
        this.f16584Z = bDLocation.f16584Z;
        this.f16593ah = bDLocation.f16593ah;
        this.f16594ai = bDLocation.f16594ai;
        this.f16595aj = bDLocation.f16595aj;
        this.f16596ak = bDLocation.f16596ak;
        this.f16579U = bDLocation.f16579U;
        if (bDLocation.f16577S != null) {
            arrayList = new ArrayList();
            for (int i10 = 0; i10 < bDLocation.f16577S.size(); i10++) {
                Poi poi = bDLocation.f16577S.get(i10);
                arrayList.add(new Poi(poi.getId(), poi.getName(), poi.getRank(), poi.getTags(), poi.getAddr()));
            }
        }
        this.f16577S = arrayList;
        this.f16578T = bDLocation.f16578T;
        this.f16581W = bDLocation.f16581W;
        this.f16583Y = bDLocation.f16583Y;
        this.f16590ae = bDLocation.f16590ae;
        this.f16591af = bDLocation.f16591af;
        this.f16592ag = bDLocation.f16592ag;
        this.f16597al = bDLocation.f16597al;
        this.f16598am = bDLocation.f16598am;
        this.f16619u = bDLocation.f16619u;
    }

    public BDLocation() {
        this.f16585a = 0;
        this.f16600b = null;
        this.f16601c = Double.MIN_VALUE;
        this.f16602d = Double.MIN_VALUE;
        this.f16603e = false;
        this.f16604f = Double.MIN_VALUE;
        this.f16605g = false;
        this.f16606h = LlmConfig.TEMPERATURE_MIN;
        this.f16607i = false;
        this.f16608j = LlmConfig.TEMPERATURE_MIN;
        this.f16610l = LlmConfig.TEMPERATURE_MIN;
        this.f16611m = -1;
        this.f16612n = LlmConfig.TEMPERATURE_MIN;
        this.f16613o = false;
        this.f16614p = -1;
        this.f16615q = -1.0f;
        this.f16616r = null;
        this.f16617s = false;
        this.f16618t = null;
        this.f16619u = null;
        this.f16620v = null;
        this.f16621w = null;
        this.f16622x = null;
        this.f16623y = false;
        this.f16624z = new Address.Builder().build();
        this.f16559A = null;
        this.f16560B = null;
        this.f16561C = null;
        this.f16563E = false;
        this.f16564F = 0;
        this.f16565G = 1;
        this.f16566H = null;
        this.f16568J = "";
        this.f16569K = -1;
        this.f16570L = 0;
        this.f16571M = 2;
        this.f16572N = 0;
        this.f16573O = null;
        this.f16574P = null;
        this.f16575Q = null;
        this.f16576R = -1;
        this.f16577S = null;
        this.f16578T = null;
        this.f16579U = null;
        this.f16580V = null;
        this.f16581W = new Bundle();
        this.f16582X = 0;
        this.f16583Y = 0;
        this.f16584Z = 0L;
        this.f16586aa = null;
        this.f16587ab = null;
        this.f16588ac = Double.MIN_VALUE;
        this.f16589ad = Double.MIN_VALUE;
        this.f16590ae = false;
        this.f16591af = null;
        this.f16592ag = -1.0f;
        this.f16593ah = -1.0d;
        this.f16594ai = 0;
        this.f16595aj = -1;
        this.f16597al = null;
        this.f16598am = null;
        this.f16599an = -1L;
    }
}
