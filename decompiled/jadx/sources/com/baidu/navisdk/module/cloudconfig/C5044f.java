package com.baidu.navisdk.module.cloudconfig;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.cloudconfig.config.C5035a;
import com.baidu.navisdk.module.cloudconfig.config.C5036b;
import com.baidu.navisdk.module.cloudconfig.config.C5037c;
import com.baidu.navisdk.module.cloudconfig.config.C5038d;
import com.baidu.navisdk.module.cloudconfig.config.jarvis.C5041c;
import com.baidu.navisdk.module.voice.C5382a;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7290t;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.platform.comapi.UIMsg;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5044f {

    /* JADX INFO: renamed from: r0 */
    private static volatile C5044f f24088r0;

    /* JADX INFO: renamed from: B */
    public c f24090B;

    /* JADX INFO: renamed from: E */
    public a1 f24093E;

    /* JADX INFO: renamed from: U */
    public final g1 f24109U;

    /* JADX INFO: renamed from: V */
    public final r1 f24110V;

    /* JADX INFO: renamed from: W */
    public final g f24111W;

    /* JADX INFO: renamed from: X */
    public final s1 f24112X;

    /* JADX INFO: renamed from: Y */
    public final j1 f24113Y;

    /* JADX INFO: renamed from: Z */
    public final h f24114Z;

    /* JADX INFO: renamed from: a0 */
    public final e1 f24116a0;

    /* JADX INFO: renamed from: b */
    public z0 f24117b;

    /* JADX INFO: renamed from: b0 */
    public final v0 f24118b0;

    /* JADX INFO: renamed from: c */
    public l f24119c;

    /* JADX INFO: renamed from: c0 */
    public final t0 f24120c0;

    /* JADX INFO: renamed from: d0 */
    public final h0 f24122d0;

    /* JADX INFO: renamed from: e0 */
    public final j0 f24124e0;

    /* JADX INFO: renamed from: f0 */
    public final u0 f24126f0;

    /* JADX INFO: renamed from: g0 */
    public C5035a f24128g0;

    /* JADX INFO: renamed from: h0 */
    public final d1 f24130h0;

    /* JADX INFO: renamed from: i0 */
    public final h1 f24132i0;

    /* JADX INFO: renamed from: j */
    public x f24133j;

    /* JADX INFO: renamed from: j0 */
    public final b1 f24134j0;

    /* JADX INFO: renamed from: k */
    private f0 f24135k;

    /* JADX INFO: renamed from: k0 */
    public final c1 f24136k0;

    /* JADX INFO: renamed from: l0 */
    public final HashMap<Integer, y> f24138l0;

    /* JADX INFO: renamed from: m0 */
    public final m1 f24140m0;

    /* JADX INFO: renamed from: n0 */
    public final k0 f24142n0;

    /* JADX INFO: renamed from: o0 */
    public C5041c f24144o0;

    /* JADX INFO: renamed from: p */
    public final w f24145p;

    /* JADX INFO: renamed from: p0 */
    public final C5038d f24146p0;

    /* JADX INFO: renamed from: q */
    public final i0 f24147q;

    /* JADX INFO: renamed from: q0 */
    public final y0 f24148q0;

    /* JADX INFO: renamed from: s */
    public final k1 f24150s;

    /* JADX INFO: renamed from: t */
    private C5382a f24151t;

    /* JADX INFO: renamed from: w */
    public final n1 f24154w;

    /* JADX INFO: renamed from: a */
    public g0 f24115a = null;

    /* JADX INFO: renamed from: d */
    public e f24121d = null;

    /* JADX INFO: renamed from: e */
    public t1 f24123e = null;

    /* JADX INFO: renamed from: f */
    public r f24125f = null;

    /* JADX INFO: renamed from: g */
    public p f24127g = null;

    /* JADX INFO: renamed from: h */
    public d f24129h = null;

    /* JADX INFO: renamed from: i */
    public e0 f24131i = new e0();

    /* JADX INFO: renamed from: l */
    public s0 f24137l = null;

    /* JADX INFO: renamed from: m */
    public s0 f24139m = null;

    /* JADX INFO: renamed from: n */
    public s0 f24141n = null;

    /* JADX INFO: renamed from: o */
    public boolean f24143o = false;

    /* JADX INFO: renamed from: r */
    public final p0 f24149r = new p0();

    /* JADX INFO: renamed from: u */
    public b0 f24152u = new b0();

    /* JADX INFO: renamed from: v */
    public C5034c f24153v = new C5034c();

    /* JADX INFO: renamed from: x */
    public f f24155x = new f();

    /* JADX INFO: renamed from: y */
    public v f24156y = new v();

    /* JADX INFO: renamed from: z */
    public q0 f24157z = new q0();

    /* JADX INFO: renamed from: A */
    public w0 f24089A = new w0();

    /* JADX INFO: renamed from: C */
    public final m0 f24091C = new m0();

    /* JADX INFO: renamed from: D */
    public final n0 f24092D = new n0();

    /* JADX INFO: renamed from: F */
    public final u f24094F = new u();

    /* JADX INFO: renamed from: G */
    public final n f24095G = new n();

    /* JADX INFO: renamed from: H */
    public final z f24096H = new z();

    /* JADX INFO: renamed from: I */
    public final q1 f24097I = new q1();

    /* JADX INFO: renamed from: J */
    public final k f24098J = new k();

    /* JADX INFO: renamed from: K */
    public final q f24099K = new q();

    /* JADX INFO: renamed from: L */
    public final x0 f24100L = new x0();

    /* JADX INFO: renamed from: M */
    public final o0 f24101M = new o0();

    /* JADX INFO: renamed from: N */
    public final a f24102N = new a();

    /* JADX INFO: renamed from: O */
    public final l0 f24103O = new l0();

    /* JADX INFO: renamed from: P */
    public final u1 f24104P = new u1();

    /* JADX INFO: renamed from: Q */
    public final C5036b f24105Q = new C5036b();

    /* JADX INFO: renamed from: R */
    public final C5037c f24106R = new C5037c();

    /* JADX INFO: renamed from: S */
    public final HashMap<Integer, p1> f24107S = new HashMap<>();

    /* JADX INFO: renamed from: T */
    public final r0 f24108T = new r0();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final HashMap<String, b> f24158a = new HashMap<>();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$a1 */
    public static class a1 {

        /* JADX INFO: renamed from: a */
        public boolean f24162a = false;

        /* JADX INFO: renamed from: b */
        public String f24163b = "路线互助";

        /* JADX INFO: renamed from: c */
        public String f24164c = "";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public String f24165a;

        /* JADX INFO: renamed from: b */
        public String f24166b;

        /* JADX INFO: renamed from: c */
        public String f24167c;

        /* JADX INFO: renamed from: a */
        public boolean m23199a() {
            return (TextUtils.isEmpty(this.f24166b) || TextUtils.isEmpty(this.f24167c)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$b0 */
    public static class b0 extends C5034c {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String[] f24170a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$c0 */
    public static class c0 {
        /* JADX INFO: renamed from: a */
        public void m23203a(String str, String str2) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private int f24175a;

        /* JADX INFO: renamed from: b */
        private int f24176b;

        /* JADX INFO: renamed from: c */
        private int f24177c;

        /* JADX INFO: renamed from: d */
        private int f24178d;

        /* JADX INFO: renamed from: e */
        private int f24179e;

        /* JADX INFO: renamed from: f */
        private int f24180f;

        /* JADX INFO: renamed from: g */
        private int f24181g;

        /* JADX INFO: renamed from: h */
        private int f24182h;

        /* JADX INFO: renamed from: i */
        private int f24183i;

        /* JADX INFO: renamed from: j */
        private int f24184j;

        /* JADX INFO: renamed from: a */
        public void m23211a(int i10) {
            this.f24176b = i10;
        }

        /* JADX INFO: renamed from: b */
        public void m23212b(int i10) {
            this.f24177c = i10;
        }

        /* JADX INFO: renamed from: c */
        public void m23213c(int i10) {
            this.f24178d = i10;
        }

        /* JADX INFO: renamed from: d */
        public void m23214d(int i10) {
            this.f24181g = i10;
        }

        /* JADX INFO: renamed from: e */
        public void m23215e(int i10) {
            this.f24182h = i10;
        }

        /* JADX INFO: renamed from: f */
        public void m23216f(int i10) {
            this.f24183i = i10;
        }

        /* JADX INFO: renamed from: g */
        public void m23217g(int i10) {
            this.f24184j = i10;
        }

        /* JADX INFO: renamed from: h */
        public void m23218h(int i10) {
            this.f24175a = i10;
        }

        /* JADX INFO: renamed from: i */
        public void m23219i(int i10) {
            this.f24179e = i10;
        }

        /* JADX INFO: renamed from: j */
        public void m23220j(int i10) {
            this.f24180f = i10;
        }

        public String toString() {
            return "BNRRLocationRefreshConfig{time=" + this.f24175a + ", distance=" + this.f24176b + ", gps2gps_0=" + this.f24177c + ", gps2gps_1=" + this.f24178d + ", wifi2gps_0=" + this.f24179e + ", wifi2gps_1=" + this.f24180f + ", station2gps_0=" + this.f24181g + ", station2gps_1=" + this.f24182h + ", station2wifi_0=" + this.f24183i + ", station2wifi_1=" + this.f24184j + '}';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$d0 */
    public static class d0 {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$d1 */
    public static class d1 {

        /* JADX INFO: renamed from: b */
        public static final String[] f24185b = {"car", "neweng", "moto", "truck"};

        /* JADX INFO: renamed from: a */
        private HashMap<String, ArrayList<a>> f24186a;

        /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$d1$a */
        public static class a {
            public a(String str, String str2, String str3, String str4) {
            }
        }

        /* JADX INFO: renamed from: a */
        public void m23221a(String str, ArrayList<a> arrayList) {
            if (this.f24186a == null) {
                this.f24186a = new HashMap<>();
            }
            this.f24186a.put(str, arrayList);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public boolean f24187a;

        /* JADX INFO: renamed from: b */
        public int[] f24188b;

        /* JADX INFO: renamed from: c */
        public int[] f24189c;

        public e(int i10, JSONArray jSONArray, JSONArray jSONArray2) throws Exception {
            this.f24187a = true;
            this.f24188b = null;
            this.f24189c = null;
            if (C4820j.m21708c()) {
                this.f24187a = false;
            } else {
                this.f24187a = i10 == 1;
            }
            this.f24188b = m23222a(jSONArray);
            this.f24189c = m23222a(jSONArray2);
        }

        /* JADX INFO: renamed from: a */
        private int[] m23222a(JSONArray jSONArray) throws Exception {
            int[] iArr = new int[3];
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            if (jSONArray != null) {
                for (int i10 = 0; i10 < 3; i10++) {
                    try {
                        iArr[i10] = (int) (jSONArray.getDouble(i10) * 255.0d);
                    } catch (Exception e10) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.printException("BrightnessConfig", e10);
                        }
                        throw e10;
                    }
                }
            }
            return iArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$e0 */
    public static class e0 {

        /* JADX INFO: renamed from: a */
        public int f24190a;

        /* JADX INFO: renamed from: b */
        public int f24191b;

        /* JADX INFO: renamed from: c */
        public int f24192c;

        /* JADX INFO: renamed from: d */
        public int f24193d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public int f24196a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$f0 */
    public static class f0 {

        /* JADX INFO: renamed from: a */
        a f24197a;

        /* JADX INFO: renamed from: b */
        HashMap<String, a> f24198b;

        /* JADX INFO: renamed from: c */
        double f24199c;

        /* JADX INFO: renamed from: d */
        boolean f24200d;

        /* JADX INFO: renamed from: e */
        boolean f24201e;

        /* JADX INFO: renamed from: f */
        boolean f24202f;

        /* JADX INFO: renamed from: g */
        boolean f24203g;

        /* JADX INFO: renamed from: h */
        boolean f24204h;

        /* JADX INFO: renamed from: i */
        String f24205i;

        /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$f0$a */
        public static class a {
        }

        /* JADX INFO: renamed from: a */
        public void m23226a(String str, a aVar) {
            if (this.f24198b == null) {
                this.f24198b = new HashMap<>();
            }
            this.f24198b.put(str, aVar);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$f1 */
    public static class f1 {

        /* JADX INFO: renamed from: a */
        public static boolean f24206a = true;

        /* JADX INFO: renamed from: b */
        public static String f24207b;

        /* JADX INFO: renamed from: c */
        public static String f24208c;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$g */
    public static class g {

        /* JADX INFO: renamed from: a */
        public Map<String, String> f24209a = new HashMap();

        /* JADX INFO: renamed from: b */
        public boolean f24210b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$g0 */
    public static class g0 {

        /* JADX INFO: renamed from: a */
        private boolean f24211a;

        /* JADX INFO: renamed from: b */
        private int[] f24212b;

        /* JADX INFO: renamed from: c */
        private int f24213c;

        /* JADX INFO: renamed from: d */
        private int f24214d;

        public g0(boolean z10, int[] iArr, int i10, int i11) {
            this.f24212b = iArr;
            this.f24211a = z10;
            this.f24213c = i10;
            this.f24214d = i11;
        }

        /* JADX INFO: renamed from: a */
        public int m23227a() {
            return this.f24213c;
        }

        /* JADX INFO: renamed from: b */
        public int m23228b() {
            return this.f24214d;
        }

        /* JADX INFO: renamed from: c */
        public int[] m23229c() {
            return this.f24212b;
        }

        /* JADX INFO: renamed from: d */
        public boolean m23230d() {
            return this.f24211a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$g1 */
    public static class g1 {

        /* JADX INFO: renamed from: a */
        public int f24215a = BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE;

        /* JADX INFO: renamed from: b */
        public int f24216b = 180;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$h0 */
    public static class h0 {

        /* JADX INFO: renamed from: a */
        public int f24221a = 30;

        /* JADX INFO: renamed from: b */
        public int f24222b = 10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$i */
    public static class i {
        public i(String str, String str2, int i10, String str3) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$i0 */
    public static class i0 {

        /* JADX INFO: renamed from: a */
        public boolean f24225a = false;

        /* JADX INFO: renamed from: b */
        public String f24226b = "29";

        /* JADX INFO: renamed from: c */
        public boolean f24227c = false;

        /* JADX INFO: renamed from: d */
        public String f24228d = "29";

        /* JADX INFO: renamed from: e */
        public boolean f24229e = true;

        /* JADX INFO: renamed from: f */
        public boolean f24230f = true;

        /* JADX INFO: renamed from: g */
        public boolean f24231g = true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$j */
    public static class j {

        /* JADX INFO: renamed from: a */
        public boolean f24233a;

        /* JADX INFO: renamed from: b */
        public String f24234b;

        /* JADX INFO: renamed from: c */
        public String f24235c;

        /* JADX INFO: renamed from: a */
        public void m23239a(boolean z10, String str, String str2) {
            this.f24233a = z10;
            this.f24234b = str;
            this.f24235c = str2;
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ChallengeModeH5Item", "update:" + this);
            }
        }

        public String toString() {
            return "{\"enable\":" + this.f24233a + ",\"url\":\"" + this.f24234b + "\",\"debugUrl\":\"" + this.f24235c + "\"}";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$j0 */
    public static class j0 {

        /* JADX INFO: renamed from: a */
        public boolean f24236a = true;

        /* JADX INFO: renamed from: b */
        public double f24237b = 24.0d;

        public String toString() {
            return "NaviBlueToothConfig{isShow=" + this.f24236a + ", showTimeInterval=" + this.f24237b + '}';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$j1 */
    public static class j1 {

        /* JADX INFO: renamed from: a */
        public Map<String, a0> f24238a = new HashMap();

        /* JADX INFO: renamed from: b */
        public Map<String, i1> f24239b = new HashMap();

        /* JADX INFO: renamed from: c */
        public boolean f24240c;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$k */
    public static class k {

        /* JADX INFO: renamed from: a */
        public String f24241a;

        /* JADX INFO: renamed from: b */
        public Map<String, List<String>> f24242b;

        /* JADX INFO: renamed from: c */
        public Map<Pair<Integer, Integer>, Integer> f24243c;

        /* JADX INFO: renamed from: d */
        public int f24244d;

        /* JADX INFO: renamed from: e */
        List<s> f24245e = new CopyOnWriteArrayList();

        public k() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f24243c = linkedHashMap;
            linkedHashMap.put(new Pair(1, 3), 2);
            this.f24243c.put(new Pair<>(4, 20), 6);
            this.f24243c.put(new Pair<>(21, 49), 5);
            this.f24243c.put(new Pair<>(50, 999999), 4);
            this.f24242b = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add("哪个车道");
            arrayList.add("严不严重");
            arrayList.add("拍一张看看");
            arrayList.add("交警在处理吗");
            arrayList.add("堵了多长了");
            arrayList.add("还要堵多久");
            arrayList.add("谁知道最新情况");
            arrayList.add("为什么堵住了");
            arrayList.add("封路了吗");
            arrayList.add("施工多久");
            arrayList.add("还能走吗");
            this.f24242b.put("求助", arrayList);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("车流量大");
            arrayList2.add("发生事故");
            arrayList2.add("马上通了");
            arrayList2.add("左侧车道");
            arrayList2.add("中间车道");
            arrayList2.add("右侧车道");
            arrayList2.add("不可通行");
            arrayList2.add("交通管制");
            arrayList2.add("道路施工");
            arrayList2.add("剐蹭了");
            arrayList2.add("追尾了");
            arrayList2.add("封路了");
            this.f24242b.put("说说", arrayList2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$k0 */
    public static class k0 {

        /* JADX INFO: renamed from: a */
        public String f24246a;

        /* JADX INFO: renamed from: b */
        public String f24247b;

        /* JADX INFO: renamed from: c */
        public String f24248c;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$k1 */
    public static class k1 {

        /* JADX INFO: renamed from: a */
        public String f24249a;

        /* JADX INFO: renamed from: b */
        public int f24250b;

        /* JADX INFO: renamed from: c */
        public int f24251c;

        /* JADX INFO: renamed from: d */
        public boolean f24252d = true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$l */
    public static class l {

        /* JADX INFO: renamed from: T */
        public boolean f24272T;

        /* JADX INFO: renamed from: W */
        public int f24275W;

        /* JADX INFO: renamed from: a */
        public String f24279a;

        /* JADX INFO: renamed from: b0 */
        public int f24282b0;

        /* JADX INFO: renamed from: d */
        public int f24285d;

        /* JADX INFO: renamed from: e */
        public int f24287e;

        /* JADX INFO: renamed from: e0 */
        public boolean f24288e0;

        /* JADX INFO: renamed from: f */
        public boolean f24289f;

        /* JADX INFO: renamed from: f0 */
        public boolean f24290f0;

        /* JADX INFO: renamed from: g */
        public boolean f24291g;

        /* JADX INFO: renamed from: h */
        public boolean f24293h;

        /* JADX INFO: renamed from: h0 */
        public String f24294h0;

        /* JADX INFO: renamed from: j */
        public boolean f24297j;

        /* JADX INFO: renamed from: j0 */
        public boolean f24298j0;

        /* JADX INFO: renamed from: m */
        public String f24303m;

        /* JADX INFO: renamed from: n */
        public String f24305n;

        /* JADX INFO: renamed from: o */
        public String f24307o;

        /* JADX INFO: renamed from: o0 */
        public boolean f24308o0;

        /* JADX INFO: renamed from: p */
        public String f24309p;

        /* JADX INFO: renamed from: p0 */
        public boolean f24310p0;

        /* JADX INFO: renamed from: q */
        public boolean f24311q;

        /* JADX INFO: renamed from: r */
        public String f24313r;

        /* JADX INFO: renamed from: s */
        public String f24315s;

        /* JADX INFO: renamed from: s0 */
        public boolean f24316s0;

        /* JADX INFO: renamed from: t */
        public String f24317t;

        /* JADX INFO: renamed from: u */
        public String f24319u;

        /* JADX INFO: renamed from: w */
        public int f24323w;

        /* JADX INFO: renamed from: z */
        public boolean f24326z;

        /* JADX INFO: renamed from: b */
        public boolean f24281b = false;

        /* JADX INFO: renamed from: c */
        public boolean f24283c = false;

        /* JADX INFO: renamed from: i */
        public boolean f24295i = true;

        /* JADX INFO: renamed from: k */
        public String f24299k = null;

        /* JADX INFO: renamed from: l */
        public boolean f24301l = true;

        /* JADX INFO: renamed from: v */
        public int f24321v = 0;

        /* JADX INFO: renamed from: x */
        public boolean f24324x = false;

        /* JADX INFO: renamed from: y */
        public int f24325y = -1;

        /* JADX INFO: renamed from: A */
        public boolean f24253A = false;

        /* JADX INFO: renamed from: B */
        public boolean f24254B = false;

        /* JADX INFO: renamed from: C */
        public boolean f24255C = false;

        /* JADX INFO: renamed from: D */
        public boolean f24256D = true;

        /* JADX INFO: renamed from: E */
        public double f24257E = 0.8d;

        /* JADX INFO: renamed from: F */
        public int f24258F = 3000;

        /* JADX INFO: renamed from: G */
        public int f24259G = 6;

        /* JADX INFO: renamed from: H */
        public boolean f24260H = true;

        /* JADX INFO: renamed from: I */
        public String f24261I = null;

        /* JADX INFO: renamed from: J */
        public boolean f24262J = false;

        /* JADX INFO: renamed from: K */
        public boolean f24263K = false;

        /* JADX INFO: renamed from: L */
        public boolean f24264L = true;

        /* JADX INFO: renamed from: M */
        public boolean f24265M = true;

        /* JADX INFO: renamed from: N */
        public int f24266N = 1;

        /* JADX INFO: renamed from: O */
        public boolean f24267O = false;

        /* JADX INFO: renamed from: P */
        public boolean f24268P = false;

        /* JADX INFO: renamed from: Q */
        public boolean f24269Q = false;

        /* JADX INFO: renamed from: R */
        public boolean f24270R = true;

        /* JADX INFO: renamed from: S */
        public boolean f24271S = true;

        /* JADX INFO: renamed from: U */
        public String f24273U = null;

        /* JADX INFO: renamed from: V */
        public int f24274V = -1;

        /* JADX INFO: renamed from: X */
        public int f24276X = 0;

        /* JADX INFO: renamed from: Y */
        public int f24277Y = 0;

        /* JADX INFO: renamed from: Z */
        public int f24278Z = 0;

        /* JADX INFO: renamed from: a0 */
        public int f24280a0 = 0;

        /* JADX INFO: renamed from: c0 */
        public JSONObject f24284c0 = null;

        /* JADX INFO: renamed from: d0 */
        public String f24286d0 = null;

        /* JADX INFO: renamed from: g0 */
        public boolean f24292g0 = false;

        /* JADX INFO: renamed from: i0 */
        public boolean f24296i0 = false;

        /* JADX INFO: renamed from: k0 */
        public boolean f24300k0 = true;

        /* JADX INFO: renamed from: l0 */
        public boolean f24302l0 = true;

        /* JADX INFO: renamed from: m0 */
        public boolean f24304m0 = false;

        /* JADX INFO: renamed from: n0 */
        public int f24306n0 = 60;

        /* JADX INFO: renamed from: q0 */
        public int f24312q0 = UMErrorCode.E_UM_BE_NOT_MAINPROCESS;

        /* JADX INFO: renamed from: r0 */
        public boolean f24314r0 = false;

        /* JADX INFO: renamed from: t0 */
        public int f24318t0 = 20;

        /* JADX INFO: renamed from: u0 */
        public int f24320u0 = -1;

        /* JADX INFO: renamed from: v0 */
        public int f24322v0 = 15;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$l0 */
    public static class l0 {

        /* JADX INFO: renamed from: a */
        public boolean f24327a = false;

        /* JADX INFO: renamed from: b */
        public boolean f24328b = false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$l1 */
    public static class l1 {

        /* JADX INFO: renamed from: a */
        public static int f24329a = 50;

        /* JADX INFO: renamed from: b */
        public static String f24330b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$m */
    public static class m {

        /* JADX INFO: renamed from: a */
        public static String f24331a = "";

        /* JADX INFO: renamed from: b */
        public static String f24332b = "";

        /* JADX INFO: renamed from: c */
        public static String f24333c = "";

        /* JADX INFO: renamed from: d */
        public static boolean f24334d = true;

        /* JADX INFO: renamed from: e */
        public static boolean f24335e = true;

        /* JADX INFO: renamed from: f */
        public static String f24336f = C7326b.m38528d().m38534b("commuteResultH5Page");
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$m0 */
    public static class m0 {

        /* JADX INFO: renamed from: a */
        public boolean f24337a;

        /* JADX INFO: renamed from: b */
        public String f24338b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$m1 */
    public static class m1 {

        /* JADX INFO: renamed from: a */
        public String f24339a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$n */
    public static class n {

        /* JADX INFO: renamed from: a */
        public String f24340a;

        /* JADX INFO: renamed from: b */
        public String f24341b;

        /* JADX INFO: renamed from: c */
        public String f24342c;

        /* JADX INFO: renamed from: d */
        public String f24343d;

        /* JADX INFO: renamed from: e */
        public String f24344e;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$n0 */
    public static class n0 {

        /* JADX INFO: renamed from: a */
        public int f24345a;

        /* JADX INFO: renamed from: b */
        public int f24346b;

        /* JADX INFO: renamed from: c */
        public String f24347c;

        /* JADX INFO: renamed from: d */
        public String f24348d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$n1 */
    public static class n1 {

        /* JADX INFO: renamed from: h */
        public boolean f24356h;

        /* JADX INFO: renamed from: i */
        public String f24357i;

        /* JADX INFO: renamed from: j */
        public boolean f24358j;

        /* JADX INFO: renamed from: a */
        public final ArrayList<i> f24349a = new ArrayList<>();

        /* JADX INFO: renamed from: b */
        public final j f24350b = new j();

        /* JADX INFO: renamed from: c */
        public final j f24351c = new j();

        /* JADX INFO: renamed from: d */
        public final j f24352d = new j();

        /* JADX INFO: renamed from: e */
        public final j f24353e = new j();

        /* JADX INFO: renamed from: f */
        public final c0 f24354f = new c0();

        /* JADX INFO: renamed from: g */
        public final c0 f24355g = new c0();

        /* JADX INFO: renamed from: k */
        public boolean f24359k = false;

        /* JADX INFO: renamed from: l */
        public String f24360l = "";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$o */
    public static class o {

        /* JADX INFO: renamed from: a */
        public String f24361a;

        /* JADX INFO: renamed from: b */
        public String f24362b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$o0 */
    public static class o0 {

        /* JADX INFO: renamed from: a */
        public int f24363a;

        /* JADX INFO: renamed from: b */
        public int f24364b;

        /* JADX INFO: renamed from: c */
        public String f24365c;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$o1 */
    public static class o1 {

        /* JADX INFO: renamed from: a */
        public String f24366a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$p */
    public static class p {
        /* JADX INFO: renamed from: a */
        public void m23240a(boolean z10) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$p0 */
    public static class p0 {

        /* JADX INFO: renamed from: a */
        public boolean f24367a = true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$p1 */
    public static class p1 {

        /* JADX INFO: renamed from: a */
        public List<o1> f24368a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$q */
    public static class q {

        /* JADX INFO: renamed from: a */
        public final HashMap<String, String> f24369a = new HashMap<>();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$q0 */
    public static class q0 {

        /* JADX INFO: renamed from: a */
        public boolean f24370a = true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$q1 */
    public static class q1 {

        /* JADX INFO: renamed from: a */
        public String f24371a;

        /* JADX INFO: renamed from: b */
        public Map<String, List<String>> f24372b;

        /* JADX INFO: renamed from: c */
        public Map<Pair<Integer, Integer>, Integer> f24373c;

        /* JADX INFO: renamed from: d */
        public int f24374d = 60;

        /* JADX INFO: renamed from: e */
        List<s> f24375e = new CopyOnWriteArrayList();

        public q1() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f24373c = linkedHashMap;
            linkedHashMap.put(new Pair(1, 3), 2);
            this.f24373c.put(new Pair<>(4, 20), 6);
            this.f24373c.put(new Pair<>(21, 49), 5);
            this.f24373c.put(new Pair<>(50, 999999), 4);
            this.f24372b = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add("哪个车道");
            arrayList.add("严不严重");
            arrayList.add("拍一张看看");
            arrayList.add("交警在处理吗");
            arrayList.add("堵了多长了");
            arrayList.add("还要堵多久");
            arrayList.add("谁知道最新情况");
            arrayList.add("为什么堵住了");
            arrayList.add("封路了吗");
            arrayList.add("施工多久");
            arrayList.add("还能走吗");
            this.f24372b.put("求助", arrayList);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("车流量大");
            arrayList2.add("发生事故");
            arrayList2.add("马上通了");
            arrayList2.add("左侧车道");
            arrayList2.add("中间车道");
            arrayList2.add("右侧车道");
            arrayList2.add("不可通行");
            arrayList2.add("交通管制");
            arrayList2.add("道路施工");
            arrayList2.add("剐蹭了");
            arrayList2.add("追尾了");
            arrayList2.add("封路了");
            this.f24372b.put("说说", arrayList2);
        }

        /* JADX INFO: renamed from: a */
        public boolean m23241a() {
            return C5032a.m23099b().m23105a("ugc_chat_enable", true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$r */
    public static class r {

        /* JADX INFO: renamed from: a */
        public boolean f24376a = false;

        /* JADX INFO: renamed from: b */
        public boolean f24377b = false;

        /* JADX INFO: renamed from: c */
        public JSONArray f24378c = null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$r0 */
    public static class r0 {

        /* JADX INFO: renamed from: c */
        public boolean f24381c;

        /* JADX INFO: renamed from: a */
        public boolean f24379a = true;

        /* JADX INFO: renamed from: b */
        public boolean f24380b = false;

        /* JADX INFO: renamed from: d */
        public String f24382d = "https://lbsnavi.cdn.bcebos.com/base/online/20220322151141/nhd_car.zip";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$r1 */
    public static class r1 {

        /* JADX INFO: renamed from: a */
        public boolean f24383a;

        /* JADX INFO: renamed from: c */
        public boolean f24385c;

        /* JADX INFO: renamed from: d */
        public boolean f24386d;

        /* JADX INFO: renamed from: f */
        public boolean f24388f;

        /* JADX INFO: renamed from: b */
        public boolean f24384b = true;

        /* JADX INFO: renamed from: e */
        public boolean f24387e = false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$s */
    public static class s {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$s0 */
    public static class s0 {

        /* JADX INFO: renamed from: a */
        public long f24389a;

        /* JADX INFO: renamed from: b */
        public JSONObject f24390b;

        /* JADX INFO: renamed from: c */
        public boolean f24391c;

        public String toString() {
            return "OperateBtnConfig{updateTime=" + this.f24389a + ", data=" + this.f24390b + ", isUpdated=" + this.f24391c + '}';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$s1 */
    public static class s1 {

        /* JADX INFO: renamed from: a */
        public int f24392a = UIMsg.MSG_MAP_PANO_DATA;

        /* JADX INFO: renamed from: b */
        public int f24393b = UIMsg.MSG_MAP_PANO_DATA;

        /* JADX INFO: renamed from: c */
        public Map<String, Integer> f24394c = new HashMap();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$t0 */
    public static class t0 {
        /* JADX INFO: renamed from: a */
        public void m23246a(boolean z10) {
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38144b("is_request_in_rr", z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$t1 */
    public static class t1 {

        /* JADX INFO: renamed from: a */
        public boolean f24397a = true;

        /* JADX INFO: renamed from: b */
        public boolean f24398b = true;

        /* JADX INFO: renamed from: c */
        public boolean f24399c = false;

        /* JADX INFO: renamed from: d */
        public int f24400d = 3;

        /* JADX INFO: renamed from: e */
        public float f24401e = 30.0f;

        /* JADX INFO: renamed from: f */
        public float f24402f = 15.0f;

        /* JADX INFO: renamed from: g */
        public float f24403g = 0.0015f;

        /* JADX INFO: renamed from: h */
        public float f24404h = 0.0015f;

        /* JADX INFO: renamed from: i */
        public String[] f24405i = null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$u */
    public static class u {

        /* JADX INFO: renamed from: a */
        public String f24406a;

        /* JADX INFO: renamed from: b */
        public ArrayList<String> f24407b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$u0 */
    public static class u0 {

        /* JADX INFO: renamed from: a */
        public int f24408a;

        /* JADX INFO: renamed from: b */
        public int f24409b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$u1 */
    public static class u1 {

        /* JADX INFO: renamed from: a */
        public boolean f24410a = true;

        /* JADX INFO: renamed from: b */
        public float f24411b = 0.8f;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$v */
    public static class v {

        /* JADX INFO: renamed from: a */
        public boolean f24412a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$v0 */
    public static class v0 {

        /* JADX INFO: renamed from: a */
        public boolean f24413a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$w */
    public static class w {

        /* JADX INFO: renamed from: c */
        public boolean f24416c;

        /* JADX INFO: renamed from: d */
        public boolean f24417d;

        /* JADX INFO: renamed from: a */
        public boolean f24414a = false;

        /* JADX INFO: renamed from: b */
        public boolean f24415b = true;

        /* JADX INFO: renamed from: e */
        public boolean f24418e = true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$w0 */
    public static class w0 {

        /* JADX INFO: renamed from: a */
        boolean f24419a = true;

        /* JADX INFO: renamed from: b */
        List<String> f24420b = new ArrayList();

        /* JADX INFO: renamed from: c */
        List<String> f24421c = new ArrayList();

        /* JADX INFO: renamed from: d */
        List<String> f24422d = new ArrayList();

        /* JADX INFO: renamed from: e */
        int f24423e = 26;

        /* JADX INFO: renamed from: f */
        int f24424f = -1;

        /* JADX INFO: renamed from: g */
        String f24425g = "10";

        /* JADX INFO: renamed from: h */
        String f24426h = "11";

        /* JADX INFO: renamed from: i */
        int f24427i = 1;

        /* JADX INFO: renamed from: b */
        private boolean m23247b() {
            String strM38288d = C7290t.m38288d();
            if (TextUtils.isEmpty(strM38288d)) {
                return false;
            }
            EnumC7268i enumC7268i = EnumC7268i.MAP;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("kpkkikkpk", "emui version = " + strM38288d);
            }
            if (strM38288d.startsWith("EmotionUI_")) {
                strM38288d = strM38288d.replace("EmotionUI_", "");
            }
            if (C4820j.m21703a(strM38288d, this.f24425g) < 0 || C4820j.m21703a(strM38288d, this.f24426h) >= 0) {
                return false;
            }
            if (!enumC7268i.m38120d()) {
                return true;
            }
            enumC7268i.m38122e("kpkkikkpk", "emui match");
            return true;
        }

        /* JADX INFO: renamed from: c */
        private boolean m23248c() {
            if (!this.f24419a) {
                EnumC7268i enumC7268i = EnumC7268i.MAP;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("kpkkikkpk", "cloud open no");
                }
                return false;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < this.f24423e) {
                EnumC7268i enumC7268i2 = EnumC7268i.MAP;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("kpkkikkpk", "cloud api no");
                }
                return false;
            }
            int i11 = this.f24424f;
            if (i11 != -1 && i10 > i11) {
                EnumC7268i enumC7268i3 = EnumC7268i.MAP;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e("kpkkikkpk", "cloud api no");
                }
                return false;
            }
            if (this.f24420b.contains(Build.MODEL)) {
                EnumC7268i enumC7268i4 = EnumC7268i.MAP;
                if (enumC7268i4.m38120d()) {
                    enumC7268i4.m38122e("kpkkikkpk", "model no");
                }
                return false;
            }
            if (!this.f24421c.contains(Build.BRAND)) {
                return (this.f24427i == 2 && m23247b()) ? false : true;
            }
            EnumC7268i enumC7268i5 = EnumC7268i.MAP;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e("kpkkikkpk", "brand no");
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        private boolean m23249d() {
            if (this.f24427i == 1 && m23247b()) {
                return true;
            }
            return this.f24422d.contains(Build.MODEL);
        }

        /* JADX INFO: renamed from: a */
        public void m23250a() {
            C5032a.m23099b().m23115c("pip_open", m23248c());
            C5032a.m23099b().m23115c("pip_need_adjust", m23249d());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$x */
    public static class x {
        /* JADX INFO: renamed from: a */
        public void m23251a(JSONObject jSONObject) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$x0 */
    public static class x0 {

        /* JADX INFO: renamed from: a */
        public String f24428a;

        /* JADX INFO: renamed from: b */
        public String f24429b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$y */
    public static class y {

        /* JADX INFO: renamed from: a */
        public List<String> f24430a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public int f24431b = 3;

        public String toString() {
            return "GreenLightRoadNameSuffix{suffixList=" + this.f24430a + "interval=" + this.f24431b + "}";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$y0 */
    public static class y0 {

        /* JADX INFO: renamed from: a */
        public boolean f24432a = true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$z */
    public static class z {

        /* JADX INFO: renamed from: a */
        public int f24433a;

        /* JADX INFO: renamed from: b */
        public boolean f24434b = true;

        /* JADX INFO: renamed from: c */
        public boolean f24435c = false;

        /* JADX INFO: renamed from: d */
        public boolean f24436d = true;

        /* JADX INFO: renamed from: e */
        public boolean f24437e = true;

        /* JADX INFO: renamed from: f */
        public int f24438f;

        /* JADX INFO: renamed from: g */
        public final SparseArray<String> f24439g;

        public z() {
            SparseArray<String> sparseArray = new SparseArray<>(16);
            this.f24439g = sparseArray;
            sparseArray.append(5, "https://lbsnavi.cdn.bcebos.com/base/online/20230209171608/tesla-12.zip");
            sparseArray.append(6, "https://lbsnavi.cdn.bcebos.com/base/online/20210322111759/guide2103.zip");
            sparseArray.append(9, "https://lbsnavi.cdn.bcebos.com/base/online/20210512181603/camera.zip");
            sparseArray.append(13, "https://lbsnavi.cdn.bcebos.com/base/online/20210817170651/warningSign.zip");
            sparseArray.append(10, "https://lbsnavi.cdn.bcebos.com/base/online/20210817170516/accident.zip");
            sparseArray.append(11, "https://lbsnavi.cdn.bcebos.com/base/online/20210817170552/construction.zip");
            sparseArray.append(12, "https://lbsnavi.cdn.bcebos.com/base/online/20210817170619/trafficControl.zip");
            sparseArray.append(14, "https://lbsnavi.cdn.bcebos.com/base/online/20220902145648/fhd_guide_arrow.zip");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$z0 */
    public static class z0 {
        public z0(String str, long j10) {
        }
    }

    private C5044f() {
        this.f24119c = null;
        this.f24093E = null;
        new d0();
        this.f24109U = new g1();
        this.f24110V = new r1();
        this.f24111W = new g();
        this.f24112X = new s1();
        this.f24113Y = new j1();
        this.f24114Z = new h();
        this.f24116a0 = new e1();
        this.f24118b0 = new v0();
        this.f24120c0 = new t0();
        this.f24122d0 = new h0();
        this.f24124e0 = new j0();
        this.f24126f0 = new u0();
        this.f24128g0 = null;
        this.f24130h0 = new d1();
        this.f24132i0 = new h1();
        this.f24134j0 = new b1();
        this.f24136k0 = new c1();
        this.f24138l0 = new HashMap<>();
        this.f24140m0 = new m1();
        this.f24142n0 = new k0();
        this.f24144o0 = null;
        this.f24146p0 = new C5038d();
        this.f24148q0 = new y0();
        this.f24119c = new l();
        this.f24145p = new w();
        this.f24147q = new i0();
        this.f24150s = new k1();
        this.f24154w = new n1();
        this.f24093E = new a1();
        this.f24090B = new c();
        this.f24128g0 = new C5035a();
        this.f24144o0 = new C5041c();
    }

    /* JADX INFO: renamed from: c */
    public static C5044f m23195c() {
        if (f24088r0 == null) {
            synchronized (C5044f.class) {
                try {
                    if (f24088r0 == null) {
                        f24088r0 = new C5044f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f24088r0;
    }

    /* JADX INFO: renamed from: a */
    public void m23197a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.getInt(NavigationLuaField.NAVI_LUA_NPC_OPEN) != 1) {
                    this.f24151t = null;
                    return;
                }
                String string = jSONObject.getString("url");
                String string2 = jSONObject.getString("icon");
                String string3 = jSONObject.getString(MessageBundle.TITLE_ENTRY);
                String string4 = jSONObject.getString("subtitle");
                String string5 = jSONObject.getString("vid");
                String string6 = jSONObject.getString("name");
                int i10 = jSONObject.getInt("show_sec");
                int i11 = jSONObject.getInt("threshold");
                String string7 = jSONObject.getString("recommend_download_list");
                String string8 = jSONObject.getString("recommend_use_list");
                C5382a c5382a = new C5382a();
                this.f24151t = c5382a;
                c5382a.m25836c(string);
                this.f24151t.m25838d(string2);
                this.f24151t.m25840e(string3);
                this.f24151t.m25844g(string4);
                this.f24151t.m25846h(string5);
                this.f24151t.m25842f(string6);
                this.f24151t.m25829a(i10);
                this.f24151t.m25833b(i11);
                this.f24151t.m25830a(string7);
                this.f24151t.m25834b(string8);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public C5382a m23198b() {
        return this.f24151t;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$i1 */
    public static class i1 {

        /* JADX INFO: renamed from: a */
        public String f24232a;

        public i1(String str) {
            this.f24232a = str;
        }

        public i1() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$a0 */
    public static class a0 {

        /* JADX INFO: renamed from: a */
        public String f24159a;

        /* JADX INFO: renamed from: b */
        public int f24160b;

        /* JADX INFO: renamed from: c */
        public int f24161c;

        public a0(String str, int i10, int i11) {
            this.f24159a = str;
            this.f24160b = i10;
            this.f24161c = i11;
        }

        public a0() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$t */
    public static class t {

        /* JADX INFO: renamed from: a */
        private static boolean f24395a = true;

        /* JADX INFO: renamed from: b */
        private static String f24396b;

        /* JADX INFO: renamed from: a */
        public static String m23242a() {
            return TextUtils.isEmpty(f24396b) ? "心中有数" : f24396b;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m23245b() {
            return f24395a;
        }

        /* JADX INFO: renamed from: a */
        public static void m23243a(String str) {
            f24396b = str;
        }

        /* JADX INFO: renamed from: a */
        public static void m23244a(boolean z10) {
            f24395a = z10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$h1 */
    public static class h1 {

        /* JADX INFO: renamed from: a */
        private boolean f24223a;

        /* JADX INFO: renamed from: b */
        private volatile boolean f24224b = false;

        /* JADX INFO: renamed from: a */
        public boolean m23235a() {
            return this.f24224b ? this.f24223a : C7269i0.m38129a(C4665a.m20958c().m20959a()).m38137a("judge_xd_wake_up_when_tts_insert", true);
        }

        /* JADX INFO: renamed from: b */
        public void m23237b(boolean z10) {
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38144b("judge_queue_empty", z10);
        }

        /* JADX INFO: renamed from: c */
        public void m23238c(boolean z10) {
            this.f24223a = z10;
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38144b("judge_xd_wake_up_when_tts_insert", z10);
        }

        /* JADX INFO: renamed from: b */
        public void m23236b() {
            this.f24224b = true;
        }

        /* JADX INFO: renamed from: a */
        public void m23234a(boolean z10) {
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38144b("judge_cur_playing_null", z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$b1 */
    public static class b1 {

        /* JADX INFO: renamed from: a */
        private boolean f24168a = true;

        /* JADX INFO: renamed from: b */
        private boolean f24169b = false;

        /* JADX INFO: renamed from: a */
        public boolean m23201a() {
            return this.f24169b ? this.f24168a : C7269i0.m38129a(C4665a.m20958c().m20959a()).m38137a("is_not_fail_when_calc_id_not_match", true);
        }

        /* JADX INFO: renamed from: b */
        public void m23202b(boolean z10) {
            this.f24168a = z10;
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38144b("is_not_fail_when_calc_id_not_match", z10);
        }

        /* JADX INFO: renamed from: a */
        public void m23200a(boolean z10) {
            this.f24169b = z10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$c1 */
    public static class c1 {

        /* JADX INFO: renamed from: a */
        private Set<Integer> f24171a;

        /* JADX INFO: renamed from: b */
        private boolean f24172b;

        /* JADX INFO: renamed from: c */
        private int f24173c;

        /* JADX INFO: renamed from: d */
        private volatile boolean f24174d = false;

        /* JADX INFO: renamed from: a */
        public boolean m23207a(int i10) {
            if (m23206a()) {
                return false;
            }
            if (this.f24174d) {
                Set<Integer> set = this.f24171a;
                return set != null && set.contains(Integer.valueOf(i10));
            }
            String strM38134a = C7269i0.m38129a(C4665a.m20958c().m20959a()).m38134a("route_plan_entry_wait_location_set", (String) null);
            if (strM38134a != null && !strM38134a.isEmpty()) {
                for (String str : strM38134a.split("#")) {
                    if (TextUtils.equals(String.valueOf(i10), str)) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public int m23208b() {
            return this.f24174d ? this.f24173c : C7269i0.m38129a(C4665a.m20958c().m20959a()).m38131a("route_plan_entry_wait_timeout", 5);
        }

        /* JADX INFO: renamed from: c */
        public void m23210c() {
            this.f24174d = true;
        }

        /* JADX INFO: renamed from: b */
        public void m23209b(int i10) {
            this.f24173c = i10;
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38141b("route_plan_entry_wait_timeout", i10);
        }

        /* JADX INFO: renamed from: a */
        public void m23204a(Set<Integer> set) {
            this.f24171a = set;
            if (set == null) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            boolean z10 = true;
            for (Integer num : set) {
                if (z10) {
                    sb2.append(num);
                    z10 = false;
                } else {
                    sb2.append("#");
                    sb2.append(num);
                }
            }
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38143b("route_plan_entry_wait_location_set", sb2.toString());
        }

        /* JADX INFO: renamed from: a */
        public boolean m23206a() {
            if (this.f24174d) {
                return this.f24172b;
            }
            return C7269i0.m38129a(C4665a.m20958c().m20959a()).m38137a("route_plan_entry_wait_disable", false);
        }

        /* JADX INFO: renamed from: a */
        public void m23205a(boolean z10) {
            this.f24172b = z10;
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38144b("route_plan_entry_wait_disable", z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$e1 */
    public static class e1 {

        /* JADX INFO: renamed from: a */
        private boolean f24194a = true;

        /* JADX INFO: renamed from: b */
        private boolean f24195b = false;

        /* JADX INFO: renamed from: a */
        public boolean m23224a() {
            return this.f24195b ? this.f24194a : C7269i0.m38129a(C4665a.m20958c().m20959a()).m38137a("is_update_route_plan_node_type", true);
        }

        /* JADX INFO: renamed from: b */
        public void m23225b(boolean z10) {
            this.f24194a = z10;
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38144b("is_update_route_plan_node_type", z10);
        }

        /* JADX INFO: renamed from: a */
        public void m23223a(boolean z10) {
            this.f24195b = z10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.f$h */
    public static class h {

        /* JADX INFO: renamed from: a */
        public double f24217a = 0.2d;

        /* JADX INFO: renamed from: b */
        public double f24218b = 0.2d;

        /* JADX INFO: renamed from: c */
        public double f24219c = 0.2d;

        /* JADX INFO: renamed from: d */
        public double f24220d = 0.2d;

        /* JADX INFO: renamed from: b */
        private double m23232b(double d10, double d11) {
            if (d10 < 0.0d) {
                return 0.0d;
            }
            return d10 >= 0.5d ? d11 : d10;
        }

        /* JADX INFO: renamed from: a */
        public void m23233a() {
            this.f24217a = m23232b(this.f24217a, 0.2d);
            this.f24218b = m23232b(this.f24218b, 0.2d);
            this.f24219c = m23231a(this.f24219c, 0.2d);
            this.f24220d = m23231a(this.f24220d, 0.2d);
        }

        /* JADX INFO: renamed from: a */
        private double m23231a(double d10, double d11) {
            if (d10 < 0.0d) {
                return 0.0d;
            }
            return d10 >= 0.5d ? d11 : d10;
        }
    }

    /* JADX INFO: renamed from: a */
    public f0 m23196a() {
        if (this.f24135k == null) {
            this.f24135k = new f0();
        }
        return this.f24135k;
    }
}
