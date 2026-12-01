package com.baidu.navisdk.p159ui.routeguide.control;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.location.LocationConst;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4350h;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.AbstractC4922a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.asr.C4977g;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.pronavi.model.C5250f;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6855a0;
import com.baidu.navisdk.p159ui.routeguide.model.C6943n;
import com.baidu.navisdk.p159ui.routeguide.model.C6951v;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.util.MD5;
import com.umeng.analytics.pro.C11869f;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p765yn.C20807v;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C6806g {

    /* JADX INFO: renamed from: b */
    private static String f32248b;

    /* JADX INFO: renamed from: c */
    private static boolean f32249c;

    /* JADX INFO: renamed from: d */
    private static boolean f32250d;

    /* JADX INFO: renamed from: f */
    private static RoutePlanNode f32252f;

    /* JADX INFO: renamed from: g */
    private static RoutePlanNode f32253g;

    /* JADX INFO: renamed from: h */
    private static int f32254h;

    /* JADX INFO: renamed from: i */
    private static RoutePlanNode f32255i;

    /* JADX INFO: renamed from: j */
    private static String f32256j;

    /* JADX INFO: renamed from: k */
    private static boolean f32257k;

    /* JADX INFO: renamed from: m */
    private static volatile boolean f32259m;

    /* JADX INFO: renamed from: a */
    public static final C6806g f32247a = new C6806g();

    /* JADX INFO: renamed from: e */
    private static boolean f32251e = true;

    /* JADX INFO: renamed from: l */
    private static Handler f32258l = new a();

    /* JADX INFO: renamed from: n */
    private static AbstractC4584a f32260n = new b();

    /* JADX INFO: renamed from: o */
    private static final AbstractHandlerC4544d f32261o = new c();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.g$a */
    public static final class a extends HandlerC7426a {
        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            Object obj;
            message.getClass();
            if (message.what == 1001 && C6806g.f32259m && (obj = message.obj) != null && (obj instanceof RoutePlanNode)) {
                C6806g.f32247a.m34448a((RoutePlanNode) obj, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.g$b */
    public static final class b extends AbstractC4584a {
        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return null;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 65) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveApproachParkController", "YAWING_SUCCESS----");
                }
                C6806g.f32247a.m34478a(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.g$c */
    public static final class c extends AbstractHandlerC7427b {
        public c() {
            super("mRoutePlanResultHandler");
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4099);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            message.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "mRoutePlanResultHandler message's what is " + message.what + ", arg1=" + message.arg1 + ", arg2=" + message.arg2 + ", showRoutePlanTip==" + C6806g.f32249c);
            }
            if (message.what == 4099 && message.arg1 == 0) {
                Bundle bundle = new Bundle();
                BNRoutePlaner.getInstance().m20338a(new ArrayList<>(), bundle);
                if (bundle.containsKey("unRoutePlanID")) {
                    if (C6806g.f32254h == bundle.getInt("unRoutePlanID")) {
                        C6806g c6806g = C6806g.f32247a;
                        if (c6806g.m34487d() && c6806g.m34485c() == null) {
                            c6806g.m34482b(C6806g.f32253g);
                        }
                        c6806g.m34480b(1);
                        C6813d.m34556K().m34622d(!c6806g.m34487d());
                        if (C6806g.f32249c) {
                            C6823s.m34780f0().m34854a("已为您规划到推荐车位的路线", true);
                            C6806g.f32249c = false;
                        }
                    }
                }
            }
            C7439b.m39159b(this);
        }
    }

    private C6806g() {
    }

    /* JADX INFO: renamed from: a */
    private final HashMap<String, String> m34446a(String str, int i10, int i11) {
        HashMap<String, String> mapM38524a = C7325a.m38524a();
        String str2 = m34488e() ? "navi_newenergy" : "navi_service";
        mapM38524a.getClass();
        mapM38524a.put("uid", str);
        mapM38524a.put("from", str2);
        if (TextUtils.isEmpty(f32248b)) {
            f32249c = false;
        } else {
            f32249c = true;
            mapM38524a.put("indoorpark_ext", f32248b);
        }
        C4906l c4906lM38701c = C7359a.m38638j().m38701c();
        if (c4906lM38701c != null) {
            Bundle bundleM38260b = C7286r.m38260b(c4906lM38701c.f23359b, c4906lM38701c.f23358a);
            double d10 = bundleM38260b.getDouble("MCx_D", 0.0d);
            double d11 = bundleM38260b.getDouble("MCy_D", 0.0d);
            String plainString = new BigDecimal(String.valueOf(d10)).toPlainString();
            String plainString2 = new BigDecimal(String.valueOf(d11)).toPlainString();
            mapM38524a.put("start_x", plainString);
            mapM38524a.put("start_y", plainString2);
            if (i11 == 1 && !TextUtils.isEmpty(c4906lM38701c.f23373p)) {
                mapM38524a.put("start_floor", "" + c4906lM38701c.f23373p);
            }
        }
        AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
        if (abstractC4922aM22466a == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
            return null;
        }
        RoutePlanNode routePlanNodeM22508g = ((C4927f) abstractC4922aM22466a).m22508g();
        if (routePlanNodeM22508g != null) {
            Bundle bundleM38262c = C7286r.m38262c(routePlanNodeM22508g.getLongitudeE6(), routePlanNodeM22508g.getLatitudeE6());
            double d12 = bundleM38262c.getDouble("MCx_D", 0.0d);
            double d13 = bundleM38262c.getDouble("MCy_D", 0.0d);
            String plainString3 = new BigDecimal(String.valueOf(d12)).toPlainString();
            String plainString4 = new BigDecimal(String.valueOf(d13)).toPlainString();
            mapM38524a.put("end_x", plainString3);
            mapM38524a.put("end_y", plainString4);
            if (!TextUtils.isEmpty(routePlanNodeM22508g.mFloorId)) {
                mapM38524a.put("end_floor", routePlanNodeM22508g.mFloorId);
            }
            Bundle bundle = new Bundle();
            BNRouteGuider.getInstance().getRouteInfoInUniform(38, bundle);
            Bundle bundleM38260b2 = C7286r.m38260b(bundle.getDouble("x", 0.0d), bundle.getDouble("y", 0.0d));
            double d14 = bundleM38260b2.getDouble("MCx_D", 0.0d);
            double d15 = bundleM38260b2.getDouble("MCy_D", 0.0d);
            String plainString5 = new BigDecimal(String.valueOf(d14)).toPlainString();
            String plainString6 = new BigDecimal(String.valueOf(d15)).toPlainString();
            mapM38524a.put("guide_x", plainString5);
            mapM38524a.put("guide_y", plainString6);
        }
        mapM38524a.put("req_distanc", "200");
        mapM38524a.put("req_indoor", "" + i11);
        Bundle bundle2 = new Bundle();
        boolean indoorCrossFloorYawInfo = JNIGuidanceControl.getInstance().getIndoorCrossFloorYawInfo(bundle2);
        if (!indoorCrossFloorYawInfo) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "getReqParams->getIndoorCrossFloorYawInfo false");
            }
        }
        if (indoorCrossFloorYawInfo) {
            String string = bundle2.getString("sessionId");
            if (!TextUtils.isEmpty(string)) {
                mapM38524a.put("session_id", string);
            }
        }
        if (!C4820j.m21710e()) {
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null && !TextUtils.isEmpty(interfaceC4704lM21161k.mo19959S())) {
                mapM38524a.put("cloud_token", interfaceC4704lM21161k.mo19959S());
            }
            mapM38524a.put("cloud_sdk_service", "lbs_navsdk_mini");
            mapM38524a.put("from", "lbs_navsdk_mini");
        }
        return mapM38524a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m34459c(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.getInt("errno") != 0 || (jSONObject = jSONObject2.getJSONObject("data")) == null) {
                return;
            }
            jSONObject.getString(TextBundle.TEXT_ENTRY);
            jSONObject.getString("tts");
            String string = jSONObject.getString("park_uid");
            List<C5250f> listM24896a = C5250f.m24896a(jSONObject.getJSONArray("regions"));
            listM24896a.getClass();
            C6855a0 c6855a0 = new C6855a0();
            C5466i c5466iM37233a = C6784b.m34169g0().m34235l().m37233a();
            string.getClass();
            C5249e c5249eM26467a = c5466iM37233a.m26467a(string);
            if (c5249eM26467a == null || listM24896a.isEmpty()) {
                return;
            }
            m34453a(String.valueOf(c5249eM26467a.m24880j()), listM24896a);
            c6855a0.m35430a(c5249eM26467a, listM24896a);
            C6815k.m34664g().m34667a(c6855a0);
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                e10.printStackTrace();
                enumC7268i.m38116c("RGArriveApproachParkController", "handleServiceAreaZoneInfoResponse-> exception! e = " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m34462d(String str) {
        HashMap<String, String> mapM38524a = C7325a.m38524a();
        mapM38524a.getClass();
        Bundle bundle = new Bundle();
        BNRoutePlaner.getInstance().m20357d(bundle);
        String string = bundle.getString(C11869f.f67403aC);
        if (!TextUtils.isEmpty(string)) {
            string.getClass();
            mapM38524a.put("sessionid", string);
        }
        mapM38524a.put("uid", str);
        String strM21059g = C4666b.m21059g();
        if (!TextUtils.isEmpty(strM21059g)) {
            strM21059g.getClass();
            mapM38524a.put("bduss", strM21059g);
        }
        boolean zM34488e = m34488e();
        mapM38524a.put("source", zM34488e ? "navi_newenergy" : "navi_epilogue");
        String strM38534b = C7326b.m38528d().m38534b("BNNavigationInformationBoard");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "requestRemainStall->url:" + strM38534b);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "requestRemainStall->params:" + mapM38524a);
        }
        C7328b.m38537a().mo18692a(strM38534b, mapM38524a, new f(zM34488e), null);
    }

    /* JADX INFO: renamed from: e */
    private final void m34464e(RoutePlanNode routePlanNode) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "requestNewStall node = " + routePlanNode + " ,mCurRoutePlanNode = " + f32255i);
        }
        Message messageObtainMessage = f32258l.obtainMessage(1001);
        messageObtainMessage.getClass();
        if (routePlanNode == null) {
            routePlanNode = f32255i;
        }
        messageObtainMessage.obj = routePlanNode;
        if (routePlanNode != null) {
            f32258l.sendMessageDelayed(messageObtainMessage, 60000L);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m34465f(RoutePlanNode routePlanNode) {
        HashMap<String, String> mapM38524a = C7325a.m38524a();
        mapM38524a.getClass();
        routePlanNode.getClass();
        mapM38524a.put("uid", routePlanNode.getUID());
        mapM38524a.put("from", MapItem.KEY_IS_MAP_ITEM);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "requestServiceAreaZoneInfo->params:" + mapM38524a);
        }
        String strM38534b = C7326b.m38528d().m38534b("HighwayServicePartition");
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "requestServiceAreaZoneInfo->url:" + strM38534b);
        }
        C7328b.m38537a().mo18692a(strM38534b, mapM38524a, new g(), null);
    }

    /* JADX INFO: renamed from: m */
    private final boolean m34471m() {
        int iM34243t = C6784b.m34169g0().m34243t();
        boolean zMo21373f = C5369b.m25766i().mo21373f();
        boolean zM34175E = C6784b.m34169g0().m34175E();
        boolean zM22784a = C4977g.m22784a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "sceneType -> " + iM34243t + ", isCar = " + zMo21373f + ", isFromCarLink = " + zM34175E + ", isOffLineMode = " + zM22784a);
        }
        return (!zMo21373f || zM34175E || zM22784a) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    private final void m34472n() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "stopLoopStall");
        }
        f32259m = false;
        f32258l.removeMessages(1001);
    }

    /* JADX INFO: renamed from: b */
    public final void m34481b(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "onArriveApproachNodeNear--> index = " + i10 + ", arriveNodeType = " + i11);
        }
        f32253g = null;
        m34480b(0);
        Bundle bundle = new Bundle();
        if (!JNIGuidanceControl.getInstance().getViaPoint(i10, bundle)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "handleArriveViaReminderMsg: Error --> GetViaPoint returns false");
                return;
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "onArriveApproachNodeNear: index --> " + i10 + ", bundle: " + bundle);
        }
        double d10 = bundle.getDouble("x");
        double d11 = ComplexPt.TEN_THOUSAND;
        GeoPoint geoPoint = new GeoPoint((int) (d10 * d11), (int) (bundle.getDouble("y") * d11));
        EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
        if (enumC5120b.m23676c(geoPoint)) {
            C5119a c5119aM23670b = enumC5120b.m23670b(geoPoint);
            if (c5119aM23670b != null) {
                c5119aM23670b.setPoiType(i11);
                int parkType = c5119aM23670b.getParkType();
                String uid = c5119aM23670b.getUID();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveApproachParkController", "onArriveOutdoorDestNear-> IndoorParkType=" + parkType + ", uid=" + uid);
                }
                f32250d = false;
                m34461d(c5119aM23670b);
                return;
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "onArriveApproachNodeNear: isViaNode --> false");
        }
        RoutePlanNode routePlanNodeM34458c = m34458c(i10, i11);
        if (routePlanNodeM34458c == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "onArriveApproachNodeNear: isEndNode --> false");
            }
        } else {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "onArriveApproachNodeNear-> uid=" + routePlanNodeM34458c.getUID());
            }
            f32250d = true;
            m34461d(routePlanNodeM34458c);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m34490g() {
        f32252f = null;
        BNRoutePlaner.getInstance().m20481a(f32260n, true);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.g$f */
    public static final class f extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f32265a;

        public f(boolean z10) {
            this.f32265a = z10;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("requestRemainStall->onFailure ,statusCode + ");
                sb2.append(i10);
                sb2.append("responseString=");
                sb2.append(str);
                sb2.append(',');
                sb2.append(th2 != null ? th2.toString() : null);
                enumC7268i.m38122e("RGArriveApproachParkController", sb2.toString());
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "requestRemainStall-> onSuccess! responseString = " + str + ", isTesla = " + this.f32265a);
            }
            C6806g.f32247a.m34457b(str, this.f32265a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.g$g */
    public static final class g extends AbstractC7333g {
        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("requestServiceAreaZoneInfo->onFailure ,statusCode + ");
                sb2.append(i10);
                sb2.append("responseString=");
                sb2.append(str);
                sb2.append(',');
                sb2.append(th2 != null ? th2.toString() : null);
                enumC7268i.m38122e("RGArriveApproachParkController", sb2.toString());
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "requestServiceAreaZoneInfo-> onSuccess! responseString = " + str);
            }
            C6806g.f32247a.m34459c(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.g$e */
    public static final class e extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f32263a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoutePlanNode f32264b;

        public e(boolean z10, RoutePlanNode routePlanNode) {
            this.f32263a = z10;
            this.f32264b = routePlanNode;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "requestParkingRecommend-> onSuccess! responseString = " + str);
            }
            if (!C6806g.f32257k) {
                C6806g c6806g = C6806g.f32247a;
                boolean z10 = this.f32263a;
                c6806g.m34454a(str, !z10, this.f32264b, z10);
            } else {
                C6806g.f32257k = false;
                boolean z11 = this.f32263a;
                if (z11) {
                    C6806g.f32247a.m34454a(str, !z11, this.f32264b, z11);
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("requestParkingRecommend->onFailure ,statusCode + ");
                sb2.append(i10);
                sb2.append("responseString=");
                sb2.append(str);
                sb2.append(',');
                sb2.append(th2 != null ? th2.toString() : null);
                enumC7268i.m38122e("RGArriveApproachParkController", sb2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m34488e() {
        boolean z10 = JNIGuidanceControl.getInstance().getNewEnergyType() == 1;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "isTeslaNewEnergy-> " + z10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.g$d */
    public static final class d extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RoutePlanNode f32262a;

        public d(RoutePlanNode routePlanNode) {
            this.f32262a = routePlanNode;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "requestIndoorParkInfo->onFailure ,statusCode + " + i10 + "responseString=" + str + ',' + th2);
            }
            LogUtil.out("RGArriveApproachParkController", "requestIndoorParkInfo->onFailure ,statusCode + " + i10 + "responseString=" + str + ',' + th2);
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "requestIndoorParkInfo-> onSuccess! responseString = " + str);
            }
            LogUtil.out("RGArriveApproachParkController", "requestIndoorParkInfo-> onSuccess! responseString = " + str);
            C6806g.f32247a.m34454a(str, false, this.f32262a, false);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m34489f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "onIndoorCrossFloorYaw mCurRoutePlanNode = " + f32255i);
        }
        if (f32255i != null) {
            f32257k = true;
            m34472n();
            m34448a(f32255i, true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.g$h */
    public static final class h extends AbstractC4350h {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List<C5250f> f32266c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ JSONArray f32267d;

        /* JADX WARN: Multi-variable type inference failed */
        public h(List<? extends C5250f> list, JSONArray jSONArray) {
            this.f32266c = list;
            this.f32267d = jSONArray;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: a */
        public void mo19314a(String str, int i10) {
            super.mo19314a(str, i10);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "BNAsrSelectListener select index == " + i10);
            }
            if (i10 < 0 || i10 >= this.f32266c.size()) {
                return;
            }
            C6806g c6806g = C6806g.f32247a;
            c6806g.m34477a(this.f32266c.get(i10).m24897a());
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "selected indoorpark_ext == " + c6806g.m34479b());
            }
            C4338e.m19198E().m19236b(C4980b.m22799b("好的，将为您导航到" + this.f32266c.get(i10).m24901b() + "附近的停车位置"));
            C6815k.m34664g().m34669b(1011);
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: c */
        public void mo19315c() {
            super.mo19315c();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "BNAsrSelectListener cancel");
            }
            C6815k.m34664g().m34669b(1011);
            C4338e.m19198E().m19241d();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "BNAsrSelectListener stop");
            }
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            interfaceC4353k.getClass();
            C4354a c4354aMo19329a = interfaceC4353k.mo19329a("service_partition", this.f32267d);
            c4354aMo19329a.getClass();
            return c4354aMo19329a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final RoutePlanNode m34485c() {
        return f32252f;
    }

    /* JADX INFO: renamed from: c */
    private final RoutePlanNode m34458c(int i10, int i11) {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        BNRoutePlaner.getInstance().m20355c(arrayList);
        if (arrayList.size() != 2 || i10 != 0) {
            return null;
        }
        Bundle bundle = arrayList.get(arrayList.size() - 1);
        bundle.getClass();
        Bundle bundle2 = bundle;
        double d10 = bundle2.getDouble("x", 0.0d);
        double d11 = bundle2.getDouble("y", 0.0d);
        String string = bundle2.getString("uid", "");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "getEndNode --> x:" + d10 + ", y:" + d11 + ", uid:" + string);
        }
        double d12 = ComplexPt.TEN_THOUSAND;
        RoutePlanNode routePlanNode = new RoutePlanNode(new GeoPoint((int) (d10 * d12), (int) (d11 * d12)), 0, (String) null, (String) null, string);
        routePlanNode.setPoiType(i11);
        return routePlanNode;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m34487d() {
        return f32250d;
    }

    /* JADX INFO: renamed from: d */
    private final void m34461d(RoutePlanNode routePlanNode) {
        f32255i = routePlanNode;
        routePlanNode.getClass();
        String uid = routePlanNode.getUID();
        uid.getClass();
        HashMap<String, String> mapM34446a = m34446a(uid, 2, 0);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "requestIndoorParkInfo->params:" + mapM34446a);
        }
        String str = C7326b.m38528d().m38534b("ApproachNodeParkService") + "/parking/api/navi/rpbyparkbid";
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "requestIndoorParkInfo->url:".concat(str));
        }
        C7328b.m38537a().mo18692a(str, mapM34446a, new d(routePlanNode), null);
    }

    /* JADX INFO: renamed from: c */
    public final void m34486c(RoutePlanNode routePlanNode) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "startLoopRequestNewStall isLoopStall = " + f32259m);
        }
        m34472n();
        f32259m = true;
        m34464e(routePlanNode);
    }

    /* JADX INFO: renamed from: b */
    public final void m34484b(boolean z10) {
        f32250d = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m34482b(RoutePlanNode routePlanNode) {
        f32252f = routePlanNode;
    }

    /* JADX INFO: renamed from: b */
    public final void m34483b(String str) {
        f32256j = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m34479b() {
        return f32248b;
    }

    /* JADX INFO: renamed from: b */
    public final void m34480b(int i10) {
        JNIGuidanceControl.getInstance().setIndoorParkStatus(i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "setIndoorParkStatusToEngine-> stallTallType = " + i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m34457b(String str, boolean z10) {
        JSONObject jSONObject;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.getInt("errno") != 0 || (jSONObject = jSONObject2.getJSONObject("data")) == null) {
                return;
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("parking_info");
            if (jSONObject3 == null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveApproachParkController", "handleRemainStallResponse-> parkingInfo is null");
                    return;
                }
                return;
            }
            C6951v c6951v = new C6951v();
            c6951v.m36822a(jSONObject3, z10);
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGArriveApproachParkController", "handleRemainStallResponse-> RemainStall = " + c6951v);
            }
            if (!c6951v.m36828f()) {
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGArriveApproachParkController", "handleRemainStallResponse-> 当前终点不支持智能停车位导航");
                    return;
                }
                return;
            }
            if (c6951v.m36825c() == C6951v.f33818l.m36838a()) {
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGArriveApproachParkController", "hide by DYNAMIC_CLOSED");
                    return;
                }
                return;
            }
            if (m34488e()) {
                str2 = "已为您查询到剩余空闲超级充电桩" + c6951v.m36827e() + (char) 20010;
            } else {
                str2 = "已为您查询，终点空车位剩余" + c6951v.m36827e() + (char) 20010;
            }
            TTSPlayerControl.playTTS(str2, 1);
        } catch (Exception e10) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38117c()) {
                e10.printStackTrace();
                enumC7268i3.m38116c("RGArriveApproachParkController", "handleRemainStallResponse-> exception! e = " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m34477a(String str) {
        f32248b = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m34478a(boolean z10) {
        f32251e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m34476a(RoutePlanNode routePlanNode) {
        f32255i = routePlanNode;
    }

    /* JADX INFO: renamed from: a */
    public final void m34475a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "onApproachServiceAreaNodeNear--> index = " + i10 + ", arriveNodeType = " + i11);
        }
        f32248b = null;
        Bundle bundle = new Bundle();
        if (JNIGuidanceControl.getInstance().getViaPoint(i10, bundle)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "onApproachServiceAreaNodeNear: index --> " + i10 + ", bundle: " + bundle);
            }
            double d10 = bundle.getDouble("x");
            double d11 = ComplexPt.TEN_THOUSAND;
            int i12 = (int) (d10 * d11);
            int i13 = (int) (bundle.getDouble("y") * d11);
            GeoPoint geoPoint = new GeoPoint(i12, i13);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "onApproachServiceAreaNodeNear: x --> " + i12 + ", y: " + i13);
            }
            EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
            if (enumC5120b.m23676c(geoPoint)) {
                C5119a c5119aM23670b = enumC5120b.m23670b(geoPoint);
                if (c5119aM23670b != null) {
                    c5119aM23670b.setPoiType(i11);
                    int parkType = c5119aM23670b.getParkType();
                    String uid = c5119aM23670b.getUID();
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGArriveApproachParkController", "onApproachServiceAreaNodeNear 2km-> parkType=" + parkType + ", uid=" + uid);
                    }
                    m34465f(c5119aM23670b);
                    return;
                }
                return;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "onApproachServiceAreaNodeNear: isViaNode --> false");
            }
            RoutePlanNode routePlanNodeM34458c = m34458c(i10, i11);
            if (routePlanNodeM34458c != null) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveApproachParkController", "onApproachServiceAreaNodeNear-> uid=" + routePlanNodeM34458c + ".uid");
                }
                m34465f(routePlanNodeM34458c);
                return;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "onApproachServiceAreaNodeNear: isEndNode --> false");
                return;
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "handleArriveVia2kmReminderMsg: Error --> GetViaPoint returns false");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m34454a(String str, boolean z10, RoutePlanNode routePlanNode, boolean z11) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.getInt("errno") != 0 || (jSONObject = jSONObject2.getJSONObject("data")) == null) {
                return;
            }
            m34455a(jSONObject, z10, routePlanNode, z11);
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                e10.printStackTrace();
                enumC7268i.m38116c("RGArriveApproachParkController", "handleParkInfoResponse-> exception! e = " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m34453a(String str, List<? extends C5250f> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (C5250f c5250f : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", c5250f.m24901b());
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGArriveApproachParkController", "voiceSelectPartition 分区数据转换成json list失败");
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGArriveApproachParkController", "voiceSelectPartition list = " + jSONArray);
        }
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            String strM24901b = list.get(0).m24901b();
            if (list.size() > 1) {
                strM24901b = list.get(0).m24901b() + (char) 12289 + list.get(1).m24901b();
            }
            String str2 = "即将到达" + str + "，可点击" + strM24901b + "等为您开启停车位导航";
            if (!C4342i.m19272a()) {
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGArriveApproachParkController", "voiceSelectPartition BNAsrUtils.isAsrWork() false");
                }
                TTSPlayerControl.playTTS(str2, 1);
                return;
            }
            C4338e.m19198E().m19222a(new C4343a(str2, new h(list, jSONArray), false));
            return;
        }
        if (enumC7268i2.m38117c()) {
            enumC7268i2.m38116c("RGArriveApproachParkController", "service name为空");
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m34455a(JSONObject jSONObject, boolean z10, RoutePlanNode routePlanNode, boolean z11) throws Exception {
        C6943n c6943n = new C6943n();
        int i10 = jSONObject.getInt("type");
        int i11 = jSONObject.has("change") ? jSONObject.getInt("change") : 0;
        c6943n.m36665f(i10);
        c6943n.m36653b(i11);
        c6943n.m36649a(jSONObject);
        f32256j = jSONObject.toString();
        if (i10 == 1) {
            m34480b(1);
        } else if (i10 == 2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "parseStallData-> TYPE_STALL_RECOMMEND，oldStall=" + c6943n);
            }
            if (c6943n.m36667g() == null) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveApproachParkController", "parseStallData-> curStall == null!! return");
                    return;
                }
                return;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "parseStallData-> isLoopRequest = " + z10 + "，changeStall=" + c6943n.m36661e() + ", isIndoorCrossYaw=" + z11);
            }
            if ((z10 || z11) && c6943n.m36661e() == 1) {
                m34456a(c6943n, 2, routePlanNode);
            } else if (!z10 && !z11) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveApproachParkController", "parseStallData indoorpark_ext = " + f32248b);
                }
                if (TextUtils.isEmpty(f32248b)) {
                    TTSPlayerControl.playTTS(m34488e() ? "自动为您推荐可用特斯拉超级充电桩" : "自动为您推荐可用车位", 1);
                }
                m34456a(c6943n, 2, routePlanNode);
            }
        }
        if (c6943n.m36661e() == 1) {
            m34472n();
            return;
        }
        if (z10 || z11) {
            if (z10) {
                m34464e(routePlanNode);
            } else {
                m34486c(routePlanNode);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final boolean m34456a(C6943n c6943n, int i10, RoutePlanNode routePlanNode) {
        RGRoutePlanFunc rGRoutePlanFunc;
        C6943n.a aVarM36667g = c6943n.m36667g();
        aVarM36667g.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "changeIndoorParkStall-> stall = " + aVarM36667g.toString() + ", entry =" + i10);
        }
        GeoPoint geoPoint = new GeoPoint();
        geoPoint.setLatitudeE6(aVarM36667g.m36699d());
        geoPoint.setLongitudeE6(aVarM36667g.m36697c());
        if (!geoPoint.isValid()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "changeIndoorParkStall-> !gp.isValid , carGeoPt = " + geoPoint.toString());
            }
            return false;
        }
        if (!f32250d) {
            BNRoutePlaner.getInstance().m20503h(1);
            C5119a c5119aM23659a = EnumC5120b.INSTANCE.m23659a(routePlanNode);
            C5119a c5119a = new C5119a();
            if (c5119aM23659a != null) {
                c5119a.setName(aVarM36667g.m36689a());
                c5119a.setGeoPoint(geoPoint);
                c5119a.setUID(aVarM36667g.m36693b());
                c5119a.m23648c(IBNRouteResultManager.NearbySearchKeyword.Park);
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveApproachParkController", "changeIndoorParkStall-> 修改途径点为推荐车位重算路");
                }
                RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
                if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                    rGRoutePlanFunc.m28236a(c5119aM23659a, c5119a, 0);
                }
                f32254h = BNRoutePlaner.getInstance().m20375v();
                C7439b.m39156a(f32261o);
            }
        } else {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "changeIndoorParkStall-> 修改终点为推荐车位重算路");
            }
            AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
            if (abstractC4922aM22466a != null) {
                C4927f c4927f = (C4927f) abstractC4922aM22466a;
                RoutePlanNode routePlanNodeMo99640clone = c4927f.m22508g() != null ? c4927f.m22508g().mo99640clone() : null;
                RoutePlanNode routePlanNode2 = new RoutePlanNode(geoPoint, 8, aVarM36667g.m36689a(), (String) null, aVarM36667g.m36693b());
                C6813d.m34556K().m34611a(c6943n);
                routePlanNode2.mNodeType = 0;
                if (C6784b.m34169g0().m34238o().mo21282a(routePlanNode2, i10)) {
                    f32253g = routePlanNodeMo99640clone;
                    c6943n.m36646a(routePlanNodeMo99640clone);
                    f32254h = BNRoutePlaner.getInstance().m20375v();
                    C7439b.m39156a(f32261o);
                } else if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveApproachParkController", "changeDestByOnline-> false");
                }
                C6813d.m34556K().m34608D();
            } else {
                C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private final HashMap<String, String> m34447a(String str, boolean z10) {
        HashMap<String, String> mapM38524a = C7325a.m38524a();
        String str2 = m34488e() ? "navi_newenergy" : "navi_service";
        mapM38524a.getClass();
        mapM38524a.put("uid", str);
        mapM38524a.put("from", str2);
        if (!TextUtils.isEmpty(f32248b)) {
            f32249c = true;
            mapM38524a.put("indoorpark_ext", f32248b);
        } else {
            f32249c = false;
        }
        C4906l c4906lM38701c = C7359a.m38638j().m38701c();
        if (c4906lM38701c != null) {
            Bundle bundleM38260b = C7286r.m38260b(c4906lM38701c.f23359b, c4906lM38701c.f23358a);
            double d10 = bundleM38260b.getDouble("MCx_D", 0.0d);
            double d11 = bundleM38260b.getDouble("MCy_D", 0.0d);
            String plainString = new BigDecimal(String.valueOf(d10)).toPlainString();
            String plainString2 = new BigDecimal(String.valueOf(d11)).toPlainString();
            mapM38524a.put("point_x", plainString);
            mapM38524a.put("point_y", plainString2);
        }
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(38, bundle);
        Bundle bundleM38260b2 = C7286r.m38260b(bundle.getDouble("x", 0.0d), bundle.getDouble("y", 0.0d));
        double d12 = bundleM38260b2.getDouble("MCx_D", 0.0d);
        double d13 = bundleM38260b2.getDouble("MCy_D", 0.0d);
        String plainString3 = new BigDecimal(String.valueOf(d12)).toPlainString();
        String plainString4 = new BigDecimal(String.valueOf(d13)).toPlainString();
        mapM38524a.put("guide_x", plainString3);
        mapM38524a.put("guide_y", plainString4);
        Bundle bundle2 = new Bundle();
        boolean indoorCrossFloorYawInfo = JNIGuidanceControl.getInstance().getIndoorCrossFloorYawInfo(bundle2);
        if (!indoorCrossFloorYawInfo) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "getParkingRecommendReqParams->getIndoorCrossFloorYawInfo false");
            }
        }
        if (indoorCrossFloorYawInfo) {
            String string = bundle2.getString("mrsl");
            if (!TextUtils.isEmpty(string)) {
                mapM38524a.put("mrsl", string);
            }
            String string2 = bundle2.getString("routeMd5");
            if (!TextUtils.isEmpty(string2)) {
                mapM38524a.put("route_md5sum", string2);
            }
            String string3 = bundle2.getString("floor");
            if (!TextUtils.isEmpty(string3)) {
                mapM38524a.put("floor", string3);
            }
            String string4 = bundle2.getString("sessionId");
            if (!TextUtils.isEmpty(string4)) {
                mapM38524a.put("session_id", string4);
            }
            mapM38524a.put(LocationConst.HDYawConst.KEY_HD_YAW_LINK_ID, String.valueOf(bundle2.getLong("ullLinkID")));
            mapM38524a.put("req_indoor", String.valueOf(bundle2.getInt("reqIndoor")));
        }
        mapM38524a.put("floor_yaw", z10 ? "1" : "0");
        if (!TextUtils.isEmpty(f32256j)) {
            mapM38524a.put("recommend_data", f32256j);
        }
        String strM21059g = C4666b.m21059g();
        if (!TextUtils.isEmpty(strM21059g)) {
            mapM38524a.put("bduss", strM21059g);
        }
        mapM38524a.put(HttpConstants.SIGN, m34445a(mapM38524a));
        return mapM38524a;
    }

    /* JADX INFO: renamed from: a */
    private final String m34445a(HashMap<String, String> map) {
        ArrayList arrayList = new ArrayList();
        for (String str : map.keySet()) {
            str.getClass();
            arrayList.add(str);
        }
        C20807v.m97738y(arrayList);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "getSignString->key : " + arrayList);
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            stringBuffer.append(map.get((String) it.next()));
        }
        stringBuffer.append("aispace_carport_second_recomand");
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGArriveApproachParkController", "getSignString->sorted params string:" + ((Object) stringBuffer));
        }
        return MD5.getMD5String(stringBuffer.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m34448a(RoutePlanNode routePlanNode, boolean z10) {
        routePlanNode.getClass();
        String uid = routePlanNode.getUID();
        uid.getClass();
        HashMap<String, String> mapM34447a = m34447a(uid, z10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "requestParkingRecommend->isIndoorCrossYaw:" + z10);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "requestParkingRecommend->params:" + mapM34447a);
        }
        String str = C7326b.m38528d().m38534b("IndoorParkReRecommand") + "/parking/api/navi/parkingRecommend";
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "requestParkingRecommend->url:".concat(str));
        }
        C7328b.m38537a().mo18692a(str, mapM34447a, new e(z10, routePlanNode), null);
    }

    /* JADX INFO: renamed from: a */
    public final void m34473a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "clear data");
        }
        BNRoutePlaner.getInstance().m20490b(f32260n);
        f32251e = true;
        f32250d = false;
        f32256j = null;
        f32255i = null;
        f32248b = null;
        m34472n();
    }

    /* JADX INFO: renamed from: a */
    public final void m34474a(int i10) {
        int i11 = C5044f.m23195c().f24119c.f24312q0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveApproachParkController", "onRemainTimeUpdate->remainTime:" + i10 + ", mShowRemainStallPanel:" + f32251e + ", remainStallCardAutoHideTime:" + i11);
        }
        if (!m34471m()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "onRemainTimeUpdate->canShowRemainStallCard() return false");
                return;
            }
            return;
        }
        if (!f32251e || i10 > i11) {
            return;
        }
        f32251e = false;
        AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
        if (abstractC4922aM22466a != null) {
            RoutePlanNode routePlanNodeM22508g = ((C4927f) abstractC4922aM22466a).m22508g();
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("onRemainTimeUpdate->endNode.uid:");
                sb2.append(routePlanNodeM22508g != null ? routePlanNodeM22508g.getUID() : null);
                enumC7268i.m38122e("RGArriveApproachParkController", sb2.toString());
            }
            if (routePlanNodeM22508g == null || TextUtils.isEmpty(routePlanNodeM22508g.getUID())) {
                return;
            }
            boolean zM38147a = C7270j.m38147a(routePlanNodeM22508g.getParkType());
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveApproachParkController", "onRemainTimeUpdate->iCarPark:" + zM38147a);
            }
            if (zM38147a) {
                String uid = routePlanNodeM22508g.getUID();
                uid.getClass();
                m34462d(uid);
                return;
            }
            return;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
    }
}
