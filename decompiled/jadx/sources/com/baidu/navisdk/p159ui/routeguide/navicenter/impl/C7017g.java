package com.baidu.navisdk.p159ui.routeguide.navicenter.impl;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.struct.BNHighwayInfo;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.event.C4489c;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.AbstractC4562a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.comapi.tts.C4621c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.C4667c;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4874b0;
import com.baidu.navisdk.model.datastruct.C4901g;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.message.EnumC5238a;
import com.baidu.navisdk.module.pronavi.message.model.C5243b;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.module.trafficrecord.C5342a;
import com.baidu.navisdk.module.vdr.C5367a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.asr.instruction.EnumC6746e;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6769b;
import com.baidu.navisdk.p159ui.routeguide.control.C6801b;
import com.baidu.navisdk.p159ui.routeguide.control.C6806g;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.holder.C6848a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6939j;
import com.baidu.navisdk.p159ui.routeguide.model.C6941l;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.p159ui.routeguide.model.C6944o;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.ugc.C7046e;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.data.model.C5480u;
import com.baidu.navisdk.pronavi.impl.C5681b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.ugc.https.detail.C6517a;
import com.baidu.navisdk.ugc.https.detail.C6518b;
import com.baidu.navisdk.ugc.https.detail.C6519c;
import com.baidu.navisdk.ugc.report.C6558c;
import com.baidu.navisdk.ugc.utils.C6613d;
import com.baidu.navisdk.ugc.utils.C6621l;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.drivertool.C7318e;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.logic.C7370l;
import com.baidu.navisdk.util.statistic.C7394g;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.C7532f;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7017g extends AbstractC4562a {

    /* JADX INFO: renamed from: a */
    private final BNavigatorLogic f34127a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7030a f34128b;

    /* JADX INFO: renamed from: c */
    private String f34129c = "g0";

    /* JADX INFO: renamed from: d */
    private String f34130d = "f0";

    /* JADX INFO: renamed from: e */
    private final InterfaceC4704l f34131e = C4678c.m21147p().m21161k();

    /* JADX INFO: renamed from: f */
    private ImageView f34132f;

    /* JADX INFO: renamed from: g */
    private C7532f f34133g;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.g$a */
    public class a extends AbstractC7421f<String, String> {
        public a(C7017g c7017g, String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "onOfflineToOnlineFailed --> 再次自动请求在线算路");
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "测试toast: 再次自动请求在线算路!!!");
            }
            BNRouteGuider.getInstance().calcOtherRoute(3);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.g$b */
    public class b implements C6518b.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f34134a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ long f34135b;

        public b(C7017g c7017g, int i10, long j10) {
            this.f34134a = i10;
            this.f34135b = j10;
        }

        @Override // com.baidu.navisdk.ugc.https.detail.C6518b.c
        /* JADX INFO: renamed from: a */
        public void mo32370a(C6517a c6517a) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "result(), model = " + c6517a);
            }
            if (c6517a.m32366b() == 0) {
                BNMapController.getInstance().setRealGraphInfo(this.f34135b, c6517a.m32365a().m31960r() != null ? c6517a.m32365a().m31960r().m32008a() : null, c6517a.m32365a().m31907a(this.f34134a));
            } else if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("eventID : request Fail " + c6517a);
            }
        }
    }

    public C7017g(BNavigatorLogic bNavigatorLogic) {
        this.f34127a = bNavigatorLogic;
        this.f34128b = bNavigatorLogic.m37133I();
    }

    /* JADX INFO: renamed from: A0 */
    private Bundle m37286A0(Message message) {
        if (message == null) {
            return null;
        }
        Object obj = message.obj;
        if (obj instanceof Bundle) {
            return (Bundle) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: B0 */
    private void m37287B0(Message message) {
        Bundle bundle = (Bundle) message.obj;
        C6938i.m36542u().m36547a(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "dingbbin setLatestAddDistance " + C6938i.m36542u().m36567k() + " handleDirectBoardHideMsg");
        }
        if (C6938i.m36542u().m36550a()) {
            C6784b.m34169g0().m34249z();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            m37294a(RouteGuideParams.RasterType.DIRECT_BOARD, 3, bundle);
            C7411b.m39083r().m39087a("3.q", null, null, "3");
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "handleDirectBoardHideMsg: not hide:" + message);
        }
    }

    /* JADX INFO: renamed from: C0 */
    private void m37288C0(Message message) {
        Bundle bundleM36435g;
        if (!C6828x.m34987a().m35347s0()) {
            C7411b.m39083r().mo21702a("3.q.1.1", "4");
            return;
        }
        C6851a.m35113X1().m35299h1();
        Bundle bundleM36544a = C6938i.m36542u().m36544a(RouteGuideParams.RasterType.DIRECT_BOARD, false, message.arg1, message.arg2, (Bundle) message.obj);
        LogUtil.m37974e("RouteGuide", "dingbbin setCurrentAddDist " + C6938i.m36542u().m36566j() + " handleDirectBoardShowMsg");
        if (bundleM36544a == null) {
            LogUtil.m37974e("RouteGuide", "failed to update handleDirectBoardShowMsg for bg bitmap is invalid.");
            return;
        }
        if (C6938i.m36542u().m36551a(bundleM36544a.getString(RouteGuideParams.RGKey.ExpandMap.BgName), bundleM36544a.getString(RouteGuideParams.RGKey.ExpandMap.ArrowName)) && C6938i.m36542u().m36570n()) {
            C6938i.m36542u().m36557b(true);
            if (C6741d.m33915k().m33928d()) {
                m37292a(bundleM36544a);
            }
            if ((bundleM36544a.containsKey("resid") ? bundleM36544a.getInt("resid") : -1) <= 0 && (bundleM36435g = C6929b0.m36405D().m36435g()) != null && bundleM36435g.containsKey("resid")) {
                bundleM36544a.putInt("resid", bundleM36435g.getInt("resid"));
            }
            C6828x.m34987a().m35233a(bundleM36544a, false);
            C6938i.m36542u().m36549a(true);
            m37296c(0);
            C6938i.m36542u().m36556b(3);
            C7411b.m39083r().m39087a("3.q", "3", null, null);
            m37299e();
        }
        m37294a(RouteGuideParams.RasterType.DIRECT_BOARD, 1, bundleM36544a);
    }

    /* JADX INFO: renamed from: D0 */
    private void m37289D0(Message message) {
        Bundle bundleM36544a = C6938i.m36542u().m36544a(RouteGuideParams.RasterType.DIRECT_BOARD, true, message.arg1, message.arg2, (Bundle) message.obj);
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("RouteGuide", "ExpandMap type handleDirectBoardUpdateMsg, data = " + bundleM36544a);
        }
        if (C6741d.m33915k().m33928d()) {
            m37292a(bundleM36544a);
        }
        if (RouteGuideFSM.getInstance().getTopState() != null && RGFSMTable.FsmState.EnlargeRoadmap.equalsIgnoreCase(RouteGuideFSM.getInstance().getTopState())) {
            if (((bundleM36544a == null || !bundleM36544a.containsKey("resid")) ? -1 : bundleM36544a.getInt("resid")) <= 0) {
                Bundle bundleM36435g = C6929b0.m36405D().m36435g();
                if (bundleM36544a != null && bundleM36435g != null && bundleM36435g.containsKey("resid")) {
                    bundleM36544a.putInt("resid", bundleM36435g.getInt("resid"));
                }
            }
            C6828x.m34987a().m35233a(bundleM36544a, false);
        }
        m37294a(RouteGuideParams.RasterType.DIRECT_BOARD, 2, bundleM36544a);
    }

    /* JADX INFO: renamed from: E0 */
    private void m37290E0(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "ExpandMap type handleEnlargeRoadMapHideMsg: ");
        }
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            interfaceC4704l.mo19982b(this.f34127a.m28777c(), "Raster", (Bundle) message.obj);
        }
        Bundle bundle = (Bundle) message.obj;
        C6938i.m36542u().m36547a(bundle);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "dingbbin setLatestAddDistance " + C6938i.m36542u().m36567k() + " handleEnlargeRoadMapHideMsg:" + bundle);
        }
        if (!C6938i.m36542u().m36550a()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "handleEnlargeRoadMapHideMsg: not hide:" + bundle);
                return;
            }
            return;
        }
        String string = bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.TagContent) ? bundle.getString(RouteGuideParams.RGKey.ExpandMap.TagContent) : "";
        C7394g.m38980d().m38983a("3.3", string + "|h");
        C6851a.m35113X1().m35350t(bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.ForbidAnimation) ? bundle.getBoolean(RouteGuideParams.RGKey.ExpandMap.ForbidAnimation) : false);
        C6784b.m34169g0().m34249z();
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
        C7411b.m39083r().m39087a("3.q", null, null, String.valueOf(bundle.getInt(RouteGuideParams.RGKey.ExpandMap.GridmapKind)));
        m37294a(RouteGuideParams.RasterType.GRID, 3, bundle);
    }

    /* JADX INFO: renamed from: F0 */
    private void m37291F0(Message message) {
        Bundle bundleM36435g;
        LogUtil.m37974e("RouteGuide", "ExpandMap type handleEnlargeRoadMapUpdateMsg");
        Bundle bundleM36554b = C6938i.m36542u().m36554b(RouteGuideParams.RasterType.GRID, true, message.arg1, message.arg2, (Bundle) message.obj);
        Bundle bundle = (Bundle) message.obj;
        bundle.putInt(RouteGuideParams.RGKey.ExpandMap.RemainDist, message.arg2);
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            interfaceC4704l.mo19970a(this.f34127a.m28777c(), "Raster", bundle);
        }
        if (C6741d.m33915k().m33928d() || (RouteGuideFSM.getInstance().getTopState() != null && RGFSMTable.FsmState.EnlargeRoadmap.equalsIgnoreCase(RouteGuideFSM.getInstance().getTopState()))) {
            LogUtil.m37974e("RouteGuide", "handleEnlargeRoadMapUpdateMsg");
            if ((bundleM36554b.containsKey("resid") ? bundleM36554b.getInt("resid") : -1) <= 0 && (bundleM36435g = C6929b0.m36405D().m36435g()) != null && bundleM36435g.containsKey("resid")) {
                bundleM36554b.putInt("resid", bundleM36435g.getInt("resid"));
            }
            C6828x.m34987a().m35233a(bundleM36554b, false);
            m37294a(RouteGuideParams.RasterType.GRID, 2, bundleM36554b);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m37298d(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "onOfflineToOnlineFailed --> failedType = " + i10 + ", isOfflineToOnlineViewExist = " + C6823s.m34780f0().m34930m(110));
        }
        if (i10 == 1) {
            if (LogUtil.LOGGABLE) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "测试toast: 自动请求在线算路失败!!!");
            }
            if (C6823s.m34780f0().m34930m(110)) {
                C7418c.m39119a().mo39124a(new a(this, "-onOfflineToOnlineFailed", null), new C7420e(2, 0), 3000L);
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", "onOfflineToOnlineFailed --> 取消自动请求在线算路");
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "测试toast: 取消自动请求在线算路!!!");
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return;
            }
            C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_string_rg_offline_to_online_failure), false);
            C6828x.m34987a().m35215Z();
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "onOfflineToOnlineFailed --> 取消自动请求在线算路");
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "测试toast: 恢复网络自动在线重算失败!!!");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:24:0x0100  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    private void m37300f() {
        boolean z10;
        C6929b0.f33535C = false;
        C6823s.m34780f0().m34901d(109);
        C6828x.m34987a().m35165H();
        C6784b.m34169g0().m34249z();
        C6851a.m35113X1().m35307j(false);
        C5256l.m25012f().f25699b = false;
        m37297d();
        C6828x.m34987a().m35269c0();
        C6828x.m34987a().m35335p0();
        C5254j.m24998g().m25004b(false);
        C7054f.f34366a.m37679a(this.f34127a.mo28778d(), "RGRouteGuideService", 600003);
        C5254j.m24998g().m25008d(false);
        C6828x.m34987a().m35293g0();
        C5256l.m25012f().f25699b = false;
        String topState = RouteGuideFSM.getInstance().getTopState();
        if (RGFSMTable.FsmState.EnlargeRoadmap.equals(topState) || RGFSMTable.FsmState.Colladamap.equals(topState)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
        } else if (RGFSMTable.FsmState.BrowseMap.equals(topState)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        } else {
            if (!RGFSMTable.FsmState.NearbySearch.equals(topState)) {
                if (RGFSMTable.FsmState.DynamicLayer.equals(topState)) {
                    RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
                } else {
                    z10 = true;
                }
                C6942m.m36610w().m36618a(false);
                C6848a.m35100d().m35104b(false);
                C6828x.m34987a().m35270c1();
                C6941l.m36596d(false);
                C6942m.m36610w().m36642u();
                C6939j.m36577e().m36582d();
                C6822r.m34746h().m34760f();
                if (z10) {
                    C6784b.m34169g0().m34244u().m37279p();
                }
                if (C6784b.m34169g0().m34241r() != null) {
                    C6784b.m34169g0().m34241r().m37408i();
                }
            }
            C6822r.m34746h().m34758d();
        }
        z10 = false;
        C6942m.m36610w().m36618a(false);
        C6848a.m35100d().m35104b(false);
        C6828x.m34987a().m35270c1();
        C6941l.m36596d(false);
        C6942m.m36610w().m36642u();
        C6939j.m36577e().m36582d();
        C6822r.m34746h().m34760f();
        if (z10) {
            C6784b.m34169g0().m34244u().m37279p();
        }
        if (C6784b.m34169g0().m34241r() != null) {
            C6784b.m34169g0().m34241r().m37408i();
        }
    }

    /* JADX INFO: renamed from: y0 */
    private void m37301y0(Message message) {
        Bundle bundleM36435g;
        LogUtil.m37974e("RouteGuide", "ExpandMap type HandleRasterExpandMapShowMsg");
        C6851a.m35113X1().m35299h1();
        Bundle bundleM36554b = C6938i.m36542u().m36554b(RouteGuideParams.RasterType.GRID, false, message.arg1, message.arg2, (Bundle) message.obj);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "dingbbin setCurrentAddDist " + C6938i.m36542u().m36566j() + " HandleRasterExpandMapShowMsg");
        }
        if (bundleM36554b == null) {
            LogUtil.m37974e("RouteGuide", "failed to update HandleRasterExpandMapShowMsg for bg bitmap is invalid.");
            return;
        }
        if (C6938i.m36542u().m36551a(bundleM36554b.getString(RouteGuideParams.RGKey.ExpandMap.BgName), bundleM36554b.getString(RouteGuideParams.RGKey.ExpandMap.ArrowName)) && C6938i.m36542u().m36570n()) {
            InterfaceC4704l interfaceC4704l = this.f34131e;
            if (interfaceC4704l != null) {
                interfaceC4704l.mo19989c(this.f34127a.m28777c(), "Raster", (Bundle) message.obj);
            }
            if (!C6828x.m34987a().m35347s0()) {
                C7411b.m39083r().mo21702a("3.q.1.1", "3");
                return;
            }
            String string = bundleM36554b.containsKey(RouteGuideParams.RGKey.ExpandMap.TagContent) ? bundleM36554b.getString(RouteGuideParams.RGKey.ExpandMap.TagContent) : "";
            C7394g.m38980d().m38983a("3.3", string + "|s");
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410382", "410382");
            if ((bundleM36554b.containsKey("resid") ? bundleM36554b.getInt("resid") : -1) <= 0 && (bundleM36435g = C6929b0.m36405D().m36435g()) != null && bundleM36435g.containsKey("resid")) {
                bundleM36554b.putInt("resid", bundleM36435g.getInt("resid"));
            }
            C6938i.m36542u().m36557b(true);
            if (C6741d.m33915k().m33928d()) {
                m37292a(bundleM36554b);
            }
            C6828x.m34987a().m35233a(bundleM36554b, true);
            C6938i.m36542u().m36549a(true);
            int i10 = bundleM36554b.getInt(RouteGuideParams.RGKey.ExpandMap.GridmapKind);
            m37296c(C6938i.m36542u().m36543a(i10));
            ProNaviStatItem.m38884L().m38920n();
            C6938i.m36542u().m36556b(i10);
            C7411b.m39083r().m39087a("3.q", String.valueOf(i10), null, null);
            m37299e();
            InterfaceC4704l interfaceC4704l2 = this.f34131e;
            if (interfaceC4704l2 != null) {
                boolean z10 = interfaceC4704l2 instanceof C5681b;
                BNavigatorLogic bNavigatorLogic = this.f34127a;
                if (z10) {
                    m37305a(bNavigatorLogic.m28777c(), "Raster", (Bundle) message.obj, EnumC5238a.SHOW);
                } else {
                    interfaceC4704l2.mo19989c(bNavigatorLogic.m28777c(), "Raster", (Bundle) message.obj);
                }
            }
        }
        m37294a(RouteGuideParams.RasterType.GRID, 1, bundleM36554b);
    }

    /* JADX INFO: renamed from: z0 */
    private void m37302z0(Message message) {
        int i10 = message.arg1;
        if (LogUtil.LOGGABLE) {
            TipTool.onCreateDebugToast(C4665a.m20958c().m20959a(), "路线/ugc推送消息: type = " + message.arg1);
            LogUtil.m37974e("RouteGuide", "躲避拥堵or躲避UGC路线下发or躲避UGC失败 type:" + message.arg1 + ", routeId: " + message.arg2);
        }
        C6801b.m34390e().m34401a(C6954y.m36851z().m36872i());
        C6954y.m36851z().m36867e(message.arg2);
        if (message.arg2 == 100) {
            if (i10 == 7) {
                C6954y.m36851z().m36878o();
            } else {
                C7046e.m37562a();
            }
        }
        if (C6954y.m36851z().f33863r == 6) {
            C7411b.m39083r().m39087a("3.c.j.7.4", EnumC6746e.INSTANCE.m33957a(), null, null);
        }
        C6954y.m36851z().f33847b = i10 == 14;
        boolean zM34907d = C6823s.m34780f0().m34907d(C6954y.m36851z().m36886w());
        if (!zM34907d && C6954y.m36851z().m36886w()) {
            C6741d.m33915k().m33926c(true);
        }
        if (zM34907d) {
            return;
        }
        if (i10 == 7 || i10 == 13) {
            int iM36873j = C6954y.m36851z().m36873j();
            int i11 = C6954y.m36851z().f33863r;
            LogUtil.m37974e("RouteGuide", "setShowRouteChoose, showStatus:0, pushType:" + iM36873j + "sourceType:" + i11);
            JNIGuidanceControl.getInstance().setShowRouteChoose(0, iM36873j, i11);
            if (LogUtil.LOGGABLE) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "回传类型： 0");
            }
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: A */
    public void mo20193A(Message message) {
        LogUtil.m37974e("RouteGuide", "Assist SHOW");
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: B */
    public void mo20194B(Message message) {
        Bundle bundleM37286A0 = m37286A0(message);
        C6942m.m36610w().m36615a(bundleM37286A0);
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            if (interfaceC4704l instanceof C5681b) {
                try {
                    ((C5681b) interfaceC4704l).m27703a(EnumC5238a.UPDATE, m37307c());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } else {
                interfaceC4704l.mo20013l();
            }
        }
        LogUtil.m37974e("RouteGuide", "onHighwayInfoUpdate data: " + bundleM37286A0.toString());
        boolean zM38137a = C7269i0.m38129a(C6784b.m34169g0().m34220c()).m38137a("carnet.connected", false);
        if (C6942m.m36610w().m36641t()) {
            C6941l.m36596d(true);
            C6942m.m36610w().m36618a(true);
            C6848a.m35100d().m35104b(false);
            if (!zM38137a && !C6828x.m34987a().m35145A0() && !C6938i.m36542u().m36568l()) {
                C6828x.m34987a().m35270c1();
            }
            C6828x.m34987a().m35273d((Bundle) null);
        } else {
            C6942m.m36610w().m36618a(false);
            C6941l.m36596d(false);
            if (!C6938i.m36542u().m36568l()) {
                C6828x.m34987a().m35270c1();
            }
        }
        m37303a(C5243b.a.f25575b);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: C */
    public void mo20195C(Message message) {
        Bundle bundleM36435g;
        Bundle bundleM37286A0 = m37286A0(message);
        LogUtil.m37974e("RouteGuide", "ExpandMap type onVectorExpandMapShow");
        if (!C6828x.m34987a().m35347s0()) {
            C7411b.m39083r().mo21702a("3.q.1.1", "5");
            return;
        }
        if (BNCommSettingManager.getInstance().getVectorExpandMapVisible()) {
            if (bundleM37286A0 == null) {
                LogUtil.m37974e("RouteGuide", "ExpandMap type onVectorExpandMapShow getVectorExpandMapInfo failed!");
                return;
            }
            C6851a.m35113X1().m35299h1();
            Bundle bundleM36559c = C6938i.m36542u().m36559c(false, bundleM37286A0);
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("RouteGuide", "dingbbin setCurrentAddDist " + C6938i.m36542u().m36566j() + " onVectorExpandMapShow");
            }
            if (bundleM36559c == null || !C6938i.m36542u().m36570n()) {
                LogUtil.m37974e("RouteGuide", "ExpandMap type onVectorExpandMapShow failed to update vector for bg bitmap is invalid.");
                return;
            }
            if ((bundleM36559c.containsKey("resid") ? bundleM36559c.getInt("resid") : -1) <= 0 && (bundleM36435g = C6929b0.m36405D().m36435g()) != null && bundleM36435g.containsKey("resid")) {
                bundleM36559c.putInt("resid", bundleM36435g.getInt("resid"));
            }
            C6938i.m36542u().m36557b(true);
            if (C6741d.m33915k().m33928d()) {
                m37292a(bundleM36559c);
            }
            C6828x.m34987a().m35233a(bundleM36559c, true);
            C6938i.m36542u().m36549a(true);
            m37296c(1);
            C7318e.m38488l().m38499a(C6938i.m36542u().m36558c());
            m37294a(RouteGuideParams.RasterType.VECTOR, 1, bundleM36559c);
            C6938i.m36542u().m36556b(4);
            C7411b.m39083r().m39087a("3.q", "4", null, null);
            m37299e();
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: D */
    public void mo20196D(Message message) {
        C6851a.m35113X1().m35150C().mo35396D(message);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: E */
    public void mo20197E(Message message) {
        StringBuilder sb2 = new StringBuilder("ExpandMap type onDestStreetViewStartDownload, data = ");
        sb2.append(message.getData() == null ? message.getData() : message.getData().toString());
        LogUtil.m37974e("RouteGuide", sb2.toString());
        m37286A0(message);
        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410341", "410341");
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: F */
    public void mo20198F(Message message) {
        Bundle bundle = (Bundle) message.obj;
        C6938i.m36542u().m36547a(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "dingbbin setLatestAddDistance " + C6938i.m36542u().m36567k() + " onVectorExpandMapHide");
        }
        if (C6938i.m36542u().m36550a()) {
            C6851a.m35113X1().m35350t(bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.ForbidAnimation) ? bundle.getBoolean(RouteGuideParams.RGKey.ExpandMap.ForbidAnimation) : false);
            C6784b.m34169g0().m34249z();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            m37294a(RouteGuideParams.RasterType.VECTOR, 3, bundle);
            C7411b.m39083r().m39087a("3.q", null, null, "4");
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onVectorExpandMapHide: not hide:" + bundle);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: G */
    public void mo20199G(Message message) {
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: H */
    public void mo20200H(Message message) {
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4562a, com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: I */
    public void mo20188I(Message message) {
        Bundle[] bundleArr;
        Bundle[] bundleArr2;
        Bundle bundle = new Bundle();
        BNMapController.getInstance().getCameraAndLightData(bundle);
        if (message.arg1 == 1 && (bundleArr2 = (Bundle[]) bundle.getParcelableArray("camera_list")) != null) {
            ArrayList<C4901g> arrayList = new ArrayList<>();
            int length = bundleArr2.length;
            int i10 = 0;
            while (i10 < length) {
                Bundle bundle2 = bundleArr2[i10];
                int i11 = bundle2.getInt("distance");
                Bundle bundleM38255a = C7286r.m38255a(bundle2.getInt("x") / 100, bundle2.getInt("y") / 100);
                Bundle[] bundleArr3 = (Bundle[]) bundle2.getParcelableArray("detail_list");
                ArrayList arrayList2 = new ArrayList();
                int length2 = bundleArr3.length;
                Bundle[] bundleArr4 = bundleArr2;
                int i12 = 0;
                while (i12 < length2) {
                    int i13 = i12;
                    Bundle bundle3 = bundleArr3[i13];
                    arrayList2.add(new C4901g.a(bundle3.getInt("type"), bundle3.getInt("speedLimit")));
                    i12 = i13 + 1;
                    length2 = length2;
                    length = length;
                }
                arrayList.add(new C4901g(i11, bundleM38255a.getDouble("LLx"), bundleM38255a.getDouble("LLy"), arrayList2));
                i10++;
                bundleArr2 = bundleArr4;
            }
            this.f34131e.mo19996e(arrayList);
        }
        if (message.arg1 != 2 || (bundleArr = (Bundle[]) bundle.getParcelableArray("light_list")) == null) {
            return;
        }
        ArrayList<C4874b0> arrayList3 = new ArrayList<>();
        int length3 = bundleArr.length;
        int i14 = 0;
        while (i14 < length3) {
            Bundle bundle4 = bundleArr[i14];
            Bundle bundleM38255a2 = C7286r.m38255a(bundle4.getInt("x") / 100, bundle4.getInt("y") / 100);
            Bundle[] bundleArr5 = (Bundle[]) bundle4.getParcelableArray("detail_list");
            ArrayList arrayList4 = new ArrayList();
            int length4 = bundleArr5.length;
            int i15 = 0;
            while (i15 < length4) {
                Bundle bundle5 = bundleArr5[i15];
                arrayList4.add(new C4874b0.a(bundle5.getBoolean("mainFlow"), bundle5.getInt("direction"), bundle5.getInt("color"), bundle5.getInt("countdownTime"), bundle5.getLong("blinkPeriod"), bundle5.getBoolean("blinkShowCountDown"), bundle5.getString("blinkText")));
                i15++;
                bundleArr = bundleArr;
            }
            arrayList3.add(new C4874b0(bundleM38255a2.getDouble("LLx"), bundleM38255a2.getDouble("LLy"), arrayList4));
            i14++;
            bundleArr = bundleArr;
        }
        this.f34131e.mo19979a(arrayList3);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: J */
    public void mo20201J(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "ServiceArea-onSimpleBoardHide -> msg.what= " + message.what);
        }
        int i10 = message.what;
        if (i10 == 4408) {
            C6942m.m36610w().m36620b((Bundle) null);
        } else if (i10 == 4411) {
            C6939j.m36577e().m36579a(null);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: K */
    public void mo20202K(Message message) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuideonSwitchModeNotice", "新版ui控件自监听引擎消息无需分发");
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: L */
    public void mo20203L(Message message) {
        C5254j.m24998g().m25008d(true);
        m37304a(message.arg1, message.arg2);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: M */
    public void mo20204M(Message message) {
        if (message != null) {
            C6929b0.m36405D().m36414a(message.arg1, message.arg2);
            InterfaceC4704l interfaceC4704l = this.f34131e;
            if (interfaceC4704l != null) {
                interfaceC4704l.mo19968a(message.arg1, message.arg2);
            }
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: N */
    public void mo20205N(Message message) {
        if (C5232a.f25532j != 2) {
            C6558c.m32713a().m32715a(message.arg1 == 1);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: O */
    public void mo20206O(Message message) {
        LogUtil.m37974e("RouteGuide", "RGSimpleGuideModel===   onRemainDistTimeUpdate");
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            interfaceC4704l.onRemainInfoUpdate(message.arg1, message.arg2);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: P */
    public void mo20207P(Message message) {
        C7411b.m39083r().m39087a("3.6.4.1", "1", null, null);
        this.f34127a.m37187j(true);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: Q */
    public void mo20208Q(Message message) {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(34, bundle);
        C6813d.m34556K().m34620c(bundle.isEmpty() ? "" : bundle.getString("floorInfo", ""));
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: R */
    public void mo20209R(Message message) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "onDrivingRouteChange-> msg.arg1= " + message.arg1);
        }
        if (C6784b.m34169g0().m34245v() != null) {
            C6784b.m34169g0().m34245v().m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(2).m19126a();
        }
        C5254j.m24998g().m25010e();
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            interfaceC4704l.mo19981b(message.arg1);
        }
        String topState = RouteGuideFSM.getInstance().getTopState();
        if (RGFSMTable.FsmState.EnlargeRoadmap.equals(topState) || RGFSMTable.FsmState.Colladamap.equals(topState)) {
            C6784b.m34169g0().m34249z();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
        }
        if (message.arg1 != 6) {
            C6929b0.m36405D().m36407A();
        }
        C6949t.m36781t().m36812r();
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37256l().mo21335c();
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: S */
    public void mo20210S(Message message) {
        Bundle bundleM37286A0 = m37286A0(message);
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("ServiceArea-onDirectionBoardShow-> bundle=");
            sb2.append(bundleM37286A0 == null ? "null" : bundleM37286A0.toString());
            LogUtil.m37974e("RouteGuide", sb2.toString());
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: T */
    public void mo20211T(Message message) {
        int i10 = message.arg1;
        int i11 = message.arg2;
        EnumC7268i enumC7268i = EnumC7268i.VDR;
        enumC7268i.m38104a("onVdrLocate state:" + i10 + "，scene:" + i11);
        if (i11 != 2 && !C5367a.m25754b()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "onVdrLocate,VDR disabled");
                return;
            }
            return;
        }
        if (i11 == 0) {
            if (i10 == 1) {
                C5367a.m25751a(0, C5367a.a.NE_RouteDataForVdr_Type_NormalRoad);
                return;
            }
            return;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C5367a.m25751a(2, C5367a.a.NE_RouteDataForVdr_Type_IndoorPark);
                return;
            } else {
                if (i11 != 3) {
                    return;
                }
                if (i10 == 1) {
                    C5367a.m25758d(6);
                    return;
                } else {
                    C5367a.m25758d(7);
                    return;
                }
            }
        }
        if (i10 != 1) {
            C5367a.m25758d(3);
            C5367a.m25757d();
            return;
        }
        C5367a.m25758d(2);
        boolean zM25751a = C5367a.m25751a(1, C5367a.a.NE_RouteDataForVdr_Type_Tunnel);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "updateData(MSG_TUNNEL) ret:" + zM25751a);
        }
        if (zM25751a) {
            return;
        }
        C5367a.m25755c();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: U */
    public void mo20212U(Message message) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "ServiceArea-onDirectionBoardHide-> ");
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: V */
    public void mo20213V(Message message) {
        int i10 = message.arg2;
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(11, i10, bundle);
        C6823s.m34780f0().m34831a(message.arg1 == 0, i10, bundle);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: W */
    public void mo20214W(Message message) {
        if (message.arg1 == 9) {
            C6813d.m34556K().m34645x();
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: X */
    public void mo20215X(Message message) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "onNaviSessionInValid: " + message);
        }
        C6823s.m34780f0().m34867a0();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: Y */
    public void mo20216Y(Message message) {
        C4505a.m19873a().m19879a(new C4489c("asr_e_s_highway_etc_ugc"));
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: Z */
    public void mo20217Z(Message message) {
        String str;
        int i10;
        int i11;
        switch (message.what) {
            case 4152:
                EnumC7268i enumC7268i = EnumC7268i.GPS;
                if (enumC7268i.m38111a()) {
                    enumC7268i.m38104a("MSG_NAVI_Satellite_Fixing_Update arg1=" + message.arg1 + ", arg2=" + message.arg2);
                }
                if (EnumC7268i.ROUTE_GUIDE.m38114b()) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "卫星信号： " + message.arg1);
                    SDKDebugFileUtil.get(SDKDebugFileUtil.SYSLOC_FILENAME).add("From enginee: MSG_NAVI_Satellite_Fixing_Update");
                }
                C6929b0.m36405D().m36440i(false);
                C6828x.m34987a().m35146A1();
                C4929a.m22560i().m22573a(false);
                break;
            case 4153:
                EnumC7268i enumC7268i2 = EnumC7268i.GPS;
                if (enumC7268i2.m38111a()) {
                    enumC7268i2.m38104a("MSG_NAVI_Satellite_Fix_Success_Update arg1=" + message.arg1 + ", arg2=" + message.arg2);
                }
                if (enumC7268i2.m38114b()) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "卫星信号： " + message.arg1);
                    SDKDebugFileUtil.get(SDKDebugFileUtil.SYSLOC_FILENAME).add("From enginee: MSG_NAVI_Satellite_Fix_Success_Update");
                }
                C6929b0.m36405D().m36440i(true);
                C6828x.m34987a().m35146A1();
                C4929a.m22560i().m22573a(true);
                break;
            case 4171:
                EnumC7268i enumC7268i3 = EnumC7268i.GPS;
                if (enumC7268i3.m38114b()) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "卫星信号： " + message.arg1);
                    SDKDebugFileUtil.get(SDKDebugFileUtil.SYSLOC_FILENAME).add("From enginee: MSG_NAVI_Star_State  arg1=" + message.arg1 + ", arg2=" + message.arg2);
                }
                if (SDKDebugFileUtil.getInstance().isShowCoreLog(2, 1, message.arg2, null, null)) {
                    enumC7268i3.m38104a("From enginee: MSG_NAVI_Star_State  arg1=" + message.arg1 + ", arg2=" + message.arg2);
                }
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e("RouteGuide", "MsgDefine.MSG_NAVI_Star_State arg1=" + message.arg1 + ", arg2=" + message.arg2);
                }
                if (message.arg2 >= 3 && C6784b.m34169g0().m34230g() != null) {
                    C6784b.m34169g0().m34230g().removeMessages(10931);
                }
                if (message.arg2 >= 3) {
                    C6823s.m34780f0().m34901d(102);
                }
                break;
            case 4172:
                int i12 = message.arg1;
                LogUtil.m37974e("RouteGuide", "MSG_NAVI_CHECK_OTHER_ROUTE --> subType =" + i12 + " arg2 :" + message.arg2);
                C6828x.m34987a().m35276d0();
                C6741d.m33915k().m33924b(true);
                C6954y.m36851z().m36854a(message.arg1, 0);
                C6954y.m36851z().m36888y();
                if (i12 == 5) {
                    if (C6954y.m36851z().m36886w()) {
                        C6741d.m33915k().m33926c(true);
                        String strM36857b = C6954y.m36851z().m36857b();
                        TTSPlayerControl.playXDTTSText(new C4621c.a(strM36857b).m20727a(true).m20725a("1318", strM36857b).m20728a());
                    }
                    C6828x.m34987a().m35293g0();
                    C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_string_rg_avoid_traffic_no_route), false);
                    C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
                    int iM20373t = BNRoutePlaner.getInstance().m20373t();
                    ArrayList<Bundle> arrayList = new ArrayList<>();
                    for (int i13 = 0; i13 < iM20373t; i13++) {
                        Bundle bundle = new Bundle();
                        BNRoutePlaner.getInstance().m20335a(i13, bundle);
                        arrayList.add(bundle);
                    }
                    c4927f.m22487a(arrayList);
                    if (arrayList.size() > 0) {
                        c4927f.m22482a(C6784b.m34169g0().m34226e(), arrayList.get(0));
                    }
                    BNMapController.getInstance().clearLayer(13);
                    C4666b.m20999a(4, (Object) null);
                    if (C6954y.m36851z().m36884u()) {
                        C4505a.m19873a().m19879a(new C4488b("asr_e_c_refresh_route"));
                        C4505a.m19873a().m19879a(new C4489c("asr_e_s_refresh_route_callback"));
                    }
                } else if (i12 == 4) {
                    InterfaceC4704l interfaceC4704l = this.f34131e;
                    if (interfaceC4704l != null) {
                        interfaceC4704l.mo20033v();
                    }
                    if (C6954y.m36851z().m36886w()) {
                        C6741d.m33915k().m33926c(true);
                        TTSPlayerControl.playXDTTSText(new C4621c.a(C6954y.m36851z().m36857b()).m20727a(true).m20729b("1311").m20728a());
                    }
                    C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_string_rg_avoid_traffic_no_route), false);
                    RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
                    if (C6954y.m36851z().m36884u()) {
                        C4505a.m19873a().m19879a(new C4488b("asr_e_c_refresh_route"));
                        C4505a.m19873a().m19879a(new C4489c("asr_e_s_refresh_route_callback"));
                    }
                } else if (i12 == 3) {
                    InterfaceC4704l interfaceC4704l2 = this.f34131e;
                    if (interfaceC4704l2 != null) {
                        interfaceC4704l2.onNoNewRoute();
                    }
                    if (C6954y.m36851z().m36880q()) {
                        C6769b.m34079b().m34080a().mo22752b();
                    } else {
                        if (C6954y.m36851z().m36886w()) {
                            C6741d.m33915k().m33926c(true);
                            String strM36857b2 = C6954y.m36851z().m36857b();
                            TTSPlayerControl.playXDTTSText(new C4621c.a(strM36857b2).m20727a(true).m20725a("1311", strM36857b2).m20728a());
                        }
                        C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_string_rg_refresh_no_new_route), false);
                    }
                    RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
                    if (C6954y.m36851z().m36884u()) {
                        C4505a.m19873a().m19879a(new C4488b("asr_e_c_refresh_route"));
                        C4505a.m19873a().m19879a(new C4489c("asr_e_s_refresh_route_callback"));
                    }
                } else if (i12 == 0) {
                    InterfaceC4704l interfaceC4704l3 = this.f34131e;
                    if (interfaceC4704l3 != null) {
                        if (message.arg2 == 1) {
                            interfaceC4704l3.mo20007j();
                        } else {
                            interfaceC4704l3.onNoNewRoute();
                        }
                    }
                    C6828x.m34987a().m35293g0();
                    if (C6954y.m36851z().m36886w()) {
                        C6741d.m33915k().m33926c(true);
                    }
                    if (message.arg2 == 1) {
                        TTSPlayerControl.stopVoiceTTSOutput();
                        TTSPlayerControl.playTTS(C7080b.m37807g(C4662R.string.nsdk_string_rg_avoid_traffic_switch_success), 0);
                        C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_string_rg_avoid_traffic_switch_success), true);
                        m37300f();
                    } else {
                        C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_string_rg_avoid_traffic_other_route), true);
                        if (C6954y.m36851z().m36886w()) {
                            TTSPlayerControl.playXDTTSText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_avoid_traffic_other_route), 1);
                        }
                    }
                    if (C6954y.m36851z().m36884u()) {
                        C4505a.m19873a().m19879a(new C4488b("asr_e_c_refresh_route"));
                        C4505a.m19873a().m19879a(new C4489c("asr_e_s_refresh_route_callback"));
                    }
                } else if (i12 == 1) {
                    if (C6954y.m36851z().m36886w()) {
                        C6741d.m33915k().m33926c(true);
                    }
                    C6954y.m36851z().m36854a(message.arg1, 0);
                    C6954y.m36851z().m36888y();
                    C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_string_rg_avoid_traffic_no_route), false);
                    if (C6954y.m36851z().m36884u()) {
                        C4505a.m19873a().m19879a(new C4488b("asr_e_c_refresh_route"));
                        C4505a.m19873a().m19879a(new C4489c("asr_e_s_refresh_route_callback"));
                    }
                    InterfaceC4704l interfaceC4704l4 = this.f34131e;
                    if (interfaceC4704l4 != null) {
                        interfaceC4704l4.mo19951E();
                    }
                } else if (i12 == 6) {
                    if (C6954y.m36851z().m36880q()) {
                        String strM36877n = C6954y.m36851z().m36877n();
                        if (C6954y.m36851z().m36882s()) {
                            C6769b.m34079b().m34080a().mo22750a(strM36877n);
                        } else {
                            C6769b.m34079b().m34080a().mo22754b(strM36877n);
                        }
                        break;
                    } else {
                        C6828x.m34987a().m35293g0();
                        C6954y.m36851z().m36854a(message.arg1, 0);
                        C6954y.m36851z().m36867e(message.arg2);
                        C6954y.m36851z().m36888y();
                        int iM36873j = C6954y.m36851z().m36873j();
                        C7411b.m39083r().m39087a("3.s.8", "" + iM36873j, null, null);
                        m37300f();
                        String strM36877n2 = C6954y.m36851z().m36877n();
                        int iM36870g = C6954y.m36851z().m36870g();
                        String strM36863d = C6954y.m36851z().m36863d();
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("RouteGuide", "CarLimitVoice-, onOtherRGInfo()111, voiceTips=" + strM36877n2 + ", voiceTipType=" + iM36870g + ", resonDesc=" + strM36863d);
                        }
                        if (!TextUtils.isEmpty(strM36863d)) {
                            this.f34131e.mo19984b(strM36863d);
                            C6823s.m34780f0().m34851a(strM36863d);
                        }
                        if (strM36877n2 != null) {
                            if (this.f34127a.m37140N() == 3 && TextUtils.isEmpty(strM36863d)) {
                                C6823s.m34780f0().m34851a(strM36877n2);
                            }
                            if (TTSPlayerControl.getTTSState() == 1) {
                                TTSPlayerControl.stopVoiceTTSOutput();
                                if (!C6954y.m36851z().m36886w()) {
                                    TTSPlayerControl.playFastRouteVoice();
                                }
                            }
                            if (C6954y.m36851z().m36886w()) {
                                C4338e.m19198E().m19236b(C4980b.m22793a(strM36877n2, "1319", false));
                            } else {
                                TTSPlayerControl.playTTS(new C4621c.a(strM36877n2).m20727a(true).m20729b("1319").m20734e(iM36870g == 1 ? TTSPlayerControl.CAR_LIMIT_VOICE_TAG : null).m20728a());
                            }
                        }
                    }
                } else if (i12 == 7 || i12 == 13 || i12 == 14) {
                    m37302z0(message);
                } else if (i12 == 11) {
                    C6828x.m34987a().m35338q(false);
                    C6828x.m34987a().m35215Z();
                    BNavigatorLogic bNavigatorLogic = this.f34127a;
                    if (bNavigatorLogic != null) {
                        bNavigatorLogic.m37197q();
                    }
                    m37300f();
                    BNRoutePlaner.getInstance().m20501g(3);
                    RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
                    if (routePlanNodeM22508g != null) {
                        ArrayList<Bundle> arrayList2 = new ArrayList<>();
                        BNRoutePlaner.getInstance().m20338a(arrayList2, new Bundle());
                        if (arrayList2.size() > 1) {
                            int i14 = arrayList2.get(arrayList2.size() - 1).getInt("nodeParkType", 0);
                            routePlanNodeM22508g.setParkType(i14);
                            EnumC7268i enumC7268i4 = EnumC7268i.ROUTE_PLAN;
                            if (enumC7268i4.m38111a()) {
                                enumC7268i4.m38105a("RGIndoorParkC", "end node parkType2:" + i14);
                            }
                        }
                    }
                    C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_offline_to_online_success), true);
                } else if (i12 == 12) {
                    m37298d(message.arg2);
                } else if (i12 == 15) {
                    C7411b.m39083r().m39087a("3.c.j.7.3", EnumC6746e.INSTANCE.m33957a(), null, null);
                    if (C6954y.m36851z().m36886w()) {
                        C6741d.m33915k().m33926c(true);
                    }
                    String strM36877n3 = C6954y.m36851z().m36877n();
                    int iM36870g2 = C6954y.m36851z().m36870g();
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("RouteGuide", "CarLimitVoice-, onOtherRGInfo()222, voiceContent=" + strM36877n3 + ", voiceContentType=" + iM36870g2);
                    }
                    TTSPlayerControl.playXDTTSText(new C4621c.a(strM36877n3).m20727a(true).m20725a("1311", strM36877n3).m20734e(iM36870g2 == 1 ? TTSPlayerControl.CAR_LIMIT_VOICE_TAG : null).m20728a());
                } else if (i12 == 19) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("RouteGuide", "onOtherRGInfo --> MSG_NAVI_CHECK_OTHER_ROUTE|CHECK_OTHER_ROUTE_STATUS_SWITCH_SUCCESS_WEXP");
                    }
                    C6954y.m36851z().m36867e(message.arg2);
                    if (message.arg2 == 100) {
                        C7046e.m37562a();
                    }
                    if (!C6823s.m34780f0().m34829Z() && C6954y.m36851z().m36886w()) {
                        C6741d.m33915k().m33933i();
                    }
                } else if (i12 == 20) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("RouteGuide", "onOtherRGInfo --> MSG_NAVI_CHECK_OTHER_ROUTE|CHECK_OTHER_ROUTE_STATUS_SUPPLY_DATA_NO_ROUTE");
                    }
                    C6954y.m36851z().f33847b = true;
                    if (!C6823s.m34780f0().m34913e(C6954y.m36851z().m36886w()) && C6954y.m36851z().m36886w()) {
                        C6741d.m33915k().m33933i();
                    }
                } else if (i12 == 21) {
                    C6954y.m36851z().m36854a(message.arg1, 0);
                    C6954y.m36851z().m36867e(message.arg2);
                    C6954y.m36851z().m36888y();
                    String strM36863d2 = C6954y.m36851z().m36863d();
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("RouteGuide", "onOtherRGInfo: force switch success reasonDesc=" + strM36863d2);
                    }
                    if (!TextUtils.isEmpty(strM36863d2) && !C4338e.m19198E().m19259t()) {
                        C6823s.m34780f0().m34835a(103, -1, strM36863d2, (String) null, 2, 2);
                    }
                }
                C6954y.m36851z().m36856a(false);
                break;
            case 4192:
                LogUtil.m37974e("RouteGuide", "MSG_NAVI_Type_UGC_ChangeRoadResult arg1=" + message.arg1);
                TipTool.onCreateToastDialog(C6784b.m34169g0().m34226e(), JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_avoid_traffic_no_route));
                break;
            case 4213:
                C7369k.m38753r().f35163s = true;
                C7370l.getInstance().m38780a(C6784b.m34169g0().m34226e());
                break;
            case 4214:
                C7369k.m38753r().f35163s = false;
                C7370l.getInstance().m38779a();
                break;
            case 4215:
                LogUtil.m37974e("RouteGuide", "MSG_NAVI_TYPE_RCTurnKind_Update =======msg.arg1 " + message.arg1 + "arg2 " + message.arg2);
                if (C6784b.m34170h0()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(message.arg1);
                    stringBuffer.append("d");
                    stringBuffer.append(message.arg2);
                    LogUtil.m37974e("RouteGuide", "format data " + ((Object) stringBuffer));
                    m37293a(stringBuffer.toString());
                }
                break;
            case 4217:
                int i15 = message.arg1;
                if (i15 == 1) {
                    str = this.f34129c + "f1";
                    this.f34130d = "f1";
                } else if (i15 == 2) {
                    String str2 = this.f34129c + "f0";
                    this.f34130d = "f0";
                    str = str2;
                } else if (i15 == 4) {
                    str = "g1" + this.f34130d;
                    this.f34129c = "g1";
                } else if (i15 == 8) {
                    str = "g0" + this.f34130d;
                    this.f34129c = "g0";
                } else if (i15 == 5) {
                    this.f34129c = "g1";
                    this.f34130d = "f1";
                    str = "g1,f1";
                } else if (i15 == 9) {
                    this.f34129c = "g0";
                    this.f34130d = "f1";
                    str = "g0,f1";
                } else if (i15 == 6) {
                    this.f34129c = "g1";
                    this.f34130d = "f0";
                    str = "g1,f0";
                } else if (i15 == 10) {
                    this.f34129c = "g0";
                    this.f34130d = "f0";
                    str = "g0,f0";
                } else {
                    str = "g0,f0";
                }
                LogUtil.m37974e("RouteGuide", "MSG_NAVI_TYPE_RCRoadInfo_Update =======nChangeType " + i15 + "  roadInfo " + str);
                BNSettingManager.isShowJavaLog();
                if (C6784b.m34169g0().m34232i() != null) {
                    C6784b.m34169g0().m34232i().mo18911b(str);
                }
                break;
            case 4219:
                LogUtil.m37974e("RouteGuide", "peng enter otherRGInfo MSG_NAVI_TYPE_MAINSLAVE_VIADUCT_CHANGE");
                InterfaceC4704l interfaceC4704l5 = this.f34131e;
                if (interfaceC4704l5 != null) {
                    interfaceC4704l5.mo20021o(message.arg1);
                }
                break;
            case 4396:
                LogUtil.m37974e("RouteGuide", "onOtherRGInfo: --> MSG_NAVI_TYPE_HUD_GetRouteInfo");
                this.f34127a.m37161a(Boolean.TRUE);
                break;
            case 4404:
                int i16 = message.arg1;
                int i17 = message.arg2;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RouteGuide", "MSG_NAVI_TYPE_DrivingRoute_HasHide arg1= " + i16 + " arg2= " + i17);
                }
                int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
                C7411b.m39083r().m39087a("3.s.9", "" + i16, "" + selectRouteIdx, "" + i17);
                if (C5256l.m25012f().f25699b && (((int) Math.pow(2.0d, C5256l.m25012f().f25702e)) & i17) != 0) {
                    C5256l.m25012f().f25699b = false;
                    C6784b.m34169g0().m34244u().m37279p();
                }
                C6828x.m34987a().m35249b(i17);
                break;
            case 4405:
                LogUtil.m37974e("RouteGuide", "MSG_NAVI_TYPE_SpeedLimit_Update =======msg.arg1 " + message.arg1 + "  msg.arg2 " + message.arg2);
                C5254j.m24998g().f25686i = message.arg1;
                break;
            case 4414:
                LogUtil.m37974e("RouteGuide", "safe MSG_NAVI_SessionIDChange arg1= ");
                C4929a.m22560i().m22571a(C6784b.m34169g0().m34220c(), 2, false);
                break;
            case 4417:
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RouteGuide", "safe MSG_NAVI_ROUTE_COMMON_INFO arg1 = " + message.arg1);
                }
                int i18 = message.arg1;
                if (i18 == 1) {
                    BNavigatorLogic bNavigatorLogic2 = this.f34127a;
                    if (bNavigatorLogic2 != null && bNavigatorLogic2.m37121C() != null) {
                        this.f34127a.m37121C().m37245b().m34511a(message.arg2);
                    }
                    m37306b(message.arg2);
                } else if (i18 == 2) {
                    m37306b(message.arg2);
                    if (EnumC5120b.INSTANCE.m23681f() < 1) {
                        C6828x.m34987a().m35318l0();
                        C6929b0.m36405D().m36408B();
                    }
                    InterfaceC4704l interfaceC4704l6 = this.f34131e;
                    if (interfaceC4704l6 != null) {
                        interfaceC4704l6.mo20016m(message.arg2);
                    }
                } else if (i18 == 3) {
                    C6806g.f32247a.m34475a(message.arg2, RoutePlanNode.POI_TYPE_Parking);
                } else if (i18 == 4) {
                    C6806g.f32247a.m34481b(message.arg2, RoutePlanNode.POI_TYPE_Parking);
                } else if (i18 == 5) {
                    BNavigatorLogic bNavigatorLogic3 = this.f34127a;
                    if (bNavigatorLogic3 != null && bNavigatorLogic3.m37121C() != null) {
                        this.f34127a.m37121C().m37245b().m34512a(message.arg2, RoutePlanNode.POI_TYPE_Parking);
                    }
                    m37306b(message.arg2);
                }
                break;
            case 4451:
                EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
                if (enumC7268i5.m38120d()) {
                    enumC7268i5.m38122e("RouteGuide", "MSG_NAVI_TYPE_StaticRouteInfo --> subType =" + message.arg1 + " arg2 :" + message.arg2);
                }
                C6954y.m36851z().m36854a(29, 0);
                C6954y.m36851z().m36888y();
                m37302z0(message);
                break;
            case 4479:
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RouteGuide", "Message_Type_Success_BuildDynamicGuide msg.arg1 = " + message.arg1 + ", msg.arg2 = " + message.arg2);
                }
                new C5342a(null).m25495e();
                break;
            case 4485:
                LogUtil.m37974e("RouteGuide", "MESSAGE_TYPE_LINKSPEED_LIMIT_UPDATE =======msg.arg1 " + message.arg1 + "  msg.arg2 " + message.arg2);
                C5254j.m24998g().f25687j = message.arg1;
                break;
            case 4496:
                EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
                if (enumC7268i6.m38120d()) {
                    enumC7268i6.m38122e("RouteGuide", "MESSAGE_TYPE_INDOOR_CROSS_FLOOR_YAW --> subType =" + message.arg1 + " arg2 :" + message.arg2);
                }
                C6806g.f32247a.m34489f();
                break;
            case 4498:
                EnumC7268i enumC7268i7 = EnumC7268i.PRO_NAV;
                if (enumC7268i7.m38120d()) {
                    enumC7268i7.m38122e("RouteGuide", "NL_UI_Message_Type_IndoorVDRLoc_Quality --> subType =" + message.arg1 + " arg2 :" + message.arg2);
                }
                C6813d.m34556K().m34614b(message.arg1);
                if (!C6813d.m34556K().m34637p() && (i10 = message.arg1) < 2 && i10 > 0) {
                    C6813d.m34556K().m34624e(true);
                    TTSPlayerControl.playTTS("当前定位信号弱，请谨慎驾驶", 1);
                    break;
                }
                break;
            case 4499:
                EnumC7268i enumC7268i8 = EnumC7268i.PRO_NAV;
                if (enumC7268i8.m38120d()) {
                    enumC7268i8.m38122e("RouteGuide", "NL_UI_Message_Type_IndoorNet_Quality --> subType =" + message.arg1 + " arg2 :" + message.arg2);
                }
                if (!C6813d.m34556K().m34638q() && (i11 = message.arg1) < 2 && i11 > 0) {
                    C6813d.m34556K().m34626f(true);
                    TTSPlayerControl.playTTS("手机网络信号弱，室内导航可能延迟，请谨慎驾驶", 1);
                    break;
                }
                break;
            case 4504:
                EnumC7268i enumC7268i9 = EnumC7268i.PRO_NAV;
                if (enumC7268i9.m38120d()) {
                    enumC7268i9.m38122e("RouteGuide", "NL_UI_Message_Type_Car_Park_Guide --> subType =" + message.arg1 + " arg2 :" + message.arg2);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37305a(Activity activity, String str, Bundle bundle, EnumC5238a enumC5238a) {
        int i10 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.TotalDist);
        int i11 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.RemainDist);
        String string = bundle.getString("road_name");
        int i12 = 100;
        if (i11 > 0 && i10 > 0) {
            i12 = ((i10 - i11) * 100) / i10;
        }
        int i13 = i12;
        Bitmap bitmap = ((BitmapDrawable) C6929b0.m36405D().m36426d(C6929b0.m36405D().m36435g().getString("icon_name"))).getBitmap();
        LogUtil.m37974e("RouteGuide", "enlargeMapType=" + str + "action=" + enumC5238a + ", remainedDistance=" + i11 + ",totalDistance=" + i10 + ", progress=" + i13);
        if (!"Raster".equals(str) && !"Street".equals(str)) {
            if ("Dynamic".equals(str)) {
                if (this.f34133g == null) {
                    this.f34133g = new C7532f(activity);
                }
                try {
                    ((C5681b) this.f34131e).m27702a(enumC5238a, this.f34133g, i11 + "", i13, string, bitmap);
                    return;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (this.f34132f == null) {
            ImageView imageView = new ImageView(activity);
            this.f34132f = imageView;
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f34132f.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        boolean zEquals = "Raster".equals(str);
        ImageView imageView2 = this.f34132f;
        if (zEquals) {
            imageView2.setBackgroundDrawable(new BitmapDrawable(C6938i.m36542u().m36558c()));
            this.f34132f.setImageBitmap(C6938i.m36542u().m36553b());
        } else {
            imageView2.setImageBitmap(C6938i.m36542u().m36558c());
            this.f34132f.setBackgroundResource(R.color.transparent);
        }
        try {
            ((C5681b) this.f34131e).m27702a(enumC5238a, this.f34132f, i11 + "", i13, string, bitmap);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: a0 */
    public void mo20220a0(Message message) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "onGpsLostWifiSwitchTip: " + message + SystemInfoUtil.COMMA + message.arg1 + SystemInfoUtil.COMMA + message.arg2);
        }
        if (message != null && message.arg1 == 1 && C4820j.m21710e()) {
            C6828x.m34987a().m35150C().mo35406h();
        } else {
            C4667c.m21096b().m21099a(15, 14);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m37306b(int i10) {
        Bundle bundle = new Bundle();
        if (!JNIGuidanceControl.getInstance().getViaPoint(i10, bundle)) {
            LogUtil.m37974e("RouteGuide", "onArriveViaPoint: Error --> GetViaPoint returns false");
            return;
        }
        LogUtil.m37974e("RouteGuide", "onArriveViaPoint: index --> " + i10 + ", bundle: " + bundle);
        int i11 = (int) (bundle.getDouble("x") * 100000.0d);
        int i12 = (int) (bundle.getDouble("y") * 100000.0d);
        bundle.getInt(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
        C5119a c5119aM23661a = EnumC5120b.INSTANCE.m23661a(new GeoPoint(i11, i12));
        InterfaceC7030a interfaceC7030a = this.f34128b;
        if (interfaceC7030a != null) {
            interfaceC7030a.mo37326a(10, 0, 0, c5119aM23661a);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: b0 */
    public void mo20223b0(Message message) {
        Bundle bundleM37286A0 = m37286A0(message);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onSimpleBoardUpdate: -> data : ");
            sb2.append(bundleM37286A0 == null ? bundleM37286A0 : bundleM37286A0.toString());
            enumC7268i.m38122e("RouteGuide", sb2.toString());
        }
        int i10 = message.what;
        if (i10 == 4407) {
            C6942m.m36610w().m36620b(bundleM37286A0);
        } else if (i10 == 4410) {
            C6939j.m36577e().m36579a(bundleM37286A0);
        }
    }

    /* JADX INFO: renamed from: c */
    public BNHighwayInfo m37307c() {
        BNHighwayInfo bNHighwayInfo = new BNHighwayInfo();
        bNHighwayInfo.directionText = C6942m.m36610w().m36613a();
        bNHighwayInfo.exitRemainDist = C6942m.m36610w().m36630i();
        bNHighwayInfo.exitCode = C6942m.m36610w().m36626e();
        bNHighwayInfo.exitName = C6942m.m36610w().m36629h();
        bNHighwayInfo.gateName = C6942m.m36610w().m36632k();
        bNHighwayInfo.gateRemainDist = C6942m.m36610w().m36633l();
        bNHighwayInfo.serviceName = C6942m.m36610w().m36637p();
        bNHighwayInfo.service2Name = C6942m.m36610w().m36635n();
        bNHighwayInfo.serviceRemainDist = C6942m.m36610w().m36638q();
        bNHighwayInfo.service2RemainDist = C6942m.m36610w().m36636o();
        bNHighwayInfo.highWayName = C6942m.m36610w().m36625d();
        return bNHighwayInfo;
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: c0 */
    public void mo20225c0(Message message) {
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: d0 */
    public void mo20227d0(Message message) {
        Bundle bundleM37286A0 = m37286A0(message);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onSimpleBoardShow:  data : ");
            sb2.append(bundleM37286A0 == null ? bundleM37286A0 : bundleM37286A0.toString());
            enumC7268i.m38122e("RouteGuide", sb2.toString());
        }
        int i10 = message.what;
        if (i10 == 4406) {
            C6942m.m36610w().m36620b(bundleM37286A0);
        } else if (i10 == 4409) {
            C6939j.m36577e().m36579a(bundleM37286A0);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: e */
    public void mo20228e(Message message) {
        StringBuilder sb2 = new StringBuilder("ExpandMap type onDestStreetViewDownloadSuccess, data = ");
        Bundle data = message.getData();
        Bundle data2 = message.getData();
        Bundle string = data2;
        if (data != null) {
            string = data2.toString();
        }
        sb2.append(string);
        LogUtil.m37974e("RouteGuide", sb2.toString());
        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410342", "410342");
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: e0 */
    public void mo20229e0(Message message) {
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m != null) {
            c7008cM34236m.m37247c().m34658a(message.arg1);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: f0 */
    public void mo20231f0(Message message) {
        int i10 = message.arg1;
        if (i10 == 1) {
            C4505a.m19873a().m19879a(new C4489c("asr_e_c_light_stop_10s"));
        } else if (i10 == 2) {
            C4505a.m19873a().m19879a(new C4489c("asr_e_c_has_reversible_lanes"));
        } else {
            if (i10 != 3) {
                return;
            }
            C4505a.m19873a().m19879a(new C4489c("asr_e_c_in_ugc_road_30s"));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: g */
    public void mo20232g(Message message) {
        LogUtil.m37974e("RouteGuide", "onDynamicWindowHide");
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            interfaceC4704l.mo19982b(this.f34127a.m28777c(), "Dynamic", (Bundle) message.obj);
        }
        Bundle bundle = (Bundle) message.obj;
        C6938i.m36542u().m36547a(bundle);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "dingbbin setLatestAddDistance " + C6938i.m36542u().m36567k() + " onDynamicWindowHide");
        }
        if (C6938i.m36542u().m36550a()) {
            C6784b.m34169g0().m34249z();
            C6851a.m35113X1().m35307j(false);
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            m37294a(RouteGuideParams.RasterType.COMMON_WINDOW, 3, bundle);
            C7411b.m39083r().m39087a("3.q", null, null, "99");
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onDynamicWindowHide: not hide:" + message);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: g0 */
    public void mo20233g0(Message message) {
        C6784b.m34169g0().m34248y().m34988a();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: h */
    public void mo20234h(Message message) {
        LogUtil.m37974e("RouteGuide", "Assist UPDATE");
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: h0 */
    public void mo20235h0(Message message) {
        LogUtil.m37974e("RouteGuide", "onGPSWeak ->");
        C6823s.m34780f0().m34822S();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: i */
    public void mo20236i(Message message) {
        Bundle bundleM36435g;
        LogUtil.m37974e("RouteGuide", "ExpandMap type onVectorExpandMapUpdate");
        if (C6741d.m33915k().m33928d() || (RouteGuideFSM.getInstance().getTopState() != null && RGFSMTable.FsmState.EnlargeRoadmap.equalsIgnoreCase(RouteGuideFSM.getInstance().getTopState()))) {
            LogUtil.m37974e("RouteGuide", "ExpandMap type onVectorExpandMapUpdate VectorExpandMapUpdate, args: " + message.arg1 + ", " + message.arg2);
            Bundle bundleM37286A0 = m37286A0(message);
            if (bundleM37286A0 == null) {
                LogUtil.m37974e("RouteGuide", "ExpandMap type onVectorExpandMapUpdate getVectorExpandMapInfo failed!");
                return;
            }
            Bundle bundleM36559c = C6938i.m36542u().m36559c(true, bundleM37286A0);
            if ((bundleM36559c.containsKey("resid") ? bundleM36559c.getInt("resid") : -1) <= 0 && (bundleM36435g = C6929b0.m36405D().m36435g()) != null && bundleM36435g.containsKey("resid")) {
                bundleM36559c.putInt("resid", bundleM36435g.getInt("resid"));
            }
            C6828x.m34987a().m35233a(bundleM36559c, false);
            m37294a(RouteGuideParams.RasterType.VECTOR, 2, bundleM36559c);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: i0 */
    public void mo20237i0(Message message) {
        C5254j.m24998g().m25006c(message.arg1 == 0);
        C6851a.m35113X1().m35188O1();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: j */
    public void mo20238j(Message message) {
        StringBuilder sb2 = new StringBuilder("ExpandMap type handleDirectBoardUpdateMsg, data = ");
        sb2.append(message.getData() == null ? message.getData() : message.getData().toString());
        LogUtil.m37974e("RouteGuide", sb2.toString());
        m37288C0(message);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: j0 */
    public void mo20239j0(Message message) {
        C6944o.m36715e().m36721b(message.arg1 == 1);
        if (message.arg1 == 1) {
            C4505a.m19873a().m19879a(new C4489c("asr_e_s_jamming_road"));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: k */
    public void mo20240k(Message message) {
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: k0 */
    public void mo20241k0(Message message) {
        BNavigatorLogic bNavigatorLogic = this.f34127a;
        if (bNavigatorLogic != null && C5232a.f25532j != 2 && bNavigatorLogic.m37140N() == 1 && ((this.f34127a.m37135J() == 1 || this.f34127a.m37135J() == 7) && EnumC4802b.FUNC_INDOOR_PACK.m21675b())) {
            C6813d.m34556K().m34609a(message.arg1);
            return;
        }
        C6813d.m34556K().m34609a(0);
        if (!LogUtil.LOGGABLE || this.f34127a == null) {
            return;
        }
        LogUtil.m37974e("RouteGuide", "onNaviModeSwitch->非驾车导航场景！Vehicle=" + this.f34127a.m37140N() + " SceneType=" + this.f34127a.m37135J() + ", func:" + EnumC4802b.FUNC_INDOOR_PACK.m21675b());
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: l */
    public void mo20242l(Message message) {
        LogUtil.m37974e("RouteGuide", "Assist HIDE");
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: l0 */
    public void mo20243l0(Message message) {
        C5367a.m25758d(4);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: m */
    public void mo20244m(Message message) {
        LogUtil.m37974e("RouteGuide", "ExpandMap type onRasterExpandMapUpdate, data = " + message.getData());
        m37291F0(message);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: m0 */
    public void mo20245m0(Message message) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGUgcComponent").m19123a(10010).m19124a(message).m19126a();
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: n */
    public void mo20246n(Message message) {
        LogUtil.m37974e("RouteGuide", "ExpandMap type onDirectBoardHide");
        m37287B0(message);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: n0 */
    public void mo20247n0(Message message) {
        Bundle bundleM37286A0 = m37286A0(message);
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("ServiceArea-onDirectionBoardUpdate-> bundle=");
            sb2.append(bundleM37286A0 == null ? "null" : bundleM37286A0.toString());
            LogUtil.m37974e("RouteGuide", sb2.toString());
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: o */
    public void mo20248o(Message message) {
        if (!C5254j.m24998g().m25005b()) {
            C5254j.m24998g().m25004b(true);
        }
        Bundle bundle = new Bundle();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        C5480u c5480u = c5978bM34245v != null ? (C5480u) c5978bM34245v.m25968b(C5480u.class) : null;
        int iM26655c = c5480u != null ? c5480u.m26655c() : 0;
        bundle.putInt("KEY_TYPE", 4383);
        bundle.putInt("KEY_INTERVAL_CAMERA_SPEED_LIMIT", message.arg1);
        bundle.putInt("KEY_INTERVAL_CAMERA_LENGTH", message.arg2);
        bundle.putInt("KEY_INTERVAL_CAMERA_REMAIN_AVERAGE_SPEED", iM26655c);
        LogUtil.m37974e("RouteGuide", "onIntervalCameraOutMapShow ->" + bundle);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: o0 */
    public void mo20249o0(Message message) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "onVDRGuideForLostGps: " + message);
        }
        C6851a.m35113X1().m35150C().mo35398a(message);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: p */
    public void mo20250p(Message message) {
        Bundle bundleM37286A0 = m37286A0(message);
        LogUtil.m37974e("RouteGuide", "ExpandMap type onDestStreetViewUpdate, data = " + bundleM37286A0);
        if (bundleM37286A0 == null || bundleM37286A0.isEmpty()) {
            LogUtil.m37974e("RouteGuide", "!# onDestStreetViewUpdate failed!");
            return;
        }
        Bundle bundleM36555b = C6938i.m36542u().m36555b(true, bundleM37286A0);
        C6828x.m34987a().m35233a(bundleM36555b, false);
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            interfaceC4704l.mo19970a(this.f34127a.m28777c(), "Street", (Bundle) message.obj);
        }
        if (C6741d.m33915k().m33928d() || (RouteGuideFSM.getInstance().getTopState() != null && RGFSMTable.FsmState.EnlargeRoadmap.equalsIgnoreCase(RouteGuideFSM.getInstance().getTopState()))) {
            LogUtil.m37974e("RouteGuide", "!# onDestStreetViewUpdate, args: " + message.arg1 + ", " + message.arg2);
            m37294a(RouteGuideParams.RasterType.STREET, 2, bundleM36555b);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: p0 */
    public void mo20251p0(Message message) {
        m37297d();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: q */
    public void mo20252q(Message message) {
        m37289D0(message);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: q0 */
    public void mo20253q0(Message message) {
        BNavigatorLogic bNavigatorLogic = this.f34127a;
        if (bNavigatorLogic != null && C5232a.f25532j != 2 && bNavigatorLogic.m37140N() == 1 && (this.f34127a.m37135J() == 1 || this.f34127a.m37135J() == 7)) {
            C6813d.m34556K().m34640s();
            return;
        }
        C6813d.m34556K().m34618c(0);
        if (!LogUtil.LOGGABLE || this.f34127a == null) {
            return;
        }
        LogUtil.m37974e("RouteGuide", "onIndoorParkRouteInfoUpdate->非驾车导航场景！Vehicle=" + this.f34127a.m37140N() + " SceneType=" + this.f34127a.m37135J());
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: r */
    public void mo20254r(Message message) {
        LogUtil.m37974e("RouteGuide", "ExpandMap type onDestStreetViewShow()");
        Bundle bundleM37286A0 = m37286A0(message);
        if (bundleM37286A0 == null || bundleM37286A0.isEmpty()) {
            LogUtil.m37974e("RouteGuide", "ExpandMap type onDestStreetViewShow failed!");
            return;
        }
        C6851a.m35113X1().m35299h1();
        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410338", "410338");
        Bundle bundleM36555b = C6938i.m36542u().m36555b(false, bundleM37286A0);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "setCurrentAddDist " + C6938i.m36542u().m36566j() + " onDestStreetViewShow");
        }
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            interfaceC4704l.mo19989c(this.f34127a.m28777c(), "Street", (Bundle) message.obj);
        }
        if (!C6828x.m34987a().m35347s0()) {
            C7411b.m39083r().mo21702a("3.q.1.1", "7");
            return;
        }
        if (bundleM36555b != null) {
            if (C6938i.m36542u().m36570n() || C6938i.m36542u().m36571o()) {
                C6938i.m36542u().m36557b(true);
                C6828x.m34987a().m35233a(bundleM36555b, false);
                C6938i.m36542u().m36549a(true);
                m37296c(3);
                m37294a(RouteGuideParams.RasterType.STREET, 1, bundleM36555b);
                C6938i.m36542u().m36556b(98);
                C7411b.m39083r().m39087a("3.q", "98", null, null);
                int i10 = bundleM36555b.getInt(RouteGuideParams.RGKey.ExpandMap.StreetImageSource, -1);
                if (i10 != -1) {
                    C7411b.m39083r().m39087a("3.p.5", i10 == 2 ? "1" : "0", null, null);
                }
                m37299e();
            }
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: s */
    public void mo20255s(Message message) {
        LogUtil.m37974e("RouteGuide", "ExpandMap type onDynamicWindowShow");
        if (!C6828x.m34987a().m35347s0()) {
            C7411b.m39083r().mo21702a("3.q.1.1", "6");
            return;
        }
        if (BNCommSettingManager.getInstance().getVectorExpandMapVisible()) {
            C6851a.m35113X1().m35299h1();
            C6938i.m36542u().m36557b(true);
            m37295a(false, message);
            C6938i.m36542u().m36549a(true);
            C6851a.m35113X1().m35307j(true);
            C6828x.m34987a().m35339q0();
            m37296c(5);
            C6938i.m36542u().m36556b(99);
            C7411b.m39083r().m39087a("3.q", "99", null, null);
            m37299e();
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: s0 */
    public void mo20256s0(Message message) {
        m37304a(message.arg1, message.arg2);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: t */
    public void mo20257t(Message message) {
        LogUtil.m37974e("RouteGuide", "ExpandMap type onRasterExpandMapShow");
        m37301y0(message);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: t0 */
    public void mo20258t0(Message message) {
        C6929b0.m36405D().m36421b(message.arg1);
        C6949t.m36781t().m36789a(message.arg1);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: u */
    public void mo20259u(Message message) {
        Bundle bundleM37286A0 = m37286A0(message);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "ExpandMap type onDestStreetViewHide, data = " + bundleM37286A0);
        }
        if (bundleM37286A0 == null || bundleM37286A0.isEmpty()) {
            return;
        }
        C6938i.m36542u().m36547a(bundleM37286A0);
        LogUtil.m37974e("RouteGuide", "dingbbin setLatestAddDistance " + C6938i.m36542u().m36567k() + " onDestStreetViewHide");
        C6784b.m34169g0().m34249z();
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
        m37294a(RouteGuideParams.RasterType.STREET, 3, bundleM37286A0);
        C7411b.m39083r().m39087a("3.q", null, null, "98");
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            interfaceC4704l.mo19982b(this.f34127a.m28777c(), "Street", (Bundle) message.obj);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4562a, com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: u0 */
    public void mo20190u0(Message message) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "onVDRRestartDevice: " + message);
        }
        int i10 = message.arg1;
        boolean zM38711f = C7365g.m38703j().m38711f();
        C4906l c4906lM38704a = C7365g.m38703j().m38704a();
        if (i10 == 1) {
            if (zM38711f && (c4906lM38704a == null || c4906lM38704a.f23368k == 1)) {
                return;
            }
            C6851a.m35113X1().m35150C().mo35401c();
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: v */
    public void mo20260v(Message message) {
        LogUtil.m37974e("RouteGuide", "RGSimpleGuideModel=== onSimpleGuideInfoUpdate");
        Bundle bundleM37286A0 = m37286A0(message);
        if (bundleM37286A0 == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onSimpleGuideInfoUpdate: " + bundleM37286A0);
        }
        C6929b0.m36405D().f33557r = true;
        C6929b0.m36405D().m36438h(false);
        if (C6929b0.m36405D().m36449r()) {
            C6848a.m35100d().m35102a(false);
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_NAVI_READY);
        }
        int i10 = bundleM37286A0.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist);
        C6929b0.f33539z = bundleM37286A0;
        C6828x.m34987a().m35262c(bundleM37286A0.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.BroadType, 0));
        Bundle bundleM36409C = C6929b0.m36405D().m36409C();
        C6828x.m34987a().m35280e(bundleM36409C);
        C6942m.m36610w().m36624c(i10);
        if (bundleM36409C == null || !bundleM36409C.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName)) {
            C6942m.m36610w().m36617a((String) null);
        } else {
            String string = bundleM36409C.getString(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName);
            C6929b0.m36405D().m36433f(string);
            C6942m.m36610w().m36617a(string);
            InterfaceC4704l interfaceC4704l = this.f34131e;
            if (interfaceC4704l != null) {
                interfaceC4704l.onRoadNameUpdate(string);
            }
        }
        String string2 = bundleM37286A0.getString("road_name");
        bundleM37286A0.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainTime);
        String string3 = bundleM37286A0.getString("icon_name");
        InterfaceC4704l interfaceC4704l2 = this.f34131e;
        if (interfaceC4704l2 != null) {
            if (interfaceC4704l2 instanceof C5681b) {
                try {
                    ((C5681b) interfaceC4704l2).m27704a(string2, i10, string3, C6929b0.m36405D().m36426d(string3));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } else {
                interfaceC4704l2.mo19977a(string2, i10, string3);
            }
        }
        if (C6949t.m36781t().m36806l() && !C6949t.m36781t().m36802h()) {
            C6949t.m36781t().m36790a(BNRouteGuider.getInstance().getAddDist(), true);
        }
        C6848a.m35100d().m35105c();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: v0 */
    public void mo20261v0(Message message) {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(46, bundle);
        String string = bundle.getString("eventId");
        int i10 = bundle.getInt("eventType", -1);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onSetRealGraph(), msg = " + message + " eventID = " + string + " eventType = " + i10);
        }
        if (TextUtils.isEmpty(string) || !C6621l.m33293a(i10)) {
            return;
        }
        C6518b c6518b = new C6518b();
        long jUidCodecDecode = JNIGuidanceControl.getInstance().uidCodecDecode(string);
        c6518b.m32368a(C6519c.a.m32383b().m32388b(String.valueOf(string)).m32384a(C6613d.m33252b(1)).m32385a(String.valueOf(System.currentTimeMillis() / 1000)).m32390c(C6516d.m32357a(true)).m32389c(i10).m32387b(1).m32386a(), new b(this, i10, jUidCodecDecode));
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: w */
    public void mo20262w(Message message) {
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: w0 */
    public void mo20263w0(Message message) {
        boolean z10 = message.arg1 == 1;
        C5254j.m24998g().f25682e = z10;
        BNavigatorLogic bNavigatorLogic = this.f34127a;
        if (bNavigatorLogic == null) {
            return;
        }
        if (z10) {
            bNavigatorLogic.m37195p();
        } else {
            bNavigatorLogic.m37216z0();
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: x */
    public void mo20264x(Message message) {
        LogUtil.m37974e("RouteGuide", "ExpandMap type onDynamicWindowUpdate");
        if (C6741d.m33915k().m33928d()) {
            m37295a(true, message);
        }
        if (C6828x.m34987a().m35347s0()) {
            m37295a(true, message);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: x0 */
    public void mo20265x0(Message message) {
        C5254j.m24998g().m25008d(false);
        m37304a(0, 0);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: y */
    public void mo20266y(Message message) {
        LogUtil.m37974e("RouteGuide", "onIntervalCameraOutMapHide ->");
        C5254j.m24998g().m25004b(false);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: z */
    public void mo20267z(Message message) {
        LogUtil.m37974e("RouteGuide", "onHighwayInfoHide");
        C6942m.m36610w().m36642u();
        C6942m.m36610w().m36618a(false);
        C6941l.m36596d(false);
        C6828x.m34987a().m35270c1();
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            if (interfaceC4704l instanceof C5681b) {
                try {
                    ((C5681b) interfaceC4704l).m27703a(EnumC5238a.HIDE, m37307c());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } else {
                interfaceC4704l.mo19963W();
            }
        }
        Bundle bundleM37286A0 = m37286A0(message);
        if (bundleM37286A0 == null) {
            return;
        }
        int i10 = bundleM37286A0.containsKey(RouteGuideParams.RGKey.HighWayInfo.ExitRemainDist) ? bundleM37286A0.getInt(RouteGuideParams.RGKey.HighWayInfo.ExitRemainDist) : -1;
        m37303a(C5243b.a.f25576c);
        C7394g.m38980d().m38983a("3.4", "d" + i10 + "|h");
    }

    /* JADX INFO: renamed from: e */
    private static void m37299e() {
        if (C4338e.m19198E().m19256q()) {
            C4338e.m19198E().m19241d();
        }
        C6801b.m34390e().m34406c();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: b */
    public void mo20221b() {
        LogUtil.m37974e("RouteGuide", "onUGCEventTipsShow ->");
        C6929b0.f33535C = true;
        C6823s.m34780f0().m34898c0();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: b */
    public void mo20222b(Message message) {
        InterfaceC4704l interfaceC4704l;
        if (message == null || (interfaceC4704l = this.f34131e) == null) {
            return;
        }
        interfaceC4704l.mo19983b(message);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: c */
    public void mo20224c(Message message) {
        Bundle bundleM37286A0 = m37286A0(message);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onCurRoadNameUpdate, data = ");
            sb2.append(bundleM37286A0 == null ? bundleM37286A0 : bundleM37286A0.toString());
            enumC7268i.m38122e("RouteGuide", sb2.toString());
        }
        if (bundleM37286A0 != null && bundleM37286A0.containsKey("road_name")) {
            String string = bundleM37286A0.getString("road_name");
            C6929b0.m36405D().m36433f(string);
            C6942m.m36610w().m36617a(string);
            return;
        }
        C6942m.m36610w().m36617a((String) null);
    }

    /* JADX INFO: renamed from: c */
    private void m37296c(int i10) {
        boolean zRun = RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_SHOW);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "enterEnlargeState-> enlargeType=" + i10 + ", enterResult=" + zRun);
        }
        if (zRun) {
            BNRouteGuider.getInstance().setExpandMapStatics(true, i10);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: d */
    public void mo20226d(Message message) {
        C6801b.m34390e().m34400a(message);
    }

    /* JADX INFO: renamed from: d */
    private void m37297d() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuideVIA_ETA", "clearToolboxViaEta-> ");
        }
        C6828x.m34987a().m35318l0();
        C6929b0.m36405D().m36408B();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: f */
    public void mo20230f(Message message) {
        Bundle bundleM37286A0 = m37286A0(message);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onHighwayInfoShow, data = " + bundleM37286A0.toString());
        }
        boolean zM38137a = C7269i0.m38129a(C6784b.m34169g0().m34220c()).m38137a("carnet.connected", false);
        C6929b0.m36405D().m36438h(false);
        if (C6929b0.m36405D().m36449r()) {
            C6848a.m35100d().m35102a(false);
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_NAVI_READY);
        }
        C6942m.m36610w().m36615a(bundleM37286A0);
        InterfaceC4704l interfaceC4704l = this.f34131e;
        if (interfaceC4704l != null) {
            if (!(interfaceC4704l instanceof C5681b)) {
                interfaceC4704l.mo20027r0();
            } else {
                try {
                    ((C5681b) interfaceC4704l).m27703a(EnumC5238a.SHOW, m37307c());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        if (!zM38137a && C6942m.m36610w().m36641t()) {
            C6941l.m36596d(true);
            C6942m.m36610w().m36618a(true);
            C6848a.m35100d().m35104b(false);
            C6828x.m34987a().m35270c1();
        } else {
            C6941l.m36596d(false);
            C6942m.m36610w().m36618a(false);
        }
        m37303a(C5243b.a.f25574a);
        int i10 = bundleM37286A0.containsKey(RouteGuideParams.RGKey.HighWayInfo.ExitRemainDist) ? bundleM37286A0.getInt(RouteGuideParams.RGKey.HighWayInfo.ExitRemainDist) : -1;
        C7394g.m38980d().m38983a("3.4", "d" + i10 + "|s");
    }

    /* JADX INFO: renamed from: a */
    private void m37294a(String str, int i10, Bundle bundle) {
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: a */
    public void mo20218a() {
    }

    /* JADX INFO: renamed from: a */
    private void m37292a(Bundle bundle) {
        Bundle bundleM36435g;
        if (bundle != null) {
            if ((bundle.containsKey("resid") ? bundle.getInt("resid") : -1) > 0 || (bundleM36435g = C6929b0.m36405D().m36435g()) == null || !bundleM36435g.containsKey("resid")) {
                return;
            }
            bundle.putInt("resid", bundleM36435g.getInt("resid"));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4569h
    /* JADX INFO: renamed from: a */
    public void mo20219a(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("ExpandMap type onRasterExpandMapHide, data = ");
            sb2.append(message.getData() == null ? message.getData() : message.getData().toString());
            enumC7268i.m38122e("RouteGuide", sb2.toString());
        }
        m37290E0(message);
    }

    /* JADX INFO: renamed from: a */
    private void m37295a(boolean z10, Message message) {
        Bundle bundleM36435g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("RouteGuide", "ExpandMap type updateCommonWindowGuideInfo, args: " + message.arg1 + ", " + message.arg2);
        }
        if (!C6741d.m33915k().m33928d() && z10 && !RGFSMTable.FsmState.EnlargeRoadmap.equalsIgnoreCase(RouteGuideFSM.getInstance().getTopState())) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "updateCommonWindowGuideInfo: others");
                return;
            }
            return;
        }
        Bundle bundleM37286A0 = m37286A0(message);
        if (bundleM37286A0 != null) {
            Bundle bundleM36545a = C6938i.m36542u().m36545a(z10, bundleM37286A0);
            if ((bundleM36545a.containsKey("resid") ? bundleM36545a.getInt("resid") : -1) <= 0 && (bundleM36435g = C6929b0.m36405D().m36435g()) != null && bundleM36435g.containsKey("resid")) {
                bundleM36545a.putInt("resid", bundleM36435g.getInt("resid"));
            }
            bundleM36545a.putBoolean(RouteGuideParams.RGKey.ExpandMap.ENLARGE_DYNAMIC_MAP_TYPE, true);
            C6828x.m34987a().m35233a(bundleM36545a, false);
            m37294a(RouteGuideParams.RasterType.COMMON_WINDOW, z10 ? 2 : 1, bundleM36545a);
            return;
        }
        C7411b.m39083r().m39087a("3.q.1.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        LogUtil.m37974e("RouteGuide", "ExpandMap type onVectorExpandMapUpdate getVectorExpandMapInfo failed!");
    }

    /* JADX INFO: renamed from: a */
    public void m37303a(int i10) {
        C5243b c5243b;
        if (i10 != C5243b.a.f25576c) {
            c5243b = new C5243b();
            c5243b.m24820a(C6942m.m36610w().m36641t());
            c5243b.m24819a(C6942m.m36610w().m36613a());
            c5243b.m24818a(C6942m.m36610w().m36630i());
            c5243b.m24822b(C6942m.m36610w().m36626e());
            c5243b.m24824c(C6942m.m36610w().m36629h());
            c5243b.m24826d(C6942m.m36610w().m36632k());
            c5243b.m24821b(C6942m.m36610w().m36633l());
            c5243b.m24829g(C6942m.m36610w().m36637p());
            c5243b.m24828f(C6942m.m36610w().m36635n());
            c5243b.m24825d(C6942m.m36610w().m36638q());
            c5243b.m24823c(C6942m.m36610w().m36636o());
            c5243b.m24827e(C6942m.m36610w().m36625d());
        } else {
            c5243b = null;
        }
        BNRouteGuider.getInstance().messageCallback(2, i10, 0, c5243b);
    }

    /* JADX INFO: renamed from: a */
    private void m37293a(String str) {
        InterfaceC4734o interfaceC4734oM34232i = C6784b.m34169g0().m34232i();
        if (interfaceC4734oM34232i != null) {
            interfaceC4734oM34232i.mo18909a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37304a(int i10, int i11) {
        C6784b.m34169g0().m34245v().m20786j().m19141e("RGBucketGroupComponent").m19123a(2661).m19124a(Integer.valueOf(i10)).m19131b(Integer.valueOf(i11)).m19126a();
    }
}
