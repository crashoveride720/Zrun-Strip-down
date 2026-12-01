package com.baidu.location.p071c.p072a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthNr;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.util.Log;
import com.baidu.location.p071c.C3674a;
import com.baidu.location.p071c.C3717e;
import com.baidu.location.p071c.C3719g;
import com.baidu.location.p071c.p073b.C3714b;
import com.baidu.location.p071c.p073b.InterfaceC3713a;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.baidu.location.c.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3675a implements InterfaceC3713a {

    /* JADX INFO: renamed from: b */
    public static int f17411b;

    /* JADX INFO: renamed from: w */
    private static Class<?> f17412w;

    /* JADX INFO: renamed from: t */
    private a f17438t;

    /* JADX INFO: renamed from: u */
    private b f17439u;

    /* JADX INFO: renamed from: v */
    private c f17440v;

    /* JADX INFO: renamed from: x */
    private Context f17441x;

    /* JADX INFO: renamed from: e */
    private int f17423e = 30;

    /* JADX INFO: renamed from: f */
    private int f17424f = -1;

    /* JADX INFO: renamed from: g */
    private AtomicInteger f17425g = new AtomicInteger(0);

    /* JADX INFO: renamed from: h */
    private float f17426h = 0.2f;

    /* JADX INFO: renamed from: i */
    private boolean f17427i = true;

    /* JADX INFO: renamed from: j */
    private boolean f17428j = false;

    /* JADX INFO: renamed from: k */
    private TelephonyManager f17429k = null;

    /* JADX INFO: renamed from: l */
    private TelephonyManager f17430l = null;

    /* JADX INFO: renamed from: m */
    private TelephonyManager f17431m = null;

    /* JADX INFO: renamed from: n */
    private SubscriptionManager f17432n = null;

    /* JADX INFO: renamed from: o */
    private C3674a f17433o = new C3674a();

    /* JADX INFO: renamed from: p */
    private C3674a f17434p = null;

    /* JADX INFO: renamed from: q */
    private List<C3674a> f17435q = null;

    /* JADX INFO: renamed from: r */
    private Executor f17436r = null;

    /* JADX INFO: renamed from: s */
    private d f17437s = null;

    /* JADX INFO: renamed from: y */
    private boolean f17442y = false;

    /* JADX INFO: renamed from: a */
    public int f17422a = 0;

    /* JADX INFO: renamed from: z */
    private boolean f17443z = false;

    /* JADX INFO: renamed from: A */
    private long f17413A = 0;

    /* JADX INFO: renamed from: B */
    private long f17414B = 0;

    /* JADX INFO: renamed from: C */
    private boolean f17415C = false;

    /* JADX INFO: renamed from: D */
    private boolean f17416D = true;

    /* JADX INFO: renamed from: E */
    private boolean f17417E = false;

    /* JADX INFO: renamed from: F */
    private Handler f17418F = null;

    /* JADX INFO: renamed from: G */
    private int f17419G = -1;

    /* JADX INFO: renamed from: H */
    private int f17420H = -1;

    /* JADX INFO: renamed from: I */
    private final Object f17421I = new Object();

    /* JADX INFO: renamed from: com.baidu.location.c.a.a$a */
    public class a extends TelephonyManager$CellInfoCallback {
        private a() {
        }

        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            if (!InterfaceC3713a.f17470d || C3719g.m16373h().mo16315a(list)) {
                C3675a.this.m16144i();
            }
        }

        public void onError(int i10, Throwable th2) {
            if (th2 != null) {
                th2.printStackTrace();
            }
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("cell onError = " + i10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.a.a$b */
    public class b extends TelephonyManager$CellInfoCallback {
        private b() {
        }

        public void onCellInfo(List<CellInfo> list) {
            boolean z10 = InterfaceC3713a.f17469c;
            if (z10 && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("onCellInfo");
            }
            if (list == null) {
                return;
            }
            boolean z11 = InterfaceC3713a.f17470d;
            if (!z11 || C3719g.m16373h().mo16315a(list)) {
                if (z10 && z11) {
                    C3719g.m16373h().mo16313a("request sim1 cellInfo");
                }
                if (C3675a.this.f17415C) {
                    C3675a c3675a = C3675a.this;
                    c3675a.f17416D = !c3675a.f17416D;
                }
                if (!C3675a.this.f17415C || C3675a.this.f17416D) {
                    C3675a.this.m16144i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.a.a$c */
    public class c extends TelephonyManager$CellInfoCallback {
        private c() {
        }

        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            boolean z10 = InterfaceC3713a.f17470d;
            if (!z10 || C3719g.m16373h().mo16315a(list)) {
                if (InterfaceC3713a.f17469c && z10) {
                    C3719g.m16373h().mo16313a("request sim2 cellInfo");
                }
                if (C3675a.this.f17415C) {
                    C3675a c3675a = C3675a.this;
                    c3675a.f17416D = !c3675a.f17416D;
                }
                if (!C3675a.this.f17415C || C3675a.this.f17416D) {
                    C3675a.this.m16144i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.a.a$d */
    public class d extends PhoneStateListener {
        public d() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCellInfoChanged(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            C3675a.this.f17418F.post(new Runnable() { // from class: com.baidu.location.c.a.a.d.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                            C3719g.m16373h().mo16313a("cell received cellinfo change");
                        }
                        C3675a.this.m16139f();
                    } catch (Exception e10) {
                        if (InterfaceC3713a.f17469c) {
                            e10.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            C3674a c3674a;
            int cdmaDbm;
            if (C3675a.this.f17433o != null) {
                char c10 = C3675a.this.f17433o.f17402i;
                C3675a c3675a = C3675a.this;
                if (c10 != 'g') {
                    if (c3675a.f17433o.f17402i == 'c') {
                        c3674a = C3675a.this.f17433o;
                        cdmaDbm = signalStrength.getCdmaDbm();
                    }
                    if (InterfaceC3713a.f17469c || !InterfaceC3713a.f17470d) {
                    }
                    C3719g.m16373h().mo16313a("cell strength===== cell singal strength changed : " + C3675a.this.f17433o.f17401h);
                    return;
                }
                c3674a = c3675a.f17433o;
                cdmaDbm = signalStrength.getGsmSignalStrength();
                c3674a.f17401h = cdmaDbm;
                if (InterfaceC3713a.f17469c) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.a.a$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        private static C3675a f17450a = new C3675a();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02de  */
    /* JADX WARN: Code duplicated, block: B:11:0x0077  */
    /* JADX WARN: Code duplicated, block: B:123:0x032e A[Catch: Exception -> 0x0201, TRY_LEAVE, TryCatch #9 {Exception -> 0x0201, blocks: (B:65:0x01e4, B:67:0x01e8, B:69:0x01f3, B:71:0x01f7, B:74:0x0204, B:76:0x0247, B:77:0x024f, B:79:0x0255, B:81:0x025b, B:83:0x0267, B:85:0x026b, B:86:0x0274, B:94:0x0291, B:102:0x02ae, B:99:0x02a7, B:101:0x02ab, B:91:0x028a, B:93:0x028e, B:105:0x02e0, B:117:0x031b, B:119:0x031f, B:121:0x0323, B:123:0x032e, B:131:0x034b, B:139:0x0368, B:154:0x03a5, B:169:0x03de, B:173:0x03ec, B:174:0x03ee, B:176:0x03fb, B:177:0x0401, B:179:0x040e, B:180:0x0414, B:182:0x042c, B:166:0x03d7, B:168:0x03db, B:151:0x039e, B:153:0x03a2, B:136:0x0361, B:138:0x0365, B:128:0x0344, B:130:0x0348, B:116:0x0316, B:133:0x0351, B:107:0x02e6, B:109:0x02f6, B:111:0x02fa, B:125:0x0334, B:142:0x0375, B:144:0x037d, B:146:0x0381, B:149:0x0397, B:96:0x0297, B:88:0x027a, B:157:0x03aa, B:159:0x03b6, B:161:0x03ba, B:164:0x03d0), top: B:243:0x01e4, inners: #0, #1, #2, #3, #4, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x034b A[Catch: Exception -> 0x0201, TRY_LEAVE, TryCatch #9 {Exception -> 0x0201, blocks: (B:65:0x01e4, B:67:0x01e8, B:69:0x01f3, B:71:0x01f7, B:74:0x0204, B:76:0x0247, B:77:0x024f, B:79:0x0255, B:81:0x025b, B:83:0x0267, B:85:0x026b, B:86:0x0274, B:94:0x0291, B:102:0x02ae, B:99:0x02a7, B:101:0x02ab, B:91:0x028a, B:93:0x028e, B:105:0x02e0, B:117:0x031b, B:119:0x031f, B:121:0x0323, B:123:0x032e, B:131:0x034b, B:139:0x0368, B:154:0x03a5, B:169:0x03de, B:173:0x03ec, B:174:0x03ee, B:176:0x03fb, B:177:0x0401, B:179:0x040e, B:180:0x0414, B:182:0x042c, B:166:0x03d7, B:168:0x03db, B:151:0x039e, B:153:0x03a2, B:136:0x0361, B:138:0x0365, B:128:0x0344, B:130:0x0348, B:116:0x0316, B:133:0x0351, B:107:0x02e6, B:109:0x02f6, B:111:0x02fa, B:125:0x0334, B:142:0x0375, B:144:0x037d, B:146:0x0381, B:149:0x0397, B:96:0x0297, B:88:0x027a, B:157:0x03aa, B:159:0x03b6, B:161:0x03ba, B:164:0x03d0), top: B:243:0x01e4, inners: #0, #1, #2, #3, #4, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0368 A[Catch: Exception -> 0x0201, TRY_LEAVE, TryCatch #9 {Exception -> 0x0201, blocks: (B:65:0x01e4, B:67:0x01e8, B:69:0x01f3, B:71:0x01f7, B:74:0x0204, B:76:0x0247, B:77:0x024f, B:79:0x0255, B:81:0x025b, B:83:0x0267, B:85:0x026b, B:86:0x0274, B:94:0x0291, B:102:0x02ae, B:99:0x02a7, B:101:0x02ab, B:91:0x028a, B:93:0x028e, B:105:0x02e0, B:117:0x031b, B:119:0x031f, B:121:0x0323, B:123:0x032e, B:131:0x034b, B:139:0x0368, B:154:0x03a5, B:169:0x03de, B:173:0x03ec, B:174:0x03ee, B:176:0x03fb, B:177:0x0401, B:179:0x040e, B:180:0x0414, B:182:0x042c, B:166:0x03d7, B:168:0x03db, B:151:0x039e, B:153:0x03a2, B:136:0x0361, B:138:0x0365, B:128:0x0344, B:130:0x0348, B:116:0x0316, B:133:0x0351, B:107:0x02e6, B:109:0x02f6, B:111:0x02fa, B:125:0x0334, B:142:0x0375, B:144:0x037d, B:146:0x0381, B:149:0x0397, B:96:0x0297, B:88:0x027a, B:157:0x03aa, B:159:0x03b6, B:161:0x03ba, B:164:0x03d0), top: B:243:0x01e4, inners: #0, #1, #2, #3, #4, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x037d A[Catch: all -> 0x0395, TryCatch #3 {all -> 0x0395, blocks: (B:142:0x0375, B:144:0x037d, B:146:0x0381, B:149:0x0397), top: B:231:0x0375, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x03a5 A[Catch: Exception -> 0x0201, TRY_LEAVE, TryCatch #9 {Exception -> 0x0201, blocks: (B:65:0x01e4, B:67:0x01e8, B:69:0x01f3, B:71:0x01f7, B:74:0x0204, B:76:0x0247, B:77:0x024f, B:79:0x0255, B:81:0x025b, B:83:0x0267, B:85:0x026b, B:86:0x0274, B:94:0x0291, B:102:0x02ae, B:99:0x02a7, B:101:0x02ab, B:91:0x028a, B:93:0x028e, B:105:0x02e0, B:117:0x031b, B:119:0x031f, B:121:0x0323, B:123:0x032e, B:131:0x034b, B:139:0x0368, B:154:0x03a5, B:169:0x03de, B:173:0x03ec, B:174:0x03ee, B:176:0x03fb, B:177:0x0401, B:179:0x040e, B:180:0x0414, B:182:0x042c, B:166:0x03d7, B:168:0x03db, B:151:0x039e, B:153:0x03a2, B:136:0x0361, B:138:0x0365, B:128:0x0344, B:130:0x0348, B:116:0x0316, B:133:0x0351, B:107:0x02e6, B:109:0x02f6, B:111:0x02fa, B:125:0x0334, B:142:0x0375, B:144:0x037d, B:146:0x0381, B:149:0x0397, B:96:0x0297, B:88:0x027a, B:157:0x03aa, B:159:0x03b6, B:161:0x03ba, B:164:0x03d0), top: B:243:0x01e4, inners: #0, #1, #2, #3, #4, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x03b6 A[Catch: all -> 0x03ce, TryCatch #8 {all -> 0x03ce, blocks: (B:157:0x03aa, B:159:0x03b6, B:161:0x03ba, B:164:0x03d0), top: B:241:0x03aa, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:176:0x03fb A[Catch: Exception -> 0x0201, TryCatch #9 {Exception -> 0x0201, blocks: (B:65:0x01e4, B:67:0x01e8, B:69:0x01f3, B:71:0x01f7, B:74:0x0204, B:76:0x0247, B:77:0x024f, B:79:0x0255, B:81:0x025b, B:83:0x0267, B:85:0x026b, B:86:0x0274, B:94:0x0291, B:102:0x02ae, B:99:0x02a7, B:101:0x02ab, B:91:0x028a, B:93:0x028e, B:105:0x02e0, B:117:0x031b, B:119:0x031f, B:121:0x0323, B:123:0x032e, B:131:0x034b, B:139:0x0368, B:154:0x03a5, B:169:0x03de, B:173:0x03ec, B:174:0x03ee, B:176:0x03fb, B:177:0x0401, B:179:0x040e, B:180:0x0414, B:182:0x042c, B:166:0x03d7, B:168:0x03db, B:151:0x039e, B:153:0x03a2, B:136:0x0361, B:138:0x0365, B:128:0x0344, B:130:0x0348, B:116:0x0316, B:133:0x0351, B:107:0x02e6, B:109:0x02f6, B:111:0x02fa, B:125:0x0334, B:142:0x0375, B:144:0x037d, B:146:0x0381, B:149:0x0397, B:96:0x0297, B:88:0x027a, B:157:0x03aa, B:159:0x03b6, B:161:0x03ba, B:164:0x03d0), top: B:243:0x01e4, inners: #0, #1, #2, #3, #4, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x040e A[Catch: Exception -> 0x0201, TryCatch #9 {Exception -> 0x0201, blocks: (B:65:0x01e4, B:67:0x01e8, B:69:0x01f3, B:71:0x01f7, B:74:0x0204, B:76:0x0247, B:77:0x024f, B:79:0x0255, B:81:0x025b, B:83:0x0267, B:85:0x026b, B:86:0x0274, B:94:0x0291, B:102:0x02ae, B:99:0x02a7, B:101:0x02ab, B:91:0x028a, B:93:0x028e, B:105:0x02e0, B:117:0x031b, B:119:0x031f, B:121:0x0323, B:123:0x032e, B:131:0x034b, B:139:0x0368, B:154:0x03a5, B:169:0x03de, B:173:0x03ec, B:174:0x03ee, B:176:0x03fb, B:177:0x0401, B:179:0x040e, B:180:0x0414, B:182:0x042c, B:166:0x03d7, B:168:0x03db, B:151:0x039e, B:153:0x03a2, B:136:0x0361, B:138:0x0365, B:128:0x0344, B:130:0x0348, B:116:0x0316, B:133:0x0351, B:107:0x02e6, B:109:0x02f6, B:111:0x02fa, B:125:0x0334, B:142:0x0375, B:144:0x037d, B:146:0x0381, B:149:0x0397, B:96:0x0297, B:88:0x027a, B:157:0x03aa, B:159:0x03b6, B:161:0x03ba, B:164:0x03d0), top: B:243:0x01e4, inners: #0, #1, #2, #3, #4, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x042c A[Catch: Exception -> 0x0201, TRY_LEAVE, TryCatch #9 {Exception -> 0x0201, blocks: (B:65:0x01e4, B:67:0x01e8, B:69:0x01f3, B:71:0x01f7, B:74:0x0204, B:76:0x0247, B:77:0x024f, B:79:0x0255, B:81:0x025b, B:83:0x0267, B:85:0x026b, B:86:0x0274, B:94:0x0291, B:102:0x02ae, B:99:0x02a7, B:101:0x02ab, B:91:0x028a, B:93:0x028e, B:105:0x02e0, B:117:0x031b, B:119:0x031f, B:121:0x0323, B:123:0x032e, B:131:0x034b, B:139:0x0368, B:154:0x03a5, B:169:0x03de, B:173:0x03ec, B:174:0x03ee, B:176:0x03fb, B:177:0x0401, B:179:0x040e, B:180:0x0414, B:182:0x042c, B:166:0x03d7, B:168:0x03db, B:151:0x039e, B:153:0x03a2, B:136:0x0361, B:138:0x0365, B:128:0x0344, B:130:0x0348, B:116:0x0316, B:133:0x0351, B:107:0x02e6, B:109:0x02f6, B:111:0x02fa, B:125:0x0334, B:142:0x0375, B:144:0x037d, B:146:0x0381, B:149:0x0397, B:96:0x0297, B:88:0x027a, B:157:0x03aa, B:159:0x03b6, B:161:0x03ba, B:164:0x03d0), top: B:243:0x01e4, inners: #0, #1, #2, #3, #4, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0351 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0334 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0375 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0297 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private C3674a m16122a(CellInfo cellInfo, C3674a c3674a, TelephonyManager telephonyManager) {
        boolean z10;
        int iIntValue;
        C3717e c3717eM16373h;
        StringBuilder sb2;
        int i10;
        CellIdentityNr cellIdentityNrM16189a;
        CellIdentityNr cellIdentityNr;
        int iM16130d;
        int iM16119a;
        int iM16127b;
        int tac;
        CellSignalStrengthNr cellSignalStrengthNrM16203a;
        C3717e c3717eM16373h2;
        StringBuilder sb3;
        int i11 = Build.VERSION.SDK_INT;
        C3674a c3674a2 = new C3674a();
        if (cellInfo instanceof CellInfoGsm) {
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("CellInfoGsm");
            }
            c3674a2.f17396c = m16130d(cellIdentity.getMcc());
            c3674a2.f17397d = m16130d(cellIdentity.getMnc());
            c3674a2.f17394a = m16130d(cellIdentity.getLac());
            c3674a2.f17395b = m16130d(cellIdentity.getCid());
            c3674a2.f17402i = 'g';
            c3674a2.f17401h = cellInfoGsm.getCellSignalStrength().getAsuLevel();
            c3674a2.f17405l = 2;
            if (i11 >= 28) {
                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
            }
            z10 = true;
        } else {
            if (cellInfo instanceof CellInfoCdma) {
                CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                boolean z11 = InterfaceC3713a.f17469c;
                if (z11 && InterfaceC3713a.f17470d) {
                    C3719g.m16373h().mo16313a("CellInfoCdma");
                    C3719g.m16373h().mo16313a("lat = " + cellIdentity2.getLatitude());
                    C3719g.m16373h().mo16313a("lon = " + cellIdentity2.getLongitude());
                }
                c3674a2.f17398e = cellIdentity2.getLatitude();
                c3674a2.f17399f = cellIdentity2.getLongitude();
                c3674a2.f17397d = m16130d(cellIdentity2.getSystemId());
                c3674a2.f17394a = m16130d(cellIdentity2.getNetworkId());
                c3674a2.f17395b = m16130d(cellIdentity2.getBasestationId());
                c3674a2.f17402i = 'c';
                c3674a2.f17401h = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                c3674a2.f17405l = 1;
                if (i11 >= 28) {
                    c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                }
                if (c3674a == null || (i10 = c3674a.f17396c) <= 0) {
                    try {
                        String networkOperator = telephonyManager.getNetworkOperator();
                        if (networkOperator == null || networkOperator.length() <= 0 || networkOperator.length() < 3 || (iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue()) < 0) {
                            iIntValue = -1;
                        }
                    } catch (Exception e10) {
                        if (InterfaceC3713a.f17469c) {
                            e10.printStackTrace();
                        }
                    }
                    if (iIntValue > 0) {
                        c3674a2.f17396c = iIntValue;
                        if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                            c3717eM16373h = C3719g.m16373h();
                            sb2 = new StringBuilder("cdma set old mcc = ");
                            sb2.append(c3674a2.f17396c);
                            c3717eM16373h.mo16313a(sb2.toString());
                        }
                    }
                } else {
                    c3674a2.f17396c = i10;
                    if (z11 && InterfaceC3713a.f17470d) {
                        c3717eM16373h = C3719g.m16373h();
                        sb2 = new StringBuilder("cdma set old cellinfo mcc = ");
                        sb2.append(c3674a2.f17396c);
                        c3717eM16373h.mo16313a(sb2.toString());
                    }
                }
            } else if (cellInfo instanceof CellInfoLte) {
                CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                    C3719g.m16373h().mo16313a("CellInfoLte");
                }
                c3674a2.f17396c = m16130d(cellIdentity3.getMcc());
                c3674a2.f17397d = m16130d(cellIdentity3.getMnc());
                c3674a2.f17394a = m16130d(cellIdentity3.getTac());
                c3674a2.f17395b = m16130d(cellIdentity3.getCi());
                c3674a2.f17402i = 'g';
                c3674a2.f17401h = cellInfoLte.getCellSignalStrength().getAsuLevel();
                c3674a2.f17405l = 3;
                if (i11 >= 28) {
                    c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                }
            } else {
                z10 = false;
            }
            z10 = true;
        }
        if (!z10) {
            try {
                if (cellInfo instanceof CellInfoWcdma) {
                    CellIdentityWcdma cellIdentity4 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                    if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                        C3719g.m16373h().mo16313a("CellInfoWcdma");
                    }
                    c3674a2.f17396c = m16130d(cellIdentity4.getMcc());
                    c3674a2.f17397d = m16130d(cellIdentity4.getMnc());
                    c3674a2.f17394a = m16130d(cellIdentity4.getLac());
                    c3674a2.f17395b = m16130d(cellIdentity4.getCid());
                    c3674a2.f17402i = 'g';
                    c3674a2.f17401h = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getAsuLevel();
                    c3674a2.f17405l = 4;
                    if (Build.VERSION.SDK_INT >= 28) {
                        c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                    }
                } else if (Build.VERSION.SDK_INT >= 29) {
                    if (C3708w.m16216a(cellInfo)) {
                        CellIdentityTdscdma cellIdentity5 = C3686f0.m16194a(cellInfo).getCellIdentity();
                        if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                            C3719g.m16373h().mo16313a("CellInfoTdscdma");
                        }
                        if (cellIdentity5.getMccString() != null) {
                            try {
                                c3674a2.f17396c = Integer.valueOf(cellIdentity5.getMccString()).intValue();
                            } catch (Throwable th2) {
                                if (InterfaceC3713a.f17469c) {
                                    th2.printStackTrace();
                                }
                            }
                            if (cellIdentity5.getMncString() != null) {
                                try {
                                    c3674a2.f17397d = Integer.valueOf(cellIdentity5.getMncString()).intValue();
                                } catch (Throwable th3) {
                                    if (InterfaceC3713a.f17469c) {
                                        th3.printStackTrace();
                                    }
                                }
                            }
                            c3674a2.f17394a = m16130d(cellIdentity5.getLac());
                            c3674a2.f17395b = m16130d(cellIdentity5.getCid());
                            c3674a2.f17402i = 'g';
                            c3674a2.f17401h = C3686f0.m16194a(cellInfo).getCellSignalStrength().getAsuLevel();
                            c3674a2.f17405l = 5;
                            if (Build.VERSION.SDK_INT >= 28) {
                                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                            }
                        } else {
                            if (cellIdentity5.getMncString() != null) {
                                c3674a2.f17397d = Integer.valueOf(cellIdentity5.getMncString()).intValue();
                            }
                            c3674a2.f17394a = m16130d(cellIdentity5.getLac());
                            c3674a2.f17395b = m16130d(cellIdentity5.getCid());
                            c3674a2.f17402i = 'g';
                            c3674a2.f17401h = C3686f0.m16194a(cellInfo).getCellSignalStrength().getAsuLevel();
                            c3674a2.f17405l = 5;
                            if (Build.VERSION.SDK_INT >= 28) {
                                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                            }
                        }
                    } else if (C3692i0.m16200a(cellInfo)) {
                        try {
                            cellIdentityNrM16189a = C3681d.m16189a(C3694j0.m16202a(cellInfo).getCellIdentity());
                            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                                C3719g.m16373h().mo16313a(" get cell nr = " + cellIdentityNrM16189a.toString());
                                cellIdentityNr = cellIdentityNrM16189a;
                                if (InterfaceC3713a.f17469c) {
                                    C3719g.m16373h().mo16313a("CellInfoNr");
                                }
                                if (cellIdentityNr != null) {
                                    if (cellIdentityNr.getMccString() != null) {
                                        c3674a2.f17396c = Integer.valueOf(cellIdentityNr.getMccString()).intValue();
                                        if (cellIdentityNr.getMncString() != null) {
                                            c3674a2.f17397d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                            iM16130d = m16130d(cellIdentityNr.getTac());
                                            c3674a2.f17394a = iM16130d;
                                            if (iM16130d == -1) {
                                                iM16119a = m16119a(cellIdentityNr);
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for huawei = " + iM16119a);
                                                }
                                                c3674a2.f17394a = m16130d(iM16119a);
                                                if (c3674a2.f17394a == -1) {
                                                    iM16127b = m16127b(cellIdentityNr.toString());
                                                    if (InterfaceC3713a.f17469c) {
                                                        C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                    }
                                                    c3674a2.f17394a = m16130d(iM16127b);
                                                }
                                                tac = cellIdentityNr.getTac();
                                                if (c3674a2.f17394a == -1) {
                                                    c3674a2.f17394a = tac;
                                                }
                                                if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                    c3674a2.f17395b = cellIdentityNr.getNci();
                                                }
                                                c3674a2.f17402i = 'g';
                                                c3674a2.f17405l = 6;
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                                }
                                                cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                                c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                                if (c3674a2.m16115b()) {
                                                    c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                                }
                                            } else {
                                                if (c3674a2.f17394a == -1) {
                                                    iM16127b = m16127b(cellIdentityNr.toString());
                                                    if (InterfaceC3713a.f17469c) {
                                                        C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                    }
                                                    c3674a2.f17394a = m16130d(iM16127b);
                                                }
                                                tac = cellIdentityNr.getTac();
                                                if (c3674a2.f17394a == -1) {
                                                    c3674a2.f17394a = tac;
                                                }
                                                if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                    c3674a2.f17395b = cellIdentityNr.getNci();
                                                }
                                                c3674a2.f17402i = 'g';
                                                c3674a2.f17405l = 6;
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                                }
                                                cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                                c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                                if (c3674a2.m16115b()) {
                                                    c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                                }
                                            }
                                        } else {
                                            iM16130d = m16130d(cellIdentityNr.getTac());
                                            c3674a2.f17394a = iM16130d;
                                            if (iM16130d == -1) {
                                                iM16119a = m16119a(cellIdentityNr);
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for huawei = " + iM16119a);
                                                }
                                                c3674a2.f17394a = m16130d(iM16119a);
                                                if (c3674a2.f17394a == -1) {
                                                    iM16127b = m16127b(cellIdentityNr.toString());
                                                    if (InterfaceC3713a.f17469c) {
                                                        C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                    }
                                                    c3674a2.f17394a = m16130d(iM16127b);
                                                }
                                                tac = cellIdentityNr.getTac();
                                                if (c3674a2.f17394a == -1) {
                                                    c3674a2.f17394a = tac;
                                                }
                                                if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                    c3674a2.f17395b = cellIdentityNr.getNci();
                                                }
                                                c3674a2.f17402i = 'g';
                                                c3674a2.f17405l = 6;
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                                }
                                                cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                                c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                                if (c3674a2.m16115b()) {
                                                    c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                                }
                                            } else {
                                                if (c3674a2.f17394a == -1) {
                                                    iM16127b = m16127b(cellIdentityNr.toString());
                                                    if (InterfaceC3713a.f17469c) {
                                                        C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                    }
                                                    c3674a2.f17394a = m16130d(iM16127b);
                                                }
                                                tac = cellIdentityNr.getTac();
                                                if (c3674a2.f17394a == -1) {
                                                    c3674a2.f17394a = tac;
                                                }
                                                if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                    c3674a2.f17395b = cellIdentityNr.getNci();
                                                }
                                                c3674a2.f17402i = 'g';
                                                c3674a2.f17405l = 6;
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                                }
                                                cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                                c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                                if (c3674a2.m16115b()) {
                                                    c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                                }
                                            }
                                        }
                                    } else if (cellIdentityNr.getMncString() != null) {
                                        c3674a2.f17397d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                        iM16130d = m16130d(cellIdentityNr.getTac());
                                        c3674a2.f17394a = iM16130d;
                                        if (iM16130d == -1) {
                                            iM16119a = m16119a(cellIdentityNr);
                                            if (InterfaceC3713a.f17469c) {
                                                C3719g.m16373h().mo16313a(" get nrtac for huawei = " + iM16119a);
                                            }
                                            c3674a2.f17394a = m16130d(iM16119a);
                                            if (c3674a2.f17394a == -1) {
                                                iM16127b = m16127b(cellIdentityNr.toString());
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                }
                                                c3674a2.f17394a = m16130d(iM16127b);
                                            }
                                            tac = cellIdentityNr.getTac();
                                            if (c3674a2.f17394a == -1) {
                                                c3674a2.f17394a = tac;
                                            }
                                            if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                c3674a2.f17395b = cellIdentityNr.getNci();
                                            }
                                            c3674a2.f17402i = 'g';
                                            c3674a2.f17405l = 6;
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                            }
                                            cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                            c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                            if (c3674a2.m16115b()) {
                                                c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                            }
                                        } else {
                                            if (c3674a2.f17394a == -1) {
                                                iM16127b = m16127b(cellIdentityNr.toString());
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                }
                                                c3674a2.f17394a = m16130d(iM16127b);
                                            }
                                            tac = cellIdentityNr.getTac();
                                            if (c3674a2.f17394a == -1) {
                                                c3674a2.f17394a = tac;
                                            }
                                            if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                c3674a2.f17395b = cellIdentityNr.getNci();
                                            }
                                            c3674a2.f17402i = 'g';
                                            c3674a2.f17405l = 6;
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                            }
                                            cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                            c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                            if (c3674a2.m16115b()) {
                                                c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                            }
                                        }
                                    } else {
                                        iM16130d = m16130d(cellIdentityNr.getTac());
                                        c3674a2.f17394a = iM16130d;
                                        if (iM16130d == -1) {
                                            iM16119a = m16119a(cellIdentityNr);
                                            if (InterfaceC3713a.f17469c) {
                                                C3719g.m16373h().mo16313a(" get nrtac for huawei = " + iM16119a);
                                            }
                                            c3674a2.f17394a = m16130d(iM16119a);
                                            if (c3674a2.f17394a == -1) {
                                                iM16127b = m16127b(cellIdentityNr.toString());
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                }
                                                c3674a2.f17394a = m16130d(iM16127b);
                                            }
                                            tac = cellIdentityNr.getTac();
                                            if (c3674a2.f17394a == -1) {
                                                c3674a2.f17394a = tac;
                                            }
                                            if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                c3674a2.f17395b = cellIdentityNr.getNci();
                                            }
                                            c3674a2.f17402i = 'g';
                                            c3674a2.f17405l = 6;
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                            }
                                            cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                            c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                            if (c3674a2.m16115b()) {
                                                c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                            }
                                        } else {
                                            if (c3674a2.f17394a == -1) {
                                                iM16127b = m16127b(cellIdentityNr.toString());
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                }
                                                c3674a2.f17394a = m16130d(iM16127b);
                                            }
                                            tac = cellIdentityNr.getTac();
                                            if (c3674a2.f17394a == -1) {
                                                c3674a2.f17394a = tac;
                                            }
                                            if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                c3674a2.f17395b = cellIdentityNr.getNci();
                                            }
                                            c3674a2.f17402i = 'g';
                                            c3674a2.f17405l = 6;
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                            }
                                            cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                            c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                            if (c3674a2.m16115b()) {
                                                c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                            }
                                        }
                                    }
                                }
                            } else {
                                cellIdentityNr = cellIdentityNrM16189a;
                                if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                                    C3719g.m16373h().mo16313a("CellInfoNr");
                                }
                                if (cellIdentityNr != null) {
                                    if (cellIdentityNr.getMccString() != null) {
                                        try {
                                            c3674a2.f17396c = Integer.valueOf(cellIdentityNr.getMccString()).intValue();
                                        } catch (Throwable th4) {
                                            if (InterfaceC3713a.f17469c) {
                                                th4.printStackTrace();
                                            }
                                        }
                                        if (cellIdentityNr.getMncString() != null) {
                                            try {
                                                c3674a2.f17397d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                            } catch (Throwable th5) {
                                                if (InterfaceC3713a.f17469c) {
                                                    th5.printStackTrace();
                                                }
                                            }
                                            iM16130d = m16130d(cellIdentityNr.getTac());
                                            c3674a2.f17394a = iM16130d;
                                            if (iM16130d == -1) {
                                                try {
                                                    iM16119a = m16119a(cellIdentityNr);
                                                    if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                                                        C3719g.m16373h().mo16313a(" get nrtac for huawei = " + iM16119a);
                                                    }
                                                    c3674a2.f17394a = m16130d(iM16119a);
                                                } catch (Throwable th6) {
                                                    if (InterfaceC3713a.f17469c) {
                                                        th6.printStackTrace();
                                                    }
                                                }
                                                if (c3674a2.f17394a == -1) {
                                                    try {
                                                        iM16127b = m16127b(cellIdentityNr.toString());
                                                        if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                                                            C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                        }
                                                        c3674a2.f17394a = m16130d(iM16127b);
                                                    } catch (Throwable th7) {
                                                        if (InterfaceC3713a.f17469c) {
                                                            th7.printStackTrace();
                                                        }
                                                    }
                                                }
                                                tac = cellIdentityNr.getTac();
                                                if (c3674a2.f17394a == -1 && tac != Integer.MAX_VALUE) {
                                                    c3674a2.f17394a = tac;
                                                }
                                                if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                    c3674a2.f17395b = cellIdentityNr.getNci();
                                                }
                                                c3674a2.f17402i = 'g';
                                                c3674a2.f17405l = 6;
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                                }
                                                cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                                c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                                if (c3674a2.m16115b()) {
                                                    c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                                }
                                            } else {
                                                if (c3674a2.f17394a == -1) {
                                                    iM16127b = m16127b(cellIdentityNr.toString());
                                                    if (InterfaceC3713a.f17469c) {
                                                        C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                    }
                                                    c3674a2.f17394a = m16130d(iM16127b);
                                                }
                                                tac = cellIdentityNr.getTac();
                                                if (c3674a2.f17394a == -1) {
                                                    c3674a2.f17394a = tac;
                                                }
                                                if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                    c3674a2.f17395b = cellIdentityNr.getNci();
                                                }
                                                c3674a2.f17402i = 'g';
                                                c3674a2.f17405l = 6;
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                                }
                                                cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                                c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                                if (c3674a2.m16115b()) {
                                                    c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                                }
                                            }
                                        } else {
                                            iM16130d = m16130d(cellIdentityNr.getTac());
                                            c3674a2.f17394a = iM16130d;
                                            if (iM16130d == -1) {
                                                iM16119a = m16119a(cellIdentityNr);
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for huawei = " + iM16119a);
                                                }
                                                c3674a2.f17394a = m16130d(iM16119a);
                                                if (c3674a2.f17394a == -1) {
                                                    iM16127b = m16127b(cellIdentityNr.toString());
                                                    if (InterfaceC3713a.f17469c) {
                                                        C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                    }
                                                    c3674a2.f17394a = m16130d(iM16127b);
                                                }
                                                tac = cellIdentityNr.getTac();
                                                if (c3674a2.f17394a == -1) {
                                                    c3674a2.f17394a = tac;
                                                }
                                                if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                    c3674a2.f17395b = cellIdentityNr.getNci();
                                                }
                                                c3674a2.f17402i = 'g';
                                                c3674a2.f17405l = 6;
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                                }
                                                cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                                c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                                if (c3674a2.m16115b()) {
                                                    c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                                }
                                            } else {
                                                if (c3674a2.f17394a == -1) {
                                                    iM16127b = m16127b(cellIdentityNr.toString());
                                                    if (InterfaceC3713a.f17469c) {
                                                        C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                    }
                                                    c3674a2.f17394a = m16130d(iM16127b);
                                                }
                                                tac = cellIdentityNr.getTac();
                                                if (c3674a2.f17394a == -1) {
                                                    c3674a2.f17394a = tac;
                                                }
                                                if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                    c3674a2.f17395b = cellIdentityNr.getNci();
                                                }
                                                c3674a2.f17402i = 'g';
                                                c3674a2.f17405l = 6;
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                                }
                                                cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                                c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                                if (c3674a2.m16115b()) {
                                                    c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                                }
                                            }
                                        }
                                    } else if (cellIdentityNr.getMncString() != null) {
                                        c3674a2.f17397d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                        iM16130d = m16130d(cellIdentityNr.getTac());
                                        c3674a2.f17394a = iM16130d;
                                        if (iM16130d == -1) {
                                            iM16119a = m16119a(cellIdentityNr);
                                            if (InterfaceC3713a.f17469c) {
                                                C3719g.m16373h().mo16313a(" get nrtac for huawei = " + iM16119a);
                                            }
                                            c3674a2.f17394a = m16130d(iM16119a);
                                            if (c3674a2.f17394a == -1) {
                                                iM16127b = m16127b(cellIdentityNr.toString());
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                }
                                                c3674a2.f17394a = m16130d(iM16127b);
                                            }
                                            tac = cellIdentityNr.getTac();
                                            if (c3674a2.f17394a == -1) {
                                                c3674a2.f17394a = tac;
                                            }
                                            if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                c3674a2.f17395b = cellIdentityNr.getNci();
                                            }
                                            c3674a2.f17402i = 'g';
                                            c3674a2.f17405l = 6;
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                            }
                                            cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                            c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                            if (c3674a2.m16115b()) {
                                                c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                            }
                                        } else {
                                            if (c3674a2.f17394a == -1) {
                                                iM16127b = m16127b(cellIdentityNr.toString());
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                }
                                                c3674a2.f17394a = m16130d(iM16127b);
                                            }
                                            tac = cellIdentityNr.getTac();
                                            if (c3674a2.f17394a == -1) {
                                                c3674a2.f17394a = tac;
                                            }
                                            if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                c3674a2.f17395b = cellIdentityNr.getNci();
                                            }
                                            c3674a2.f17402i = 'g';
                                            c3674a2.f17405l = 6;
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                            }
                                            cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                            c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                            if (c3674a2.m16115b()) {
                                                c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                            }
                                        }
                                    } else {
                                        iM16130d = m16130d(cellIdentityNr.getTac());
                                        c3674a2.f17394a = iM16130d;
                                        if (iM16130d == -1) {
                                            iM16119a = m16119a(cellIdentityNr);
                                            if (InterfaceC3713a.f17469c) {
                                                C3719g.m16373h().mo16313a(" get nrtac for huawei = " + iM16119a);
                                            }
                                            c3674a2.f17394a = m16130d(iM16119a);
                                            if (c3674a2.f17394a == -1) {
                                                iM16127b = m16127b(cellIdentityNr.toString());
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                }
                                                c3674a2.f17394a = m16130d(iM16127b);
                                            }
                                            tac = cellIdentityNr.getTac();
                                            if (c3674a2.f17394a == -1) {
                                                c3674a2.f17394a = tac;
                                            }
                                            if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                c3674a2.f17395b = cellIdentityNr.getNci();
                                            }
                                            c3674a2.f17402i = 'g';
                                            c3674a2.f17405l = 6;
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                            }
                                            cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                            c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                            if (c3674a2.m16115b()) {
                                                c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                            }
                                        } else {
                                            if (c3674a2.f17394a == -1) {
                                                iM16127b = m16127b(cellIdentityNr.toString());
                                                if (InterfaceC3713a.f17469c) {
                                                    C3719g.m16373h().mo16313a(" get nrtac for samsung = " + iM16127b);
                                                }
                                                c3674a2.f17394a = m16130d(iM16127b);
                                            }
                                            tac = cellIdentityNr.getTac();
                                            if (c3674a2.f17394a == -1) {
                                                c3674a2.f17394a = tac;
                                            }
                                            if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                c3674a2.f17395b = cellIdentityNr.getNci();
                                            }
                                            c3674a2.f17402i = 'g';
                                            c3674a2.f17405l = 6;
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                c3674a2.f17403j = cellInfo.getCellConnectionStatus();
                                            }
                                            cellSignalStrengthNrM16203a = C3695k.m16203a(C3694j0.m16202a(cellInfo).getCellSignalStrength());
                                            c3674a2.f17401h = cellSignalStrengthNrM16203a.getAsuLevel();
                                            if (c3674a2.m16115b()) {
                                                c3674a2.f17409p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getCsiSinr()), Integer.valueOf(cellSignalStrengthNrM16203a.getDbm()), Integer.valueOf(cellSignalStrengthNrM16203a.getLevel()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrp()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsRsrq()), Integer.valueOf(cellSignalStrengthNrM16203a.getSsSinr()));
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th8) {
                            th8.printStackTrace();
                            cellIdentityNrM16189a = null;
                        }
                    }
                }
            } catch (Exception e11) {
                if (InterfaceC3713a.f17469c) {
                    e11.printStackTrace();
                }
            }
        }
        if (cellInfo.isRegistered()) {
            c3674a2.f17404k = true;
        }
        try {
            if (i11 >= 30) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                boolean z12 = InterfaceC3713a.f17469c;
                if (z12 && InterfaceC3713a.f17470d) {
                    C3719g.m16373h().mo16313a("new cell delta1 time(ms) = " + SystemClock.elapsedRealtime());
                    C3719g.m16373h().mo16313a("new cell delta2 time(ms) = " + cellInfo.getTimestampMillis());
                    C3719g.m16373h().mo16313a("new cell delta3 time(ms) = " + jElapsedRealtime);
                }
                c3674a2.f17400g = System.currentTimeMillis() - jElapsedRealtime;
                if (z12) {
                    c3717eM16373h2 = C3719g.m16373h();
                    sb3 = new StringBuilder("new cell time apilevel up 30 (ms) = ");
                    sb3.append(c3674a2.f17400g);
                    c3717eM16373h2.mo16313a(sb3.toString());
                }
            } else {
                long jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                boolean z13 = InterfaceC3713a.f17469c;
                if (z13 && InterfaceC3713a.f17470d) {
                    C3719g.m16373h().mo16313a("new cell delta1 time(ns) = " + SystemClock.elapsedRealtimeNanos());
                    C3719g.m16373h().mo16313a("new cell delta2 time(ns) = " + cellInfo.getTimeStamp());
                    C3719g.m16373h().mo16313a("new cell delta3 time(ms) = " + jElapsedRealtimeNanos);
                }
                c3674a2.f17400g = System.currentTimeMillis() - jElapsedRealtimeNanos;
                if (z13 && InterfaceC3713a.f17470d) {
                    c3717eM16373h2 = C3719g.m16373h();
                    sb3 = new StringBuilder("new cell time(ms) = ");
                    sb3.append(c3674a2.f17400g);
                    c3717eM16373h2.mo16313a(sb3.toString());
                }
            }
        } catch (Error e12) {
            if (InterfaceC3713a.f17469c) {
                e12.printStackTrace();
            }
            c3674a2.f17400g = System.currentTimeMillis();
        }
        if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
            C3719g.m16373h().mo16313a("mcc = " + c3674a2.f17396c);
            C3719g.m16373h().mo16313a("mnc = " + c3674a2.f17397d);
            C3719g.m16373h().mo16313a("lac = " + c3674a2.f17394a);
            C3719g.m16373h().mo16313a("cid = " + c3674a2.f17395b);
            C3719g.m16373h().mo16313a("cs = " + c3674a2.f17403j);
        }
        return c3674a2;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[Catch: Exception -> 0x0023, TryCatch #2 {Exception -> 0x0023, blocks: (B:6:0x0012, B:8:0x0016, B:11:0x0026, B:13:0x0036, B:15:0x0039, B:18:0x003f, B:20:0x0042, B:21:0x0044, B:23:0x004a, B:25:0x0050, B:27:0x0055, B:29:0x0059, B:31:0x005d, B:32:0x008c, B:34:0x0093, B:36:0x0097, B:41:0x00a5, B:37:0x009a, B:42:0x00aa, B:44:0x00ae, B:45:0x00b5, B:47:0x00b9, B:49:0x00bd, B:51:0x00c6, B:53:0x00cc, B:55:0x00d0, B:56:0x00d2, B:60:0x00e0, B:61:0x00e2, B:63:0x00e6, B:64:0x00ed, B:66:0x00f1, B:68:0x00f5, B:70:0x00fe, B:57:0x00d7, B:59:0x00db, B:69:0x00fc, B:38:0x009d, B:40:0x00a1, B:50:0x00c4, B:26:0x0053), top: B:102:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e6 A[Catch: Exception -> 0x0023, TryCatch #2 {Exception -> 0x0023, blocks: (B:6:0x0012, B:8:0x0016, B:11:0x0026, B:13:0x0036, B:15:0x0039, B:18:0x003f, B:20:0x0042, B:21:0x0044, B:23:0x004a, B:25:0x0050, B:27:0x0055, B:29:0x0059, B:31:0x005d, B:32:0x008c, B:34:0x0093, B:36:0x0097, B:41:0x00a5, B:37:0x009a, B:42:0x00aa, B:44:0x00ae, B:45:0x00b5, B:47:0x00b9, B:49:0x00bd, B:51:0x00c6, B:53:0x00cc, B:55:0x00d0, B:56:0x00d2, B:60:0x00e0, B:61:0x00e2, B:63:0x00e6, B:64:0x00ed, B:66:0x00f1, B:68:0x00f5, B:70:0x00fe, B:57:0x00d7, B:59:0x00db, B:69:0x00fc, B:38:0x009d, B:40:0x00a1, B:50:0x00c4, B:26:0x0053), top: B:102:0x0012 }] */
    /* JADX INFO: renamed from: d */
    private void m16132d() {
        TelephonyManager telephonyManager;
        TelephonyManager telephonyManager2;
        Executor executor;
        TelephonyManager telephonyManager3;
        TelephonyManager telephonyManager4;
        Executor executor2;
        this.f17413A = System.currentTimeMillis();
        if (this.f17427i) {
            boolean z10 = false;
            try {
                if (this.f17432n == null) {
                    this.f17432n = (SubscriptionManager) this.f17441x.getSystemService("telephony_subscription_service");
                }
                int[] subscriptionIds = this.f17432n.getSubscriptionIds(0);
                int[] subscriptionIds2 = this.f17432n.getSubscriptionIds(1);
                int i10 = -1;
                int i11 = (subscriptionIds == null || subscriptionIds.length <= 0) ? -1 : subscriptionIds[0];
                if (subscriptionIds2 != null && subscriptionIds2.length > 0) {
                    i10 = subscriptionIds2[0];
                }
                if (SubscriptionManager.isValidSubscriptionId(i11) && SubscriptionManager.isValidSubscriptionId(i10)) {
                    this.f17415C = true;
                } else {
                    this.f17415C = false;
                }
                if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                    C3719g.m16373h().mo16313a("getCellInfo: subId0 = " + i11 + ", subId1 = " + i10 + ", mLastSubId0 = " + this.f17419G + ", mLastSubId1 = " + this.f17420H);
                }
                if (SubscriptionManager.isValidSubscriptionId(i11)) {
                    if (this.f17430l == null) {
                        telephonyManager3 = this.f17429k;
                    } else if (this.f17419G != i11) {
                        this.f17430l = null;
                        telephonyManager3 = this.f17429k;
                    } else {
                        if (this.f17439u == null) {
                            this.f17439u = new b();
                        }
                        telephonyManager4 = this.f17430l;
                        if (telephonyManager4 != null && (executor2 = this.f17436r) != null) {
                            telephonyManager4.requestCellInfoUpdate(executor2, this.f17439u);
                            z10 = true;
                        }
                    }
                    this.f17430l = telephonyManager3.createForSubscriptionId(i11);
                    if (this.f17439u == null) {
                        this.f17439u = new b();
                    }
                    telephonyManager4 = this.f17430l;
                    if (telephonyManager4 != null) {
                        telephonyManager4.requestCellInfoUpdate(executor2, this.f17439u);
                        z10 = true;
                    }
                } else {
                    this.f17430l = null;
                }
                if (SubscriptionManager.isValidSubscriptionId(i10)) {
                    if (this.f17431m == null) {
                        telephonyManager = this.f17429k;
                    } else if (this.f17420H != i10) {
                        this.f17431m = null;
                        telephonyManager = this.f17429k;
                    } else {
                        if (this.f17440v == null) {
                            this.f17440v = new c();
                        }
                        telephonyManager2 = this.f17431m;
                        if (telephonyManager2 != null && (executor = this.f17436r) != null) {
                            telephonyManager2.requestCellInfoUpdate(executor, this.f17440v);
                            z10 = true;
                        }
                    }
                    this.f17431m = telephonyManager.createForSubscriptionId(i10);
                    if (this.f17440v == null) {
                        this.f17440v = new c();
                    }
                    telephonyManager2 = this.f17431m;
                    if (telephonyManager2 != null) {
                        telephonyManager2.requestCellInfoUpdate(executor, this.f17440v);
                        z10 = true;
                    }
                } else {
                    this.f17431m = null;
                }
                this.f17419G = i11;
                this.f17420H = i10;
            } catch (Exception e10) {
                if (InterfaceC3713a.f17469c) {
                    e10.printStackTrace();
                }
            }
            if (!z10) {
                m16136e();
            }
        } else {
            m16136e();
        }
        synchronized (this.f17421I) {
            try {
                try {
                    if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                        C3719g.m16373h().mo16313a("start waiting update to finish");
                    }
                    int i12 = this.f17425g.get();
                    if (i12 != 0) {
                        this.f17421I.wait(i12);
                    }
                } catch (InterruptedException e11) {
                    if (InterfaceC3713a.f17469c) {
                        e11.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private String m16135e(C3674a c3674a) {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw2=");
        stringBuffer.append(c3674a.f17402i);
        stringBuffer.append(String.format(Locale.CHINA, "&cl2=%d|%d|%d|%d&cl_s2=%d&clp2=%d&cl_t2=%d", Integer.valueOf(c3674a.f17396c), Integer.valueOf(c3674a.f17397d), Integer.valueOf(c3674a.f17394a), Long.valueOf(c3674a.f17395b), Integer.valueOf(c3674a.f17401h), Integer.valueOf(c3674a.f17405l), Long.valueOf(c3674a.f17400g)));
        if (c3674a.f17403j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs2=");
            stringBuffer.append(c3674a.f17403j);
        }
        if (c3674a.f17409p != null) {
            stringBuffer.append("&clnrs2=");
            stringBuffer.append(c3674a.f17409p);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public synchronized void m16139f() {
        CellLocation cellLocation;
        try {
            C3674a c3674aM16145a = m16145a(this.f17433o, this.f17429k);
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d && c3674aM16145a != null) {
                C3719g.m16373h().mo16313a("new cell api = " + m16138f(c3674aM16145a));
            }
            if (c3674aM16145a != null) {
                m16142g(c3674aM16145a);
            }
            int i10 = this.f17424f;
            if (i10 < 0 || Build.VERSION.SDK_INT <= i10) {
                if (c3674aM16145a == null || !c3674aM16145a.m16115b()) {
                    try {
                        cellLocation = this.f17429k.getCellLocation();
                    } catch (Throwable unused) {
                        cellLocation = null;
                    }
                    C3674a c3674aM16123a = cellLocation != null ? m16123a(cellLocation) : null;
                    if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d && c3674aM16123a != null) {
                        C3719g.m16373h().mo16313a(" old cell api = " + m16138f(c3674aM16123a));
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m16141g() {
        C3717e c3717eM16373h;
        String str;
        String strM16222a = C3714b.m16222a(this.f17441x);
        if (strM16222a == null) {
            return;
        }
        File file = new File(strM16222a + File.separator + "lcvif2.dat");
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                long j10 = 0;
                randomAccessFile.seek(0L);
                long j11 = randomAccessFile.readLong();
                if (System.currentTimeMillis() - j11 > 60000) {
                    if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                        C3719g.m16373h().mo16313a("cellbuffer System.currentTimeMillis() - time > 1 *60 *1000" + j11);
                    }
                    randomAccessFile.close();
                    file.delete();
                    return;
                }
                randomAccessFile.readInt();
                int i10 = 0;
                while (i10 < 3) {
                    long j12 = randomAccessFile.readLong();
                    int i11 = randomAccessFile.readInt();
                    int i12 = randomAccessFile.readInt();
                    int i13 = randomAccessFile.readInt();
                    long j13 = randomAccessFile.readLong();
                    int i14 = randomAccessFile.readInt();
                    boolean z10 = InterfaceC3713a.f17469c;
                    if (z10 && InterfaceC3713a.f17470d) {
                        C3719g.m16373h().mo16313a("cellbuffer cell info = " + j12 + " " + i11 + " " + i12 + " " + i13 + " " + j13 + " " + i14);
                    }
                    char c10 = i14 == 1 ? 'g' : (char) 0;
                    if (i14 == 2) {
                        c10 = 'c';
                    }
                    char c11 = c10;
                    if (j12 != j10) {
                        C3674a c3674a = new C3674a(i13, j13, i11, i12, 0, c11, -1);
                        c3674a.f17400g = j12;
                        if (c3674a.m16115b()) {
                            this.f17417E = true;
                            this.f17435q.add(c3674a);
                        }
                        if (z10 && InterfaceC3713a.f17470d) {
                            c3717eM16373h = C3719g.m16373h();
                            str = "loc cell " + m16152b(c3674a);
                            c3717eM16373h.mo16313a(str);
                        }
                    } else if (z10 && InterfaceC3713a.f17470d) {
                        c3717eM16373h = C3719g.m16373h();
                        str = "loc cell time1 == 0";
                        c3717eM16373h.mo16313a(str);
                    }
                    i10++;
                    j10 = j10;
                }
                randomAccessFile.close();
            } catch (Exception e10) {
                if (InterfaceC3713a.f17469c) {
                    e10.printStackTrace();
                }
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m16143h() {
        List<C3674a> list = this.f17435q;
        if (list == null && this.f17434p == null) {
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("cellbuffer mTrackList == null");
                return;
            }
            return;
        }
        if (list == null && this.f17434p != null) {
            LinkedList linkedList = new LinkedList();
            this.f17435q = linkedList;
            linkedList.add(this.f17434p);
        }
        String strM16222a = C3714b.m16222a(this.f17441x);
        if (strM16222a == null || this.f17435q == null) {
            return;
        }
        File file = new File(strM16222a + File.separator + "lcvif2.dat");
        int size = this.f17435q.size();
        try {
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeLong(this.f17435q.get(size - 1).f17400g);
            randomAccessFile.writeInt(size);
            for (int i10 = 0; i10 < 3 - size; i10++) {
                randomAccessFile.writeLong(0L);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeLong(-1L);
                randomAccessFile.writeInt(2);
            }
            for (int i11 = 0; i11 < size; i11++) {
                randomAccessFile.writeLong(this.f17435q.get(i11).f17400g);
                randomAccessFile.writeInt(this.f17435q.get(i11).f17396c);
                randomAccessFile.writeInt(this.f17435q.get(i11).f17397d);
                randomAccessFile.writeInt(this.f17435q.get(i11).f17394a);
                randomAccessFile.writeLong(this.f17435q.get(i11).f17395b);
                if (this.f17435q.get(i11).f17402i == 'g') {
                    randomAccessFile.writeInt(1);
                } else if (this.f17435q.get(i11).f17402i == 'c') {
                    randomAccessFile.writeInt(2);
                } else {
                    randomAccessFile.writeInt(3);
                }
            }
            randomAccessFile.close();
        } catch (Exception e10) {
            if (InterfaceC3713a.f17469c) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m16144i() {
        this.f17418F.post(new Runnable() { // from class: com.baidu.location.c.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C3675a.this.m16139f();
                    synchronized (C3675a.this.f17421I) {
                        try {
                            C3675a.this.f17421I.notifyAll();
                            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                                C3719g.m16373h().mo16313a("update mCellInfo completed");
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (Exception e10) {
                    if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                        C3719g.m16373h().mo16313a("handleCellInfo error = " + e10);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public String m16152b(C3674a c3674a) {
        int i10;
        if (c3674a == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw=");
        stringBuffer.append(c3674a.f17402i);
        Locale locale = Locale.CHINA;
        stringBuffer.append(String.format(locale, "&cl=%d|%d|%d|%d&cl_s=%d", Integer.valueOf(c3674a.f17396c), Integer.valueOf(c3674a.f17397d), Integer.valueOf(c3674a.f17394a), Long.valueOf(c3674a.f17395b), Integer.valueOf(c3674a.f17401h)));
        if (c3674a.f17398e < Integer.MAX_VALUE && (i10 = c3674a.f17399f) < Integer.MAX_VALUE) {
            stringBuffer.append(String.format(locale, "&cdmall=%.6f|%.6f", Double.valueOf(((double) i10) / 14400.0d), Double.valueOf(((double) c3674a.f17398e) / 14400.0d)));
        }
        stringBuffer.append("&cl_t=");
        stringBuffer.append(c3674a.f17400g);
        stringBuffer.append("&cl_api=");
        stringBuffer.append(c3674a.f17406m);
        stringBuffer.append("&clp=");
        stringBuffer.append(c3674a.f17405l);
        if (c3674a.f17409p != null) {
            stringBuffer.append("&clnrs=");
            stringBuffer.append(c3674a.f17409p);
        }
        if (Build.VERSION.SDK_INT >= 28 && c3674a.f17403j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs=");
            stringBuffer.append(c3674a.f17403j);
        }
        try {
            List<C3674a> list = this.f17435q;
            if (list != null && list.size() > 0) {
                int size = this.f17435q.size();
                stringBuffer.append("&clt=");
                for (int i11 = 0; i11 < size; i11++) {
                    C3674a c3674a2 = this.f17435q.get(i11);
                    if (c3674a2 != null) {
                        int i12 = c3674a2.f17396c;
                        if (i12 != c3674a.f17396c) {
                            stringBuffer.append(i12);
                        }
                        stringBuffer.append("|");
                        int i13 = c3674a2.f17397d;
                        if (i13 != c3674a.f17397d) {
                            stringBuffer.append(i13);
                        }
                        stringBuffer.append("|");
                        int i14 = c3674a2.f17394a;
                        if (i14 != c3674a.f17394a) {
                            stringBuffer.append(i14);
                        }
                        stringBuffer.append("|");
                        long j10 = c3674a2.f17395b;
                        if (j10 != c3674a.f17395b) {
                            stringBuffer.append(j10);
                        }
                        stringBuffer.append("|");
                        stringBuffer.append((System.currentTimeMillis() - c3674a2.f17400g) / 1000);
                        stringBuffer.append(";");
                    }
                }
            }
        } catch (Exception e10) {
            if (InterfaceC3713a.f17469c) {
                e10.printStackTrace();
            }
        }
        if (this.f17422a > 100) {
            this.f17422a = 0;
        }
        int i15 = this.f17422a + (f17411b << 8);
        boolean z10 = InterfaceC3713a.f17469c;
        if (z10 && InterfaceC3713a.f17470d) {
            C3719g.m16373h().mo16313a("sim state:" + this.f17422a + SystemInfoUtil.COMMA + i15);
        }
        stringBuffer.append("&cs=" + i15);
        String str = c3674a.f17407n;
        if (str != null) {
            stringBuffer.append(str);
        }
        if (z10 && InterfaceC3713a.f17470d) {
            C3719g.m16373h().mo16313a("cell sb.toString() = " + stringBuffer.toString());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public C3674a m16156c(int i10) {
        C3717e c3717eM16373h;
        String str;
        C3674a c3674a;
        if (this.f17429k != null) {
            try {
                m16139f();
                boolean z10 = InterfaceC3713a.f17469c;
                if (z10 && InterfaceC3713a.f17470d) {
                    C3719g.m16373h().mo16313a(" lastDiffTime = " + this.f17414B + ", diffTime = " + i10);
                }
                if (Build.VERSION.SDK_INT >= 29 && this.f17443z) {
                    if (i10 < Integer.MAX_VALUE) {
                        long j10 = i10;
                        if (j10 != this.f17414B) {
                            if (z10 && InterfaceC3713a.f17470d) {
                                c3717eM16373h = C3719g.m16373h();
                                str = "diff time is changed";
                                c3717eM16373h.mo16313a(str);
                            }
                            m16132d();
                        } else if (System.currentTimeMillis() - this.f17413A > j10) {
                            if (z10 && InterfaceC3713a.f17470d) {
                                c3717eM16373h = C3719g.m16373h();
                                str = " over diff time";
                                c3717eM16373h.mo16313a(str);
                            }
                            m16132d();
                        }
                    }
                    this.f17414B = i10;
                }
            } catch (Exception e10) {
                if (InterfaceC3713a.f17469c) {
                    e10.printStackTrace();
                }
            }
        }
        C3674a c3674a2 = this.f17433o;
        if (c3674a2 != null && c3674a2.m16118e()) {
            this.f17434p = null;
            this.f17434p = new C3674a(this.f17433o);
        }
        C3674a c3674a3 = this.f17433o;
        if (c3674a3 != null && c3674a3.m16117d() && (c3674a = this.f17434p) != null) {
            C3674a c3674a4 = this.f17433o;
            if (c3674a4.f17402i == 'g') {
                c3674a4.f17397d = c3674a.f17397d;
                c3674a4.f17396c = c3674a.f17396c;
            }
        }
        return this.f17433o;
    }

    /* JADX INFO: renamed from: e */
    private void m16136e() {
        if (this.f17438t == null) {
            this.f17438t = new a();
        }
        Executor executor = this.f17436r;
        if (executor != null) {
            this.f17429k.requestCellInfoUpdate(executor, this.f17438t);
        }
    }

    /* JADX INFO: renamed from: f */
    private String m16138f(C3674a c3674a) {
        return String.format(Locale.CHINA, "%d|%d|%d|%d", Integer.valueOf(c3674a.f17396c), Integer.valueOf(c3674a.f17397d), Integer.valueOf(c3674a.f17394a), Long.valueOf(c3674a.f17395b));
    }

    /* JADX INFO: renamed from: c */
    public HashSet<String> m16157c(C3674a c3674a) {
        C3674a c3674aM16122a;
        StringBuilder sb2;
        HashSet<String> hashSet = new HashSet<>();
        try {
            List<CellInfo> allCellInfo = this.f17429k.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                for (CellInfo cellInfo : allCellInfo) {
                    if (!cellInfo.isRegistered() && (c3674aM16122a = m16122a(cellInfo, this.f17433o, this.f17429k)) != null) {
                        int i10 = c3674aM16122a.f17394a;
                        String string = "";
                        if (i10 != -1 && c3674aM16122a.f17395b != -1) {
                            if (c3674a.f17394a != i10) {
                                sb2 = new StringBuilder();
                                sb2.append(c3674aM16122a.f17394a);
                                sb2.append("|");
                                sb2.append(c3674aM16122a.f17395b);
                            } else {
                                sb2 = new StringBuilder();
                                sb2.append(c3674aM16122a.f17395b);
                                sb2.append("");
                            }
                            string = sb2.toString();
                        }
                        hashSet.add(string);
                    }
                }
            } else if (InterfaceC3713a.f17469c) {
                Log.d("getAllCellInfo", "=null");
            }
            return hashSet;
        } catch (Exception e10) {
            e = e10;
            e.printStackTrace();
            return hashSet;
        } catch (NoSuchMethodError e11) {
            e = e11;
            e.printStackTrace();
            return hashSet;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m16158c() {
        return this.f17417E;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    private String m16131d(C3674a c3674a) {
        String string;
        C3674a c3674aM16122a;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = null;
        try {
            List<CellInfo> allCellInfo = this.f17429k.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                sb2.append("&nc=");
                HashSet hashSet = new HashSet();
                long j10 = c3674a != null ? c3674a.f17400g : 0L;
                for (CellInfo cellInfo : allCellInfo) {
                    if (!cellInfo.isRegistered() && (c3674aM16122a = m16122a(cellInfo, this.f17433o, this.f17429k)) != null) {
                        if (c3674aM16122a.f17394a != -1 && c3674aM16122a.f17395b != -1) {
                            String str = c3674aM16122a.f17394a + "|" + c3674aM16122a.f17395b;
                            if (!hashSet.contains(str)) {
                                hashSet.add(str);
                                sb2.append(c3674aM16122a.f17396c);
                                sb2.append("|");
                                sb2.append(c3674aM16122a.f17397d);
                                sb2.append("|");
                                sb2.append(c3674aM16122a.f17394a);
                                sb2.append("|");
                                sb2.append(c3674aM16122a.f17395b);
                                sb2.append("|");
                                sb2.append(c3674aM16122a.f17401h);
                                sb2.append("|");
                                sb2.append(c3674aM16122a.f17400g - j10);
                                sb2.append(";");
                            }
                        }
                        if (Build.VERSION.SDK_INT > 28 && c3674aM16122a.f17405l == 6 && c3674aM16122a.f17409p != null && c3674aM16122a.m16115b()) {
                            if (sb3 == null) {
                                StringBuilder sb4 = new StringBuilder();
                                try {
                                    sb4.append("&ncnr=");
                                    sb3 = sb4;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sb3 = sb4;
                                    if (InterfaceC3713a.f17469c) {
                                        th.printStackTrace();
                                    }
                                    string = sb2.toString();
                                    if (sb3 != null) {
                                        return string.concat(sb3.toString());
                                    }
                                    return string;
                                }
                            }
                            sb3.append(m16138f(c3674aM16122a));
                            sb3.append(JNISearchConst.LAYER_ID_DIVIDER);
                            sb3.append(c3674aM16122a.f17409p);
                            sb3.append(";");
                        }
                    }
                }
            } else if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("getAllCellInfo = null");
            }
        } catch (Throwable th3) {
            th = th3;
        }
        string = sb2.toString();
        if (sb3 != null) {
            return string.concat(sb3.toString());
        }
        return string;
    }

    /* JADX INFO: renamed from: d */
    private static int m16130d(int i10) {
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10;
    }

    /* JADX INFO: renamed from: g */
    private void m16142g(C3674a c3674a) {
        C3674a c3674a2;
        C3674a c3674a3 = this.f17433o;
        if (c3674a.m16115b() && ((c3674a2 = this.f17433o) == null || !c3674a2.m16114a(c3674a) || m16150a(this.f17433o, c3674a))) {
            this.f17433o = c3674a;
        }
        if (c3674a.m16115b()) {
            if (c3674a3 == null || !c3674a3.m16114a(c3674a)) {
                boolean zM16115b = c3674a.m16115b();
                List<C3674a> list = this.f17435q;
                if (!zM16115b) {
                    if (list != null) {
                        list.clear();
                        return;
                    }
                    return;
                }
                int size = list.size();
                C3674a c3674a4 = size == 0 ? null : this.f17435q.get(size - 1);
                if (c3674a4 != null) {
                    long j10 = c3674a4.f17395b;
                    C3674a c3674a5 = this.f17433o;
                    if (j10 == c3674a5.f17395b && c3674a4.f17394a == c3674a5.f17394a) {
                        return;
                    }
                }
                this.f17435q.add(this.f17433o);
                if (this.f17435q.size() > 3) {
                    this.f17435q.remove(0);
                }
                if (this.f17428j) {
                    m16143h();
                }
                this.f17417E = false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public C3674a m16151b(C3674a c3674a, TelephonyManager telephonyManager) {
        CellLocation cellLocation;
        C3674a c3674aM16145a = m16145a(c3674a, telephonyManager);
        if (Build.VERSION.SDK_INT <= 28 && (c3674aM16145a == null || !c3674aM16145a.m16115b())) {
            try {
                cellLocation = telephonyManager.getCellLocation();
            } catch (Throwable unused) {
                cellLocation = null;
            }
            if (cellLocation != null) {
                c3674aM16145a = m16123a(cellLocation);
            }
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d && c3674aM16145a != null) {
                C3719g.m16373h().mo16313a("main process: old cell api = " + m16138f(c3674aM16145a));
            }
        }
        return c3674aM16145a;
    }

    /* JADX INFO: renamed from: b */
    private static int m16127b(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i10 = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    String strGroup = matcher.group(1);
                    if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                        C3719g.m16373h().mo16313a(" pasrse mnrtac = " + strGroup);
                    }
                    try {
                        i10 = Integer.parseInt(strGroup);
                    } catch (Throwable th2) {
                        if (InterfaceC3713a.f17469c) {
                            th2.printStackTrace();
                        }
                    }
                }
            }
            return i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m16153b() {
        TelephonyManager telephonyManager;
        if (this.f17442y) {
            try {
                d dVar = this.f17437s;
                if (dVar != null && (telephonyManager = this.f17429k) != null) {
                    telephonyManager.listen(dVar, 0);
                }
                this.f17437s = null;
                this.f17429k = null;
                this.f17430l = null;
                this.f17431m = null;
                List<C3674a> list = this.f17435q;
                if (list != null) {
                    list.clear();
                    this.f17435q = null;
                }
                if (this.f17428j) {
                    m16143h();
                }
            } catch (Exception e10) {
                if (InterfaceC3713a.f17469c) {
                    e10.printStackTrace();
                }
            }
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("cell manager stop ...");
            }
            this.f17442y = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m16154b(int i10) {
        this.f17423e = i10;
    }

    /* JADX INFO: renamed from: b */
    public void m16155b(boolean z10) {
        this.f17428j = z10;
    }

    /* JADX INFO: renamed from: a */
    private int m16120a(String str) {
        if (str == null || !str.contains("cl_s2")) {
            return -1;
        }
        try {
            Matcher matcher = Pattern.compile("cl_s2=[0-9]{1,}").matcher(str);
            if (!matcher.find()) {
                return -1;
            }
            String strGroup = matcher.group();
            return Integer.parseInt(strGroup.substring(strGroup.indexOf("cl_s2=") + 6, strGroup.length()));
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3675a m16121a() {
        return e.f17450a;
    }

    /* JADX INFO: renamed from: a */
    private static int m16119a(CellIdentityNr cellIdentityNr) {
        try {
            int iM16221a = C3714b.m16221a(cellIdentityNr, "getHwTac");
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a(" get hw tac = " + iM16221a);
            }
            return iM16221a;
        } catch (Throwable th2) {
            if (!InterfaceC3713a.f17469c || !InterfaceC3713a.f17470d) {
                return -1;
            }
            C3719g.m16373h().mo16313a(" get hw tac exception !" + th2);
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    private C3674a m16123a(CellLocation cellLocation) {
        return m16124a(cellLocation, false);
    }

    /* JADX INFO: renamed from: a */
    private C3674a m16124a(CellLocation cellLocation, boolean z10) {
        if (cellLocation == null || this.f17429k == null) {
            return null;
        }
        if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
            C3719g.m16373h().mo16313a("set cell info..");
        }
        C3674a c3674a = new C3674a();
        c3674a.f17406m = 1;
        if (z10) {
            c3674a.f17410q = true;
        }
        c3674a.f17400g = System.currentTimeMillis();
        try {
            String networkOperator = this.f17429k.getNetworkOperator();
            if (networkOperator != null && networkOperator.length() > 0) {
                if (networkOperator.length() >= 3) {
                    int iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue();
                    if (iIntValue < 0) {
                        iIntValue = this.f17433o.f17396c;
                    }
                    c3674a.f17396c = iIntValue;
                }
                String strSubstring = networkOperator.substring(3);
                char[] charArray = strSubstring.toCharArray();
                int i10 = 0;
                while (i10 < charArray.length && Character.isDigit(charArray[i10])) {
                    i10++;
                }
                int iIntValue2 = Integer.valueOf(strSubstring.substring(0, i10)).intValue();
                if (iIntValue2 < 0) {
                    iIntValue2 = this.f17433o.f17397d;
                }
                c3674a.f17397d = iIntValue2;
            }
            this.f17422a = this.f17429k.getSimState();
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("sim state:" + this.f17422a);
            }
        } catch (Exception e10) {
            if (InterfaceC3713a.f17469c) {
                e10.printStackTrace();
            }
            f17411b = 1;
        }
        if (cellLocation instanceof GsmCellLocation) {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            c3674a.f17394a = gsmCellLocation.getLac();
            c3674a.f17395b = gsmCellLocation.getCid();
            c3674a.f17402i = 'g';
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("bslocation mNetworkType = 'g'");
            }
        } else if (cellLocation instanceof CdmaCellLocation) {
            c3674a.f17402i = 'c';
            boolean z11 = InterfaceC3713a.f17469c;
            if (z11 && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("bslocation mNetworkType = 'c'");
            }
            if (f17412w == null) {
                try {
                    f17412w = Class.forName("android.telephony.cdma.CdmaCellLocation");
                } catch (Exception unused) {
                    f17412w = null;
                    return c3674a;
                }
            }
            Class<?> cls = f17412w;
            if (cls != null && cls.isInstance(cellLocation)) {
                try {
                    int systemId = ((CdmaCellLocation) cellLocation).getSystemId();
                    if (systemId < 0) {
                        systemId = this.f17433o.f17397d;
                    }
                    c3674a.f17397d = systemId;
                    c3674a.f17395b = ((CdmaCellLocation) cellLocation).getBaseStationId();
                    c3674a.f17394a = ((CdmaCellLocation) cellLocation).getNetworkId();
                    int baseStationLatitude = ((CdmaCellLocation) cellLocation).getBaseStationLatitude();
                    if (z11 && InterfaceC3713a.f17470d) {
                        C3719g.m16373h().mo16313a("bslocation lat " + (((double) baseStationLatitude) / 14400.0d));
                    }
                    if (baseStationLatitude < Integer.MAX_VALUE) {
                        c3674a.f17398e = baseStationLatitude;
                    }
                    int baseStationLongitude = ((CdmaCellLocation) cellLocation).getBaseStationLongitude();
                    if (z11 && InterfaceC3713a.f17470d) {
                        C3719g.m16373h().mo16313a("bslocation lon" + (((double) baseStationLongitude) / 14400.0d));
                    }
                    if (baseStationLongitude < Integer.MAX_VALUE) {
                        c3674a.f17399f = baseStationLongitude;
                    }
                } catch (Exception e11) {
                    if (InterfaceC3713a.f17469c) {
                        e11.printStackTrace();
                    }
                    f17411b = 3;
                    return c3674a;
                }
            }
        }
        m16142g(c3674a);
        return c3674a;
    }

    /* JADX INFO: renamed from: a */
    public C3674a m16145a(C3674a c3674a, TelephonyManager telephonyManager) {
        try {
            this.f17422a = telephonyManager.getSimState();
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo == null || allCellInfo.size() <= 0) {
                if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                    C3719g.m16373h().mo16313a("getAllCellInfo=null");
                }
                return null;
            }
            C3674a c3674a2 = null;
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo.isRegistered()) {
                    boolean z10 = c3674a2 != null;
                    C3674a c3674aM16122a = m16122a(cellInfo, c3674a, telephonyManager);
                    if (c3674aM16122a != null) {
                        if (c3674aM16122a.m16115b()) {
                            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                                C3719g.m16373h().mo16313a(" cell res.isValid() = " + m16138f(c3674aM16122a));
                            }
                            if (z10 && c3674a2 != null) {
                                c3674a2.f17407n = m16135e(c3674aM16122a);
                                c3674a2.f17408o = m16138f(c3674aM16122a);
                            }
                        } else {
                            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                                C3719g.m16373h().mo16313a("res.isValid()");
                            }
                            c3674aM16122a = null;
                        }
                        if (c3674a2 == null) {
                            c3674a2 = c3674aM16122a;
                        }
                    }
                }
            }
            return c3674a2;
        } catch (Throwable th2) {
            if (InterfaceC3713a.f17469c) {
                th2.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m16146a(C3674a c3674a) {
        try {
            String strM16131d = m16131d(c3674a);
            if (strM16131d == null || "".equals(strM16131d)) {
                return strM16131d;
            }
            "&nc=".equals(strM16131d);
            return strM16131d;
        } catch (Throwable th2) {
            th2.printStackTrace();
            if ("&nc=".equals("")) {
                return null;
            }
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16147a(int i10) {
        this.f17425g.set(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m16148a(Context context) {
        d dVar;
        if (this.f17442y) {
            return;
        }
        this.f17441x = context;
        this.f17429k = (TelephonyManager) context.getSystemService("phone");
        this.f17435q = new LinkedList();
        if (Looper.myLooper() != null) {
            this.f17437s = new d();
        }
        if (this.f17418F == null) {
            this.f17418F = new Handler(Looper.getMainLooper());
        }
        if (this.f17428j) {
            m16141g();
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= this.f17423e) {
            if (this.f17436r == null) {
                this.f17436r = this.f17441x.getMainExecutor();
            }
            this.f17443z = C3714b.m16223a("android.telephony.TelephonyManager$CellInfoCallback");
            if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("isCellinfoCallbackExist = " + this.f17443z);
            }
        }
        TelephonyManager telephonyManager = this.f17429k;
        if (telephonyManager == null || (dVar = this.f17437s) == null) {
            return;
        }
        if (i10 < this.f17423e || !this.f17443z) {
            try {
                telephonyManager.listen(dVar, 1280);
            } catch (Exception unused) {
            }
        }
        if (InterfaceC3713a.f17469c && InterfaceC3713a.f17470d) {
            C3719g.m16373h().mo16313a("cell manager start...");
        }
        this.f17442y = true;
    }

    /* JADX INFO: renamed from: a */
    public void m16149a(boolean z10) {
        this.f17427i = z10;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX INFO: renamed from: a */
    public boolean m16150a(C3674a c3674a, C3674a c3674a2) {
        boolean z10;
        if (c3674a == null && c3674a2 == null) {
            return false;
        }
        if (c3674a != null && c3674a2 != null) {
            float fAbs = Math.abs(c3674a.f17401h - c3674a2.f17401h);
            int i10 = c3674a.f17401h;
            if (i10 == 0) {
                i10 = -1;
            }
            float f10 = fAbs / i10;
            boolean z11 = InterfaceC3713a.f17469c;
            if (z11 && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("cl-cache, str, old:" + c3674a.f17401h + " new:" + c3674a2.f17401h);
                C3717e c3717eM16373h = C3719g.m16373h();
                StringBuilder sb2 = new StringBuilder("cl-cache, str, diffRate:");
                sb2.append(f10);
                c3717eM16373h.mo16313a(sb2.toString());
            }
            String str = c3674a.f17407n;
            if (str == null || c3674a2.f17407n == null) {
                z10 = false;
            } else {
                int iM16120a = m16120a(str);
                if (Math.abs(Math.abs(iM16120a - m16120a(c3674a2.f17407n)) / (iM16120a != 0 ? iM16120a : -1)) > this.f17426h) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z11 && InterfaceC3713a.f17470d) {
                C3719g.m16373h().mo16313a("cl-cache, isStrengthChange2:" + z10);
            }
            if (f10 <= this.f17426h && !z10) {
                return false;
            }
        }
        return true;
    }
}
