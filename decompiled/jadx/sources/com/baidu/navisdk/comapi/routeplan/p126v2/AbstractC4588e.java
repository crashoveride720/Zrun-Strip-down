package com.baidu.navisdk.comapi.routeplan.p126v2;

import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.mapframework.common.mapview.MapInfoProvider;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.comapi.base.AbstractC4541a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.C4579c;
import com.baidu.navisdk.comapi.routeplan.C4582f;
import com.baidu.navisdk.comapi.routeplan.C4583g;
import com.baidu.navisdk.comapi.routeplan.InterfaceC4578b;
import com.baidu.navisdk.comapi.routeplan.InterfaceC4581e;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.datastruct.RoutePlanTime;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.abtest.model.C4935d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7273k0;
import com.baidu.navisdk.util.common.C7281o0;
import com.baidu.navisdk.util.common.C7300y;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.InterfaceC7297w0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.C7403p;
import com.baidu.navisdk.util.statistic.C7405r;
import com.baidu.navisdk.util.statistic.C7408t;
import com.baidu.navisdk.util.statistic.C7409u;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.llm.LlmConfig;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p630t1.C18590d;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.v2.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4588e extends AbstractC4541a {

    /* JADX INFO: renamed from: r */
    protected static int f21901r = -1;

    /* JADX INFO: renamed from: s */
    private static boolean f21902s = false;

    /* JADX INFO: renamed from: t */
    public static boolean f21903t = false;

    /* JADX INFO: renamed from: i */
    protected int f21912i;

    /* JADX INFO: renamed from: j */
    public boolean f21913j;

    /* JADX INFO: renamed from: p */
    protected InterfaceC4578b f21919p;

    /* JADX INFO: renamed from: q */
    protected volatile InterfaceC7297w0 f21920q;

    /* JADX INFO: renamed from: a */
    protected final Object f21904a = new Object();

    /* JADX INFO: renamed from: b */
    private final SimpleDateFormat f21905b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.getDefault());

    /* JADX INFO: renamed from: c */
    protected JNIGuidanceControl f21906c = null;

    /* JADX INFO: renamed from: d */
    protected C4927f f21907d = null;

    /* JADX INFO: renamed from: e */
    protected C7281o0 f21908e = new C7281o0();

    /* JADX INFO: renamed from: f */
    protected int f21909f = -1;

    /* JADX INFO: renamed from: g */
    protected int f21910g = -1;

    /* JADX INFO: renamed from: h */
    private int f21911h = 0;

    /* JADX INFO: renamed from: k */
    private C4587d f21914k = null;

    /* JADX INFO: renamed from: l */
    public Map<Integer, C4587d> f21915l = new HashMap();

    /* JADX INFO: renamed from: m */
    private final List<AbstractC4584a> f21916m = new ArrayList();

    /* JADX INFO: renamed from: n */
    protected int f21917n = 1;

    /* JADX INFO: renamed from: o */
    protected int f21918o = 0;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.v2.e$a */
    public class a implements InterfaceC7297w0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f21921a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4585b f21922b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f21923c;

        public a(long j10, C4585b c4585b, boolean z10) {
            this.f21921a = j10;
            this.f21922b = c4585b;
            this.f21923c = z10;
        }

        @Override // com.baidu.navisdk.util.common.InterfaceC7297w0
        /* JADX INFO: renamed from: a */
        public void mo20513a() {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
            if (enumC7268i.m38120d()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                enumC7268i.m38122e("BNRoutePlanV2", "calcRouteV2#onReady --> timeStamp = " + this.f21921a + ", readyTimeStamp = " + jCurrentTimeMillis + ", waitTime = " + (jCurrentTimeMillis - this.f21921a));
            }
            AbstractC4588e.this.m20460a(this.f21922b, true, this.f21923c, true);
        }

        @Override // com.baidu.navisdk.util.common.InterfaceC7297w0
        public void onFailed() {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
            if (enumC7268i.m38120d()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                enumC7268i.m38122e("BNRoutePlanV2", "calcRouteV2#onFailed --> timeStamp = " + this.f21921a + ", failTimeStamp = " + jCurrentTimeMillis + ", waitTime = " + (jCurrentTimeMillis - this.f21921a));
            }
            AbstractC4588e.this.m20486a(new C4587d(this.f21922b), 3, 5501);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m20460a(C4585b c4585b, boolean z10, boolean z11, boolean z12) {
        String str;
        synchronized (this.f21904a) {
            try {
                if (!C4820j.m21710e()) {
                    m20512n();
                }
                C7269i0 c7269i0M38129a = C7269i0.m38129a(C4665a.m20958c().m20959a());
                if (c7269i0M38129a.m38131a(SettingParams.Key.NAVI_RP_NET_MODE, 3) == 2 && c7269i0M38129a.m38137a(SettingParams.Key.NAVI_RP_NET_MODE_OFFLINE_USE_CAR, false)) {
                    c4585b.f21885r.putInt(BNaviCommonParams.RoutePlanKey.VEHICLE_TYPE, 1);
                }
                C7269i0.m38129a(C4665a.m20958c().m20961b()).m38137a(SettingParams.Key.NAVI_RP_NO_UID_DIALOG_DEBUG, false);
                this.f21917n = c4585b.m20435m();
                this.f21918o = c4585b.m20433k();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNRoutePlanV2", "calcRouteV2 --> start calc route, isUpdateNode = " + z10 + ", vehicle:" + this.f21917n + ", subVehicle:" + this.f21918o);
                }
                InterfaceC4578b interfaceC4578b = this.f21919p;
                if (interfaceC4578b != null) {
                    interfaceC4578b.mo20390a(c4585b, z10);
                }
                if (!C7409u.m39052u().m39069q()) {
                    boolean z13 = !C7409u.m39052u().m39070r() || (C7409u.m39052u().m39070r() && C7409u.m39052u().f35528V);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("BNRoutePlanV2", "calcRouteV2 --> 未上报50002->needUpload:" + z13);
                    }
                    if (z13) {
                        try {
                            C7409u.m39052u().m39062e(m20511m());
                        } catch (Exception e10) {
                            if (LogUtil.LOGGABLE) {
                                LogUtil.printException("calcRouteV2 --> ", e10);
                            }
                        }
                    } else {
                        C7409u.m39052u().mo20615l();
                    }
                }
                C7409u.m39052u().f35514H = 0;
                C7409u.m39052u().m39057b(Long.valueOf(System.currentTimeMillis()));
                C7409u.m39052u().m39058b("1");
                if (!z12) {
                    C4582f.m20415b(true);
                    m20486a(new C4587d(c4585b), 1, 0);
                }
                this.f21914k = new C4587d(c4585b);
                m20486a(new C4587d(c4585b), 1, 0);
                if (!C4666b.m20975M() && (str = c4585b.f21868a.mName) != null && str.equals("我的位置")) {
                    m20486a(this.f21914k, 3, 5500);
                    LogUtil.out("BNRoutePlanV2", "calcRouteV2 --> no exactLocationPermission");
                    if (c4585b.f21873f == 2) {
                        C4666b.m21017a((C4666b.b) null);
                    }
                    return false;
                }
                if (this.f21906c == null) {
                    m20486a(this.f21914k, 3, 5059);
                    LogUtil.out("BNRoutePlanV2", "calcRouteV2 --> return for guidance is null.");
                    try {
                        C7409u.m39052u().m39064g(5059);
                    } catch (ConcurrentModificationException e11) {
                        if (LogUtil.LOGGABLE) {
                            e11.printStackTrace();
                        }
                    }
                    return false;
                }
                int iM20436n = c4585b.m20436n();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNRoutePlanV2", "calcRouteV2 --> tmp = " + iM20436n);
                }
                if (iM20436n != 0) {
                    m20486a(new C4587d(c4585b), 3, iM20436n);
                    LogUtil.out("BNRoutePlanV2", "calcRouteV2 --> return for general failed no=" + iM20436n);
                    C7409u.m39052u().m39064g(iM20436n);
                    return false;
                }
                InterfaceC4578b interfaceC4578b2 = this.f21919p;
                if (interfaceC4578b2 != null) {
                    interfaceC4578b2.mo20393b(c4585b);
                    boolean zMo20031t0 = C4678c.m21147p().m21161k().mo20031t0();
                    LogUtil.out("BNRoutePlanV2", "isViaPreferRoutePlanEnable = " + zMo20031t0);
                    if (zMo20031t0) {
                        this.f21919p.mo20389a(c4585b);
                    }
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNRoutePlanV2", "calcRouteV2 --> request = " + c4585b);
                }
                C4583g.m20419a(this.f21917n, 7);
                m20497e(c4585b.f21876i);
                this.f21914k.m20442a();
                this.f21914k.m20444a(c4585b.f21882o);
                int i10 = c4585b.f21873f;
                if (i10 == 31 || i10 == 42) {
                    C7411b.m39083r().m39089b("2.g.1");
                }
                C7409u.m39052u().f35544x = C7257c0.m38012a(C4665a.m20958c().m20959a());
                int i11 = c4585b.f21876i;
                if (i11 == 0 || i11 == 2) {
                    C7409u.m39052u().m39058b(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                } else {
                    C7409u.m39052u().m39058b("1");
                }
                C7409u.m39052u().m39063f(c4585b.f21873f);
                C7408t.m39044n().m39045d(c4585b.f21873f);
                C7409u.m39052u().f35533m = m20476a(c4585b.m20435m());
                if (C4666b.m20982T()) {
                    C7409u.m39052u().f35520N = 1;
                } else if (C4666b.m20988Z()) {
                    C7409u.m39052u().f35520N = 2;
                } else {
                    C7409u.m39052u().f35520N = 3;
                }
                C7409u.m39052u().f35522P = this.f21914k.m20449e().f21879l;
                C7409u.m39052u().f35521O = this.f21914k.m20449e().f21872e;
                C7409u c7409uM39052u = C7409u.m39052u();
                Bundle bundle = c4585b.f21885r;
                c7409uM39052u.m39065h((bundle != null && bundle.getBoolean("isNovice", false)) ? 1 : 0);
                if (this.f21914k.f21891b) {
                    C7403p.m39021n().mo20615l();
                }
                C4927f c4927fM20502h = m20502h();
                Bundle bundle2 = c4585b.f21885r;
                boolean z14 = bundle2 != null ? bundle2.getBoolean("force_clear_last_route_plan_node", true) : true;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNRoutePlanV2", "calcRouteV2 --> isForceClearLastRoutePlanNodes = " + z14);
                }
                if (z14 || c4927fM20502h == null || c4927fM20502h.m22519k().isEmpty()) {
                    m20477a();
                }
                C4587d c4587d = this.f21914k;
                int i12 = c4587d.f21893d;
                if (i12 == 5000 || i12 == 5001) {
                    m20486a(c4587d, 3, i12);
                    C7409u.m39052u().m39064g(this.f21914k.f21893d);
                    LogUtil.out("BNRoutePlanV2", "calcRouteV2() return for nodes offline failed no=" + this.f21914k.f21893d);
                    return false;
                }
                this.f21908e.m38193b();
                InterfaceC4578b interfaceC4578b3 = this.f21919p;
                if (interfaceC4578b3 != null) {
                    interfaceC4578b3.mo20394c();
                }
                if (this.f21914k.m20449e().m20430h() != 1) {
                    int iM20455a = m20455a(c4585b.f21868a, this.f21914k.m20449e().f21873f == 2, this.f21914k.m20449e().f21873f);
                    LogUtil.m37974e("BNRoutePlanV2", "calcRoute() failed to set start point. ret=" + iM20455a);
                    if (17 != iM20455a) {
                        m20486a(this.f21914k, 3, 5051);
                        C7409u.m39052u().m39064g(5051);
                        return false;
                    }
                    ArrayList<RoutePlanNode> arrayList = new ArrayList<>();
                    int size = this.f21914k.f21892c.size();
                    for (int i13 = 1; i13 < size; i13++) {
                        arrayList.add(this.f21914k.f21892c.get(i13));
                    }
                    if (!m20464a(arrayList)) {
                        return false;
                    }
                }
                if (!this.f21914k.f21891b) {
                    if (!C4820j.m21710e()) {
                        m20482a(true);
                    }
                    m20473o();
                }
                LogUtil.out("BNRoutePlanV2", " request.preference = " + c4585b.f21871d);
                this.f21914k.f21890a = m20454a(0, c4585b.f21877j, c4585b.f21878k);
                int i14 = this.f21914k.f21890a;
                c4585b.f21886s = i14;
                this.f21909f = i14;
                LogUtil.out("BNRoutePlanV2", "calcRouteInner:" + this.f21914k.f21890a);
                BNRoutePlaner.getInstance().f21837v = -1;
                if (LogUtil.LOGGABLE) {
                    SDKDebugFileUtil.get(SDKDebugFileUtil.RoutePlan_FILENAME).add(" RoutePlan calcRoute mCalcRequestID = " + this.f21914k.f21890a + "   mCalcPreference = " + c4585b.f21871d + "\n stack:\n " + LogUtil.getCallStack());
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNRoutePlanV2", "calcRoute. mCalcRequestID = " + this.f21914k.f21890a + " mCalcPreference = " + c4585b.f21871d);
                }
                m20466b(c4585b);
                C4587d c4587d2 = this.f21914k;
                if (c4587d2.f21890a < 0) {
                    m20486a(c4587d2, 3, 5050);
                    C7409u.m39052u().m39064g(5050);
                    return false;
                }
                synchronized (this.f21915l) {
                    this.f21915l.put(Integer.valueOf(this.f21914k.f21890a), this.f21914k);
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNRoutePlanV2", "calcRoute. sessionMap.size=" + this.f21915l.size() + ", newSID=" + this.f21914k.f21890a);
                }
                return true;
                throw th;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m20466b(C4585b c4585b) {
        String str;
        String str2;
        String str3;
        String str4;
        int i10;
        GeoPoint geoPoint;
        long j10;
        String str5;
        int i11;
        GeoPoint geoPoint2;
        String str6;
        String str7;
        long j11;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (!enumC7268i.m38111a()) {
            return;
        }
        try {
            if (c4585b == null) {
                EnumC7268i.ROUTE_RESULT.m38105a("BNRoutePlanV2", "RouteResult core log, RoutePlan search route by server, requestV2 is null!");
                return;
            }
            int iM20375v = BNRoutePlaner.getInstance().m20375v();
            int i12 = c4585b.f21873f;
            RoutePlanNode routePlanNode = c4585b.f21868a;
            if (routePlanNode != null) {
                str4 = routePlanNode.mName;
                str3 = routePlanNode.mUID;
                i10 = routePlanNode.mFrom;
                geoPoint = routePlanNode.mGeoPoint;
                str2 = "";
                j10 = routePlanNode.mTimestamp;
            } else {
                str2 = "";
                str3 = str2;
                str4 = str3;
                i10 = -1;
                geoPoint = null;
                j10 = 0;
            }
            RoutePlanNode routePlanNode2 = c4585b.f21869b;
            if (routePlanNode2 != null) {
                try {
                    String str8 = routePlanNode2.mName;
                    String str9 = routePlanNode2.mUID;
                    int i13 = routePlanNode2.mFrom;
                    GeoPoint geoPoint3 = routePlanNode2.mGeoPoint;
                    str5 = "BNRoutePlanV2";
                    try {
                        long j12 = routePlanNode2.mTimestamp;
                        i11 = i13;
                        geoPoint2 = geoPoint3;
                        str6 = str8;
                        str7 = str9;
                        j11 = j12;
                    } catch (Exception e10) {
                        e = e10;
                        str = str5;
                        EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_PLAN;
                        enumC7268i2.m38105a(str, "RouteResult core log, RoutePlan search route by server, calcCoreStatistic exception!");
                        enumC7268i2.m38108a("calcCoreStatistic exception", e);
                    }
                } catch (Exception e11) {
                    e = e11;
                    str5 = "BNRoutePlanV2";
                    str = str5;
                    EnumC7268i enumC7268i3 = EnumC7268i.ROUTE_PLAN;
                    enumC7268i3.m38105a(str, "RouteResult core log, RoutePlan search route by server, calcCoreStatistic exception!");
                    enumC7268i3.m38108a("calcCoreStatistic exception", e);
                }
            } else {
                str5 = "BNRoutePlanV2";
                str6 = str2;
                str7 = str6;
                i11 = -1;
                j11 = 0;
                geoPoint2 = null;
            }
            str = str5;
            try {
                enumC7268i.m38105a(str, "RouteResult core log, RoutePlan search route by server, route plan info: routePlanId = " + iM20375v + ", entry = " + i12 + ", startName = " + str4 + ", startUid = " + str3 + ", startFrom = " + i10 + ", startType = -1, startPoint = " + geoPoint + ", startTimestamp = " + m20456a(j10) + ", endName = " + str6 + ", endUid = " + str7 + ", endFrom = " + i11 + ", endType = -1, endPoint = " + geoPoint2 + ", endTimestamp = " + m20456a(j11));
            } catch (Exception e12) {
                e = e12;
                EnumC7268i enumC7268i4 = EnumC7268i.ROUTE_PLAN;
                enumC7268i4.m38105a(str, "RouteResult core log, RoutePlan search route by server, calcCoreStatistic exception!");
                enumC7268i4.m38108a("calcCoreStatistic exception", e);
            }
        } catch (Exception e13) {
            e = e13;
            str = "BNRoutePlanV2";
        }
    }

    /* JADX INFO: renamed from: c */
    private void m20469c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        RoutePlanTime routePlanTimeM20474p = m20474p();
        C18590d<RoutePlanTime, RoutePlanTime> c18590dM20475q = m20475q();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "putCalcTimeIntoExtraBundle --> curTime = " + routePlanTimeM20474p + ", startAndEndTime = " + c18590dM20475q);
        }
        if (routePlanTimeM20474p != null) {
            bundle.putBundle("curTimeBundle", routePlanTimeM20474p.toBundle());
        }
        if (c18590dM20475q != null) {
            RoutePlanTime routePlanTime = c18590dM20475q.f94413a;
            if (routePlanTime != null) {
                bundle.putBundle("startTimeBundle", routePlanTime.toBundle());
            }
            RoutePlanTime routePlanTime2 = c18590dM20475q.f94414b;
            if (routePlanTime2 != null) {
                bundle.putBundle("endTimeBundle", routePlanTime2.toBundle());
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private void m20473o() {
        int iM20492c = m20492c();
        if (iM20492c == 0 || 2 == iM20492c) {
            C7273k0.m38157g().m38160a(C7273k0.m38157g().m38164e());
        } else if (1 == iM20492c || 3 == iM20492c) {
            C7273k0.m38157g().m38160a(true);
        }
    }

    /* JADX INFO: renamed from: p */
    private RoutePlanTime m20474p() {
        return C7273k0.m38157g().m38162c();
    }

    /* JADX INFO: renamed from: q */
    private C18590d<RoutePlanTime, RoutePlanTime> m20475q() {
        return C7273k0.m38157g().m38163d();
    }

    /* JADX INFO: renamed from: d */
    public boolean m20495d(int i10) {
        if (!this.f21915l.containsKey(Integer.valueOf(i10))) {
            if (!LogUtil.LOGGABLE) {
                return false;
            }
            LogUtil.m37974e("BNRoutePlanV2", "removeRequestCache() not found. rid=" + i10 + ", mapSize=" + this.f21915l.size());
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "removeRequestCache() found. rid=" + i10 + ", mapSize=" + this.f21915l.size());
        }
        synchronized (this.f21915l) {
            this.f21915l.remove(Integer.valueOf(i10));
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m20497e(int i10) {
        C4587d c4587d = this.f21914k;
        if (c4587d != null) {
            c4587d.f21894e = i10;
            m20501g(i10);
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setCalcRouteNetMode(i10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoutePlanV2", "SetCalcRouteNetMode netmode:" + i10);
            }
        }
        m20491b(false);
    }

    /* JADX INFO: renamed from: f */
    public C4585b m20498f() {
        C4587d c4587d = this.f21914k;
        if (c4587d != null) {
            return c4587d.m20449e();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public void m20501g(int i10) {
        if (this.f21914k == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoutePlanV2", "setEngineCalcRouteNetMode=" + i10 + ", but session is null!!!");
                return;
            }
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "setEngineCalcRouteNetMode=" + i10 + ", old=" + this.f21914k.f21895f);
        }
        this.f21914k.f21895f = i10;
    }

    /* JADX INFO: renamed from: h */
    public C4927f m20502h() {
        return (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
    }

    /* JADX INFO: renamed from: i */
    public void m20505i(int i10) {
        if (this.f21914k == null) {
            LogUtil.m37974e("BNRoutePlanV2", "setOnToOffNetworkMode=" + i10 + ", but session is null!!!");
            return;
        }
        LogUtil.m37974e("BNRoutePlanV2", "setOnToOffNetworkMode=" + i10 + ", old=" + this.f21914k.f21896g);
        this.f21914k.f21896g = i10;
    }

    /* JADX INFO: renamed from: j */
    public void m20507j(int i10) {
        if (this.f21906c != null) {
            LogUtil.m37974e("BNRoutePlanV2", "triggerGPSStatus (2739): eGPSStatus --> " + i10);
            this.f21906c.triggerGPSStatus(i10);
        }
    }

    /* JADX INFO: renamed from: k */
    public String m20508k() {
        Bundle bundle;
        C4587d c4587d = this.f21914k;
        if (c4587d == null || c4587d.m20449e() == null || (bundle = this.f21914k.m20449e().f21885r) == null) {
            return null;
        }
        return bundle.getString("speech_id", null);
    }

    /* JADX INFO: renamed from: l */
    public int m20510l() {
        C4587d c4587d = this.f21914k;
        return (c4587d == null || c4587d.m20449e() == null) ? this.f21918o : this.f21914k.m20449e().m20433k();
    }

    /* JADX INFO: renamed from: m */
    public int m20511m() {
        C4587d c4587d = this.f21914k;
        return (c4587d == null || c4587d.m20449e() == null) ? this.f21917n : this.f21914k.m20449e().m20435m();
    }

    /* JADX INFO: renamed from: n */
    public void m20512n() {
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        Bundle bundle = new Bundle();
        bundle.putBoolean("bRedBlueLight", interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo20015l0());
        JNIGuidanceControl.getInstance().setTracfficLightSwitch(bundle);
    }

    /* JADX INFO: renamed from: f */
    public void m20499f(int i10) {
        this.f21912i = i10;
    }

    /* JADX INFO: renamed from: h */
    public void m20503h(int i10) {
        this.f21911h = i10;
    }

    /* JADX INFO: renamed from: l */
    private boolean m20471l(int i10) {
        return i10 == 2 || i10 == 41;
    }

    /* JADX INFO: renamed from: m */
    private boolean m20472m(int i10) {
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5;
    }

    /* JADX INFO: renamed from: j */
    public int m20506j() {
        C4587d c4587d = this.f21914k;
        if (c4587d == null || c4587d.m20449e() == null) {
            return -1;
        }
        return this.f21914k.m20449e().f21874g;
    }

    /* JADX INFO: renamed from: k */
    public boolean m20509k(int i10) {
        if (this.f21906c != null && C5098a.m23421a()) {
            try {
                return this.f21906c.triggerNetStatusChange(i10);
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public int m20496e() {
        C4587d c4587d = this.f21914k;
        if (c4587d != null) {
            return c4587d.m20448d();
        }
        return 3;
    }

    /* JADX INFO: renamed from: i */
    public int m20504i() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            return c4927f.m22505f();
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public C4587d m20500g() {
        return this.f21914k;
    }

    /* JADX INFO: renamed from: c */
    private boolean m20470c(C4585b c4585b) {
        RoutePlanNode routePlanNode = c4585b.f21868a;
        RoutePlanNode routePlanNode2 = c4585b.f21869b;
        List<RoutePlanNode> list = c4585b.f21870c;
        if (m20463a(routePlanNode) || m20463a(routePlanNode2)) {
            return true;
        }
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<RoutePlanNode> it = list.iterator();
        while (it.hasNext()) {
            if (m20463a(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public C4587d m20493c(int i10) {
        if (this.f21915l.containsKey(Integer.valueOf(i10))) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoutePlanV2", "getSession() found. rid=" + i10);
            }
            return this.f21915l.get(Integer.valueOf(i10));
        }
        if (!LogUtil.LOGGABLE) {
            return null;
        }
        LogUtil.m37974e("BNRoutePlanV2", "getSession() not found. rid=" + i10);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public int m20492c() {
        C4587d c4587d = this.f21914k;
        if (c4587d != null) {
            return c4587d.m20445b();
        }
        return 3;
    }

    /* JADX INFO: renamed from: d */
    public int m20494d() {
        return this.f21912i;
    }

    /* JADX INFO: renamed from: b */
    private void m20467b(C4587d c4587d, int i10) {
        if (i10 == 3 || i10 == 4) {
            c4587d.m20446b(1);
            return;
        }
        if (i10 == 2) {
            c4587d.m20446b(2);
            return;
        }
        if (i10 == 1) {
            c4587d.m20446b(0);
        } else {
            if (i10 != 5 || c4587d.m20447c() == 2) {
                return;
            }
            c4587d.m20446b(3);
        }
    }

    /* JADX INFO: renamed from: b */
    public int m20488b(int i10) {
        int i11;
        return (i10 <= 0 || i10 != this.f21910g || (i11 = f21901r) <= 0) ? i10 : i11;
    }

    /* JADX INFO: renamed from: b */
    public void m20490b(AbstractC4584a abstractC4584a) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("unRegisterRoutePlanListener --> listenerName = ");
            sb2.append(abstractC4584a == null ? "" : abstractC4584a.getName());
            sb2.append(", listener = ");
            sb2.append(abstractC4584a);
            LogUtil.m37974e("BNRoutePlanV2", sb2.toString());
            LogUtil.printList("BNRoutePlanV2", "unRegisterRoutePlanListener", "mListenersV2", this.f21916m);
        }
        if (abstractC4584a != null) {
            synchronized (this.f21916m) {
                this.f21916m.remove(abstractC4584a);
            }
        }
        if (abstractC4584a == null || !this.f21916m.contains(abstractC4584a)) {
            return;
        }
        synchronized (this.f21916m) {
            this.f21916m.remove(abstractC4584a);
        }
    }

    /* JADX INFO: renamed from: b */
    public int m20489b(Bundle bundle) {
        if (bundle == null) {
            return -2;
        }
        try {
            boolean zM22598u = C4935d.m22598u();
            bundle.putBoolean("commute_ab_test_category", zM22598u);
            return zM22598u ? 1 : 0;
        } catch (Exception unused) {
            bundle.putBoolean("commute_ab_test_category", true);
            return -1;
        } catch (Throwable th2) {
            bundle.putBoolean("commute_ab_test_category", true);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m20491b(boolean z10) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return;
        }
        jNIGuidanceControl.setRouteSpec(z10);
    }

    /* JADX INFO: renamed from: b */
    private boolean m20468b(ArrayList<RoutePlanNode> arrayList) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "setDestsPosV2 --> mGuidanceControl = " + this.f21906c + "\n       array = " + arrayList);
        }
        LogUtil.out("BNRoutePlanV2", "setDestsPosV2 --> mGuidanceControl = " + this.f21906c + "\n       array = " + arrayList);
        if (this.f21906c == null || arrayList == null || arrayList.size() == 0) {
            return false;
        }
        return this.f21906c.setSdkDestPosNav(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public int m20487b() {
        C4587d c4587d = this.f21914k;
        if (c4587d != null && c4587d.m20449e() != null) {
            return this.f21914k.m20449e().f21871d;
        }
        InterfaceC4578b interfaceC4578b = this.f21919p;
        if (interfaceC4578b != null) {
            return interfaceC4578b.mo20391b(this.f21917n);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public void m20479a(InterfaceC4578b interfaceC4578b) {
        this.f21919p = interfaceC4578b;
    }

    /* JADX INFO: renamed from: a */
    public void m20480a(AbstractC4584a abstractC4584a) {
        m20481a(abstractC4584a, false);
    }

    /* JADX INFO: renamed from: a */
    public void m20481a(AbstractC4584a abstractC4584a, boolean z10) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("registerRoutePlanListener --> listenerName = ");
            sb2.append(abstractC4584a == null ? "" : abstractC4584a.getName());
            sb2.append(", listener = ");
            sb2.append(abstractC4584a);
            sb2.append(", isNaving = ");
            sb2.append(z10);
            LogUtil.m37974e("BNRoutePlanV2", sb2.toString());
        }
        if (abstractC4584a != null) {
            synchronized (this.f21916m) {
                try {
                    EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38106a("BNRoutePlanV2", "registerRoutePlanListener", "mListenersV2", this.f21916m);
                    }
                    if (!this.f21916m.contains(abstractC4584a)) {
                        List<AbstractC4584a> list = this.f21916m;
                        if (z10) {
                            list.add(0, abstractC4584a);
                        } else {
                            list.add(abstractC4584a);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m20486a(C4587d c4587d, int i10, int i11) {
        boolean z10;
        m20457a(i10, i11);
        if (m20461a(c4587d, i10)) {
            m20495d(c4587d.f21890a);
        }
        if (LogUtil.LOGGABLE) {
            StringBuffer stringBuffer = new StringBuffer("rp.dispatchMessage() ");
            if (c4587d == null) {
                stringBuffer.append("session=null.");
            } else {
                stringBuffer.append("sessionid=" + c4587d.f21890a);
                if (c4587d.m20449e() == null) {
                    stringBuffer.append(", request=null.");
                } else {
                    stringBuffer.append(", requestid=" + c4587d.m20449e().f21886s);
                }
            }
            stringBuffer.append(",resultType=" + i10);
            stringBuffer.append(",subType=" + i11);
            LogUtil.m37974e("BNRoutePlanV2", stringBuffer.toString());
        }
        if (c4587d != null && c4587d.m20449e() != null && c4587d.m20449e().f21883p != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoutePlanV2", "rp.dispatchMessage() single. rid=" + c4587d.m20449e().f21886s + ", rtype=" + i10 + ", stype=" + i11 + ", lisName=" + c4587d.m20449e().f21883p.getName());
            }
            c4587d.m20449e().f21883p.notifyRoutePlanMsg(i10, i11, c4587d, c4587d.m20449e().f21885r);
            z10 = true;
        } else {
            if (m20472m(i10) && (c4587d == null || c4587d.f21890a != 0)) {
                LogUtil.m37974e("BNRoutePlanV2", "rp.dispatchMessage() cacheSession not found.");
            } else {
                synchronized (this.f21915l) {
                }
                for (C4587d c4587d2 : new HashMap(this.f21915l).values()) {
                    if (c4587d2 != null && c4587d2.m20449e() != null && c4587d2.m20449e().f21883p != null) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("BNRoutePlanV2", "rp.dispatchMessage() cacheSession. rid=" + c4587d2.m20449e().f21886s + ", rtype=" + i10 + ", stype=" + i11 + ", lisName=" + c4587d2.m20449e().f21883p.getName());
                        }
                        c4587d2.m20449e().f21883p.notifyRoutePlanMsg(i10, i11, c4587d, null);
                    }
                }
            }
            z10 = false;
        }
        ArrayList<AbstractC4584a> arrayList = new ArrayList();
        synchronized (this.f21916m) {
            arrayList.addAll(this.f21916m);
        }
        for (AbstractC4584a abstractC4584a : arrayList) {
            if (abstractC4584a != null && (!z10 || abstractC4584a.isPersist())) {
                abstractC4584a.notifyRoutePlanMsg(i10, i11, c4587d, (c4587d == null || c4587d.m20449e() == null) ? null : c4587d.m20449e().f21885r);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNRoutePlanV2", "rp.dispatchMessage() all. rtype=" + i10 + ", stype=" + i11 + ", lisName=" + abstractC4584a.getName() + ", listenerV2 = " + abstractC4584a);
                }
            }
        }
        if (c4587d != null) {
            m20467b(c4587d, i10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    private void m20457a(int i10, int i11) {
        String strValueOf;
        if (i10 == 18) {
            strValueOf = "算路二片成功";
        } else if (i10 == 49) {
            strValueOf = "算路多结果成功";
        } else if (i10 == 65) {
            strValueOf = "行中偏航成功";
        } else if (i10 == 67) {
            strValueOf = "行前偏航成功";
        } else if (i10 == 145) {
            strValueOf = "同步操作";
        } else if (i10 == 81) {
            strValueOf = "路况更新成功";
        } else if (i10 == 82) {
            strValueOf = "路况更新失败";
        } else if (i10 == 177) {
            strValueOf = "天气数据更新成功";
        } else if (i10 == 178) {
            strValueOf = "天气数据更新失败";
        } else if (i10 == 1) {
            strValueOf = "算路开始";
        } else if (i10 == 2) {
            strValueOf = "算路一片成功";
        } else if (i10 == 3) {
            strValueOf = "算路失败（上层）";
        } else if (i10 != 4) {
            switch (i10) {
                case 4097:
                    strValueOf = "算路一片pb解析成功";
                    break;
                case 4098:
                    strValueOf = "算路一片pb解析失败";
                    break;
                case 4099:
                    strValueOf = "算路二片pb解析成功";
                    break;
                case 4100:
                    strValueOf = "算路二片pb解析失败";
                    break;
                case 4101:
                    strValueOf = "行中偏航pb解析成功";
                    break;
                case 4102:
                    strValueOf = "行中偏航pb解析失败";
                    break;
                case 4103:
                    strValueOf = "行前偏航pb解析成功";
                    break;
                case 4104:
                    strValueOf = "行前偏航pb解析失败";
                    break;
                default:
                    switch (i10) {
                        case 4107:
                            strValueOf = "算路多结果pb解析成功";
                            break;
                        case 4108:
                            strValueOf = "算路多结果pb解析失败";
                            break;
                        case 4109:
                            strValueOf = "天气pb解析成功";
                            break;
                        case 4110:
                            strValueOf = "天气pb解析失败";
                            break;
                        default:
                            strValueOf = String.valueOf(i10);
                            break;
                    }
                    break;
            }
        } else {
            strValueOf = "算路失败（引擎/服务）";
        }
        C7411b.m39083r().m39086a("20.0.2.10", strValueOf, String.valueOf(i11));
    }

    /* JADX INFO: renamed from: a */
    private boolean m20461a(C4587d c4587d, int i10) {
        if (c4587d == null) {
            return false;
        }
        if (c4587d.m20449e() != null && i10 != 18 && i10 != 19 && i10 != 49 && i10 != 97 && i10 != 98) {
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4 || i10 == 5) {
                }
            } else if (c4587d.m20449e().f21874g == 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m20483a(Handler handler) {
        C4587d c4587d;
        boolean z10 = false;
        if (handler == null) {
            LogUtil.m37974e("BNRoutePlanV2", "rp.dispatchMessage() removeRequestByHandler, return for handler=null");
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "rp.dispatchMessage() removeRequestByHandler, handler=" + handler.hashCode());
        }
        if (!C4820j.m21710e() && (c4587d = this.f21914k) != null && c4587d.m20449e() != null && this.f21914k.m20449e().f21884q != null && this.f21914k.m20449e().f21884q == handler) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoutePlanV2", "rp.dispatchMessage() remove mProcessingSession ");
            }
            this.f21914k.m20449e().f21883p = null;
            this.f21914k.m20449e().f21884q = null;
            z10 = true;
        }
        synchronized (this.f21915l) {
        }
        for (C4587d c4587d2 : new HashMap(this.f21915l).values()) {
            if (c4587d2 != null && c4587d2.m20449e() != null && c4587d2.m20449e().f21884q != null && c4587d2.m20449e().f21884q == handler) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNRoutePlanV2", "rp.dispatchMessage() remove map. id=" + c4587d2.f21890a);
                }
                c4587d2.m20449e().f21883p = null;
                c4587d2.m20449e().f21884q = null;
                m20495d(c4587d2.f21890a);
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m20484a(C4585b c4585b) {
        return m20485a(c4585b, true);
    }

    /* JADX INFO: renamed from: a */
    public boolean m20485a(C4585b c4585b, boolean z10) {
        return m20459a(c4585b, z10, true);
    }

    /* JADX INFO: renamed from: a */
    private boolean m20459a(C4585b c4585b, boolean z10, boolean z11) {
        boolean zM20470c = m20470c(c4585b);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f21920q != null) {
            C7300y.f34846a.m38328a(this.f21920q);
        }
        boolean zM23207a = C5044f.m23195c().f24136k0.m23207a(c4585b.f21873f);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoutePlanV2", "calcRouteV2 --> timeStamp = " + jCurrentTimeMillis + ", myLocNotAvailable = " + zM20470c + ", isWaitLoc = " + zM23207a + ", request = " + c4585b);
        }
        if (zM23207a && zM20470c) {
            this.f21920q = new a(jCurrentTimeMillis, c4585b, z11);
            C4582f.m20415b(true);
            m20486a(new C4587d(c4585b), 1, 0);
            C7300y.f34846a.m38329a(this.f21920q, C5044f.m23195c().f24136k0.m23208b());
            return true;
        }
        return m20460a(c4585b, z10, z11, false);
    }

    /* JADX INFO: renamed from: a */
    private boolean m20463a(RoutePlanNode routePlanNode) {
        if (routePlanNode == null || !TextUtils.equals("我的位置", routePlanNode.getName())) {
            return false;
        }
        GeoPoint geoPoint = routePlanNode.mGeoPoint;
        if (geoPoint == null || !geoPoint.isValid()) {
            return true;
        }
        double latitudeE6 = ((double) routePlanNode.mGeoPoint.getLatitudeE6()) / 100000.0d;
        double longitudeE6 = ((double) routePlanNode.mGeoPoint.getLongitudeE6()) / 100000.0d;
        return latitudeE6 <= 1.0d && latitudeE6 >= -1.0d && longitudeE6 <= 1.0d && longitudeE6 >= -1.0d;
    }

    /* JADX INFO: renamed from: a */
    private boolean m20464a(ArrayList<RoutePlanNode> arrayList) {
        boolean zM20465a;
        if (this.f21914k.m20449e().f21885r.containsKey("fixCalcNode") && this.f21914k.m20449e().f21885r.getBoolean("fixCalcNode")) {
            zM20465a = m20468b(arrayList);
        } else {
            zM20465a = m20465a(arrayList, m20471l(this.f21914k.m20449e().f21873f), this.f21914k.m20449e().f21873f);
        }
        if (!zM20465a) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38104a("calcRouteAfterNetworkingConfirm setDestsPos fail from navi.");
            }
            m20486a(this.f21914k, 3, 5052);
            InterfaceC4581e.c cVar = new InterfaceC4581e.c();
            cVar.f21857a = 5052;
            cVar.f21858b = C4579c.m20396b(5052);
            notifyObservers(1, 6, cVar);
            C7409u.m39052u().m39064g(5052);
        }
        return zM20465a;
    }

    /* JADX INFO: renamed from: a */
    public void m20478a(Bundle bundle) {
        int iM20489b = m20489b(bundle);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "putCommuteABCategoryIntoExtraBundle --> ret = " + iM20489b);
        }
        C7411b.m39083r().m39087a("9.8", String.valueOf(iM20489b), null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX INFO: renamed from: a */
    private int m20454a(int i10, boolean z10, String str) {
        int i11;
        boolean z11;
        String str2;
        int iCalcRouteWithPB;
        com.baidu.platform.comapi.basestruct.GeoPoint mapCenter;
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("calcRouteInner() hasMrsl=");
            sb2.append(z10);
            sb2.append(", usReqRouteCnt=");
            i11 = i10;
            sb2.append(i11);
            sb2.append(", mrsl=");
            sb2.append(str);
            sb2.append(", time=");
            sb2.append(SystemClock.elapsedRealtime());
            LogUtil.m37974e("BNRoutePlanV2", sb2.toString());
        } else {
            i11 = i10;
        }
        if (this.f21914k == null) {
            return -1;
        }
        if (C4666b.m20987Y()) {
            InterfaceC4578b interfaceC4578b = this.f21919p;
            if (interfaceC4578b != null) {
                m20507j(interfaceC4578b.mo20387a());
            }
            BNRouteGuider.getInstance().setGuideEndType(this.f21911h);
            m20503h(0);
        }
        String strM21059g = C4666b.m21059g();
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoutePlanV2", "bdussInfo = " + strM21059g);
        }
        if (!TextUtils.isEmpty(strM21059g)) {
            BNRoutePlaner.getInstance().m20354b("bduss=" + strM21059g);
        } else {
            BNRoutePlaner.getInstance().m20354b("bduss=");
        }
        if (C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            m20509k(3);
        } else {
            m20509k(1);
        }
        LogUtil.m37974e("BNRoutePlanV2", "calcRouteInner. mCalcPrefCarNo = " + this.f21914k.m20449e().f21879l);
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoutePlanV2", "calcRouteInner --> mGuidanceControl is null!!!");
            }
            return -1;
        }
        Bundle bundle = this.f21914k.m20449e().f21887t;
        if (LogUtil.LOGGABLE) {
            StringBuilder sb3 = new StringBuilder("calcRouteInner mVehicleCache:");
            sb3.append(this.f21917n);
            sb3.append(", mSubVehicleCache:");
            sb3.append(this.f21918o);
            sb3.append(", localRouteCarInfo:");
            sb3.append(bundle != null ? bundle.toString() : "null");
            LogUtil.m37974e("BNRoutePlanV2", sb3.toString());
        }
        boolean localRouteCarInfoFromBundle = jNIGuidanceControl.setLocalRouteCarInfoFromBundle(this.f21917n, this.f21918o, bundle);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "SetLocalRouteCarInfo result:" + localRouteCarInfoFromBundle);
            LogUtil.m37974e("BNRoutePlanV2", "calcRouteInner entry=" + this.f21914k.m20449e().f21873f + ", prefer=" + this.f21914k.m20449e().f21871d);
        }
        if (f21902s) {
            f21902s = false;
        }
        C7405r.m39028a(0, "sdk_start_lib_routeplan", System.currentTimeMillis());
        C6433a.m31364m().m31381l();
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("start CalcRoute");
        }
        m20499f(this.f21914k.m20449e().f21873f);
        if (this.f21914k.m20449e().f21885r == null) {
            this.f21914k.m20449e().f21885r = new Bundle();
        }
        Bundle bundle2 = this.f21914k.m20449e().f21885r;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "calcRouteInner() --> extraData = " + bundle2);
        }
        if (bundle2 != null) {
            if (!bundle2.containsKey("restore_dest_cal")) {
                bundle2.putBoolean("restore_dest_cal", false);
            }
            if (C4820j.m21710e() && (mapCenter = MapInfoProvider.getMapInfo().getMapCenter()) != null) {
                bundle2.putBoolean("isGlobal", C4666b.m21015a(mapCenter.getLongitude(), mapCenter.getLatitude(), 0));
            }
            if (!bundle2.containsKey("subTypeBybaseline")) {
                bundle2.putInt("subTypeBybaseline", 0);
            }
            if (bundle2.containsKey(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_MRSL)) {
                this.f21914k.m20449e().f21877j = true;
                this.f21914k.m20449e().f21878k = bundle2.getString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_MRSL);
            }
            m20469c(bundle2);
            bundle2.putIntArray("viasPreferBundle", this.f21914k.m20452h());
        }
        m20478a(bundle2);
        if (LogUtil.LOGGABLE && this.f21914k.m20449e() != null) {
            LogUtil.autoCheck("calRoute", this.f21914k.m20449e().m20438p());
        }
        if (!this.f21914k.m20449e().f21885r.containsKey(BNaviCommonParams.RoutePlanKey.VEHICLE_TYPE)) {
            this.f21914k.m20449e().f21885r.putInt(BNaviCommonParams.RoutePlanKey.VEHICLE_TYPE, this.f21917n);
        }
        String strM20424b = this.f21914k.m20449e().m20424b();
        if (!TextUtils.isEmpty(strM20424b)) {
            this.f21914k.m20449e().f21885r.putString("client_info", strM20424b);
        }
        if (TextUtils.isEmpty(strM20424b)) {
            strM20424b = "{}";
        }
        m20458a(strM20424b);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "extraData =" + this.f21914k.m20449e().f21885r.toString());
        }
        if (this.f21914k.m20449e().f21875h != 1) {
            LogUtil.m37974e("BNRoutePlanV2", "calcRouteInner. not with pb.");
            z11 = false;
            iCalcRouteWithPB = jNIGuidanceControl.calcRoute(this.f21914k.m20449e().f21871d, this.f21914k.m20449e().f21872e, i11, this.f21914k.m20449e().f21880m, this.f21914k.m20449e().f21881n, this.f21914k.m20449e().f21877j, this.f21914k.m20449e().f21878k, this.f21914k.m20449e().f21874g, this.f21914k.m20449e().f21873f, f21903t, this.f21914k.m20449e().m20425c(), this.f21914k.m20449e().f21885r.getString("convoyId"), C4666b.m20973K(), this.f21914k.m20449e().m20434l(), this.f21914k.m20449e().m20432j(), this.f21914k.m20449e().m20431i(), this.f21914k.m20449e().m20426d(), this.f21914k.m20449e().f21885r);
            str2 = "subTypeBybaseline";
        } else {
            z11 = false;
            str2 = "subTypeBybaseline";
            LogUtil.m37974e("BNRoutePlanV2", "calcRouteInner. with pb.");
            iCalcRouteWithPB = jNIGuidanceControl.calcRouteWithPB(this.f21914k.m20449e().m20429g(), this.f21914k.m20449e().m20430h(), this.f21914k.m20449e().f21871d, this.f21914k.m20449e().f21885r, this.f21914k.m20449e().m20428f(), this.f21914k.m20449e().f21873f);
        }
        if (f21903t) {
            f21903t = z11;
        }
        if (bundle2 != 0 && bundle2.getInt(str2, -1) == 0) {
            Throwable th2 = new Throwable();
            StackTraceElement[] stackTrace = th2.getStackTrace();
            StringBuilder sb4 = new StringBuilder();
            if (stackTrace != null) {
                sb4.append("printCallStack --> ");
                sb4.append(th2.getMessage());
                sb4.append("\n----------start----------\n");
                for (?? r10 = z11; r10 < stackTrace.length; r10++) {
                    sb4.append("        at ");
                    sb4.append(stackTrace[r10].getClassName());
                    sb4.append(".");
                    sb4.append(stackTrace[r10].getMethodName());
                    sb4.append("(");
                    sb4.append(stackTrace[r10].getFileName());
                    sb4.append(SystemInfoUtil.COLON);
                    sb4.append(stackTrace[r10].getLineNumber());
                    sb4.append(")\n");
                }
                sb4.append("--------end---------");
            }
            EnumC7268i.ROUTE_PLAN.m38105a("calRouteprintCallStack", sb4.toString());
        }
        return iCalcRouteWithPB;
    }

    /* JADX INFO: renamed from: a */
    private int m20455a(RoutePlanNode routePlanNode, boolean z10, int i10) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "setStartPosV2 --> mGuidanceControl = " + this.f21906c + "\n       start = " + routePlanNode + "\n       isFromNavEntry" + z10 + "\n       entry" + i10);
        }
        if (jNIGuidanceControl == null) {
            return 5090;
        }
        if (routePlanNode == null) {
            return 5091;
        }
        String str = routePlanNode.mName;
        if (str != null) {
            if (str.equals("我的位置")) {
                C7409u.m39052u().f35513G = routePlanNode.mSensorAngle >= LlmConfig.TEMPERATURE_MIN ? 1 : 0;
            } else {
                C7409u.m39052u().f35513G = 2;
            }
        }
        LogUtil.m37974e("BNRoutePlanV2", "setStartPos. mHasSensor = " + C7409u.m39052u().f35513G);
        C7409u.m39052u().f35508B = routePlanNode.mFrom;
        C7409u.m39052u().f35509C = m20456a(routePlanNode.mTimestamp);
        int i11 = routePlanNode.mLocType;
        if (i11 == 1) {
            C7409u.m39052u().f35512F = 1;
        } else if (i11 == 2) {
            C7409u.m39052u().f35512F = 2;
        } else if (i11 == 3) {
            C7409u.m39052u().f35512F = 3;
        } else {
            C7409u.m39052u().f35512F = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC4578b interfaceC4578b = this.f21919p;
        if (interfaceC4578b != null) {
            interfaceC4578b.mo20392b();
        }
        LogUtil.m37974e("BNRoutePlaner startRecordStarInfos cost :", String.valueOf((System.currentTimeMillis() - jCurrentTimeMillis) / 1000));
        LogUtil.m37974e("SetStartPos: fAltitude:", String.valueOf(routePlanNode.mAltitude));
        LogUtil.m37974e("is GPSLocation:", String.valueOf(routePlanNode.mLocType == 1));
        if (z10) {
            return jNIGuidanceControl.setStartPosNavComeFrom(routePlanNode, i10);
        }
        return jNIGuidanceControl.setStartPosNav(routePlanNode);
    }

    /* JADX INFO: renamed from: a */
    private boolean m20465a(ArrayList<RoutePlanNode> arrayList, boolean z10, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanV2", "setDestsPosV2 --> mGuidanceControl = " + this.f21906c + "\n       array = " + arrayList + "\n       isFromNavEntry" + z10 + "\n       entry" + i10);
        }
        if (this.f21906c == null || arrayList == null || arrayList.size() == 0) {
            return false;
        }
        try {
            RoutePlanNode routePlanNode = arrayList.get(arrayList.size() - 1);
            if (routePlanNode != null) {
                C7409u.m39052u().f35510D = routePlanNode.mFrom;
                C7409u.m39052u().f35511E = m20456a(routePlanNode.mTimestamp);
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38108a("setDestsPosV2 statistic exception", e10);
            }
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (z10) {
            return jNIGuidanceControl.setDestsPosNavComeFrom(arrayList, i10);
        }
        return jNIGuidanceControl.setDestsPosNav(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m20482a(boolean z10) {
        if (this.f21906c == null || !C5098a.m23421a()) {
            return;
        }
        this.f21906c.enableRoadCondition(z10);
    }

    /* JADX INFO: renamed from: a */
    public int m20476a(int i10) {
        C4587d c4587d = this.f21914k;
        if (c4587d != null && c4587d.m20449e() != null && this.f21914k.m20449e().m20435m() == i10) {
            return this.f21914k.m20449e().f21871d;
        }
        InterfaceC4578b interfaceC4578b = this.f21919p;
        if (interfaceC4578b != null) {
            return interfaceC4578b.mo20391b(i10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public void m20477a() {
        C4587d c4587d;
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f == null || (c4587d = this.f21914k) == null) {
            return;
        }
        c4927f.m22495b((ArrayList<RoutePlanNode>) c4587d.f21892c);
        c4927f.m22496c();
    }

    /* JADX INFO: renamed from: a */
    private void m20458a(String str) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNRoutePlanV2", "setClientInfo --> mGuidanceControl = null");
                return;
            }
            return;
        }
        jNIGuidanceControl.setClientInfo(str);
    }

    /* JADX INFO: renamed from: a */
    private String m20456a(long j10) {
        if (j10 <= 0) {
            return "null";
        }
        try {
            return this.f21905b.format(new Date(j10));
        } catch (Exception unused) {
            return "null";
        }
    }
}
