package com.baidu.navisdk.pronavi.newenergy.p151ui.charge;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.baidu.mapframework.talos.utils.TalosEventUtil;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.AbstractC7079a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.model.C5416b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.newenergy.C5892a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.talos.C5959d;
import com.baidu.navisdk.pronavi.talos.InterfaceC5957b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.talos.TalosManager;
import com.baidu.talos.core.data.ParamMap;
import com.baidu.talos.playground.container.BMTalosRootContainer;
import com.baidu.talos.view.Container;
import com.baidu.talos.view.TalosContainerViewInitParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public final class RGChargeStationListTalosComponent extends RGUiComponent<C5892a> implements InterfaceC5957b {

    /* JADX INFO: renamed from: s */
    private BMTalosRootContainer f28078s;

    /* JADX INFO: renamed from: t */
    private Bundle f28079t;

    /* JADX INFO: renamed from: u */
    private boolean f28080u;

    /* JADX INFO: renamed from: v */
    private AbstractC7079a f28081v;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.charge.RGChargeStationListTalosComponent$b */
    public static final class C5909b implements Container.StateListener {
        public C5909b(RGChargeStationListTalosComponent rGChargeStationListTalosComponent) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.charge.RGChargeStationListTalosComponent$c */
    public static final class C5910c extends AbstractRunnableC7425b {
        public C5910c() {
            super("");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            RGChargeStationListTalosComponent.this.mo25435a(-1, "rgcs_refresh", new HashMap());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.charge.RGChargeStationListTalosComponent$d */
    public static final class C5911d extends AbstractC7079a {
        public C5911d() {
            super(10000L);
        }

        @Override // com.baidu.navisdk.p159ui.util.AbstractC7079a
        public void onFinish() {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }
    }

    static {
        new C5908a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGChargeStationListTalosComponent(C5892a c5892a) {
        super(c5892a);
        c5892a.getClass();
        this.f28080u = true;
    }

    /* JADX INFO: renamed from: K */
    private final void m28748K() {
        C4338e c4338eM19198E;
        if (C6741d.m33915k().m33930f() && C6741d.m33915k().m33925b() && (c4338eM19198E = C4338e.m19198E()) != null) {
            c4338eM19198E.m19241d();
        }
    }

    /* JADX INFO: renamed from: L */
    private final boolean m28750L() {
        ViewGroup viewGroup = this.f34645j;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: M */
    private final void m28751M() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "startAutoHideTime: ");
        }
        AbstractC7079a abstractC7079a = this.f28081v;
        if (abstractC7079a != null) {
            abstractC7079a.cancel();
        }
        C5911d c5911d = new C5911d();
        this.f28081v = c5911d;
        c5911d.start();
    }

    /* JADX INFO: renamed from: N */
    private final void m28753N() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "stopAutoHideTime: ");
        }
        AbstractC7079a abstractC7079a = this.f28081v;
        if (abstractC7079a != null) {
            abstractC7079a.cancel();
        }
        this.f28081v = null;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m28759a(Map<String, ? extends Object> map) {
        RGRoutePlanFunc rGRoutePlanFunc;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addViaNode: " + map);
        }
        Object obj = map.get("uid");
        String str = obj != null ? (String) obj : null;
        Object obj2 = map.get("name");
        String str2 = obj2 != null ? (String) obj2 : null;
        Object obj3 = map.get("point_x");
        Double dValueOf = obj3 != null ? Double.valueOf(Double.parseDouble((String) obj3)) : GeoPoint.INVALID_VALUE_D;
        Object obj4 = map.get("point_y");
        Double dValueOf2 = obj4 != null ? Double.valueOf(Double.parseDouble((String) obj4)) : GeoPoint.INVALID_VALUE_D;
        double dDoubleValue = dValueOf.doubleValue();
        double d10 = ComplexPt.TEN_THOUSAND;
        GeoPoint geoPoint = new GeoPoint((int) (dDoubleValue * d10), (int) (dValueOf2.doubleValue() * d10));
        if ((str == null || str.length() == 0) ? EnumC5120b.INSTANCE.m23676c(geoPoint) : EnumC5120b.INSTANCE.m23668a(str)) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_has_been_add_via));
            return false;
        }
        C5119a c5119a = new C5119a();
        c5119a.setName(str2);
        c5119a.setGeoPoint(geoPoint);
        c5119a.setUID(str);
        c5119a.setIconType(1);
        c5119a.m23648c(IBNRouteResultManager.NearbySearchKeyword.Charging_Station);
        EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
        ArrayList<C5119a> arrayListM23679e = enumC5120b.m23679e();
        arrayListM23679e.getClass();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showAroundNeCsPoint --> -->viaNodeList.size = " + arrayListM23679e.size());
        }
        if (C4820j.m21710e()) {
            int iM37601i = C7050b.m37601i();
            if (arrayListM23679e.size() >= iM37601i) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "showAroundNeCsPoint --> 途经点数量大于" + iM37601i + " 个，直接返回！！！");
                }
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37785a(C4662R.string.nsdk_string_rg_max_add_via_exceeded, Integer.valueOf(iM37601i)));
                return false;
            }
        } else if (arrayListM23679e.size() >= BNSettingManager.getViaPointCount()) {
            if (EnumC7268i.f34756h0) {
                EnumC7268i.OPEN_SDK.m38126f(this.f22318g, "showAroundNeCsPoint --> " + BNSettingManager.getViaPointCount());
            }
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_over));
            return false;
        }
        BNRoutePlaner.getInstance().m20503h(1);
        C6929b0.f33537E = 1;
        enumC5120b.m23667a(c5119a, false);
        Bundle bundle = new Bundle();
        bundle.putBoolean("smart_sort_via", true);
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28243a(geoPoint, str2, str, 1, bundle);
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m28761b(Map<String, ? extends Object> map) {
        RGRoutePlanFunc rGRoutePlanFunc;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addViaNode: " + map);
        }
        Object obj = map.get("uid");
        String str = obj != null ? (String) obj : null;
        Object obj2 = map.get("name");
        String str2 = obj2 != null ? (String) obj2 : null;
        Object obj3 = map.get("point_x");
        Double dValueOf = obj3 != null ? Double.valueOf(Double.parseDouble((String) obj3)) : GeoPoint.INVALID_VALUE_D;
        Object obj4 = map.get("point_y");
        Double dValueOf2 = obj4 != null ? Double.valueOf(Double.parseDouble((String) obj4)) : GeoPoint.INVALID_VALUE_D;
        double dDoubleValue = dValueOf.doubleValue();
        double d10 = ComplexPt.TEN_THOUSAND;
        GeoPoint geoPoint = new GeoPoint((int) (dDoubleValue * d10), (int) (dValueOf2.doubleValue() * d10));
        RoutePlanNode routePlanNode = new RoutePlanNode();
        routePlanNode.setName(str2);
        routePlanNode.setGeoPoint(geoPoint);
        routePlanNode.setUID(str);
        routePlanNode.setIconType(1);
        routePlanNode.setFrom(0);
        routePlanNode.setNodeType(0);
        BNRoutePlaner.getInstance().m20503h(0);
        C6929b0.f33537E = 14;
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28235a(routePlanNode, 0, (Bundle) null);
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    private final BMTalosRootContainer m28762c(String str) {
        TalosContainerViewInitParams talosContainerViewInitParamsBuild = new TalosContainerViewInitParams.Builder().packageName("bdmap.aide.yfPage").moudleName("BMNavNewEnergyInRows").keepLoading(false).stateListener(new C5909b(this)).build();
        this.f28080u = C7080b.m37800b();
        Bundle bundle = new Bundle();
        bundle.putString("dayNightStyle", String.valueOf(this.f28080u ? 1 : 0));
        if (str != null) {
            bundle.putString("uid", str);
        }
        EnumC7268i enumC7268i = EnumC7268i.TALOS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "createTalosView mIsCurDayStyle:" + this.f28080u + ", bundle:" + bundle);
        }
        BMTalosRootContainer bMTalosRootContainerCreateTalosContainer = TalosManager.getTalosContainerViewManager().createTalosContainer(((C5892a) m21129l()).mo20781e(), talosContainerViewInitParamsBuild, bundle);
        C5959d.a aVarM29036a = new C5959d.a().m29036a("CS");
        C cM21129l = m21129l();
        cM21129l.getClass();
        C5959d c5959dM29037a = aVarM29036a.m29035a((C5978b) cM21129l).m29034a(this).m29037a();
        if (bMTalosRootContainerCreateTalosContainer != null) {
            bMTalosRootContainerCreateTalosContainer.setEventListener(c5959dM29037a);
        }
        if (str != null) {
            HashMap map = new HashMap();
            map.put("mgDataId", str);
            mo25435a(-1, "idss_click_mgdata_id", map);
        }
        return bMTalosRootContainerCreateTalosContainer;
    }

    /* JADX INFO: renamed from: e */
    private final void m28765e(boolean z10) {
        BMTalosRootContainer.OnEventListener eventListener;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideList:" + z10);
        }
        m28753N();
        this.f28079t = null;
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.f34645j;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        BMTalosRootContainer bMTalosRootContainer = this.f28078s;
        if (bMTalosRootContainer != null && (eventListener = bMTalosRootContainer.getEventListener()) != null) {
            ((C5959d) eventListener).m29032b();
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f28078s;
        if (bMTalosRootContainer2 != null) {
            bMTalosRootContainer2.onPause((ParamMap) null);
        }
        BMTalosRootContainer bMTalosRootContainer3 = this.f28078s;
        if (bMTalosRootContainer3 != null) {
            bMTalosRootContainer3.destroy();
        }
        this.f28078s = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    private final ViewGroup.MarginLayoutParams m28766f(int i10) {
        int iM28767g = m28767g(i10);
        int iM37599g = i10 == 2 ? C7050b.m37599g() : -1;
        int iM35416a = i10 == 2 ? C6854a.m35415c().m35416a() + C7050b.m37578a(false, ((C5892a) m21129l()).m26182G()) : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(iM37599g, iM28767g);
        marginLayoutParams.leftMargin = iM35416a;
        return marginLayoutParams;
    }

    /* JADX INFO: renamed from: g */
    private final int m28767g(int i10) {
        if (i10 != 2) {
            return C6378a.f29433a.m31099d() / 2;
        }
        int iM31101e = C6378a.f29433a.m31101e();
        return C6784b.m34169g0().m34244u().mo21352h() ? iM31101e - C7050b.m37608p() : iM31101e;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: H */
    public void mo28738H() {
        super.mo28738H();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handlerYawing: ");
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateStyle day:" + z10 + ", mIsCurDayStyle:" + this.f28080u);
        }
        if (this.f28080u == z10) {
            return;
        }
        this.f28080u = z10;
        HashMap map = new HashMap();
        map.put(StyleAttr.NAME_STYLE, new Integer(z10 ? 1 : 0));
        mo25435a(-1, "com_onDayNightChange", map);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGChargeStationListComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.navi_rg_new_energy_charge_list_layout;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.charge.RGChargeStationListTalosComponent$a */
    public static final class C5908a {
        public /* synthetic */ C5908a(C15509j c15509j) {
            this();
        }

        private C5908a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        BMTalosRootContainer bMTalosRootContainer = this.f28078s;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.onResume(((C5892a) m21129l()).mo20781e(), (ParamMap) null);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        BMTalosRootContainer.OnEventListener eventListener;
        super.mo19494f();
        BMTalosRootContainer bMTalosRootContainer = this.f28078s;
        if (bMTalosRootContainer != null && (eventListener = bMTalosRootContainer.getEventListener()) != null) {
            ((C5959d) eventListener).m29032b();
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f28078s;
        if (bMTalosRootContainer2 != null) {
            bMTalosRootContainer2.onPause((ParamMap) null);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        BMTalosRootContainer.OnEventListener eventListener;
        super.mo19427e();
        m28753N();
        BMTalosRootContainer bMTalosRootContainer = this.f28078s;
        if (bMTalosRootContainer != null && (eventListener = bMTalosRootContainer.getEventListener()) != null) {
            C5959d c5959d = (C5959d) eventListener;
            c5959d.m29032b();
            c5959d.m29031a();
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f28078s;
        if (bMTalosRootContainer2 != null) {
            bMTalosRootContainer2.destroy();
        }
        this.f28078s = null;
        this.f28079t = null;
    }

    /* JADX INFO: renamed from: c */
    private final void m28764c(Map<String, ? extends Object> map) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "removeViaNode: " + map);
        }
        Object obj = map.get("uid");
        String str = obj != null ? (String) obj : null;
        Object obj2 = map.get("point_x");
        Double dValueOf = obj2 != null ? Double.valueOf(Double.parseDouble((String) obj2)) : GeoPoint.INVALID_VALUE_D;
        Object obj3 = map.get("point_y");
        Double dValueOf2 = obj3 != null ? Double.valueOf(Double.parseDouble((String) obj3)) : GeoPoint.INVALID_VALUE_D;
        double dDoubleValue = dValueOf.doubleValue();
        double d10 = ComplexPt.TEN_THOUSAND;
        GeoPoint geoPoint = new GeoPoint((int) (dDoubleValue * d10), (int) (dValueOf2.doubleValue() * d10));
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        C5416b.m26061p().m26069a(new GeoPoint(geoPoint), str);
        C6828x.m34987a().m35155D1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m28760b(RGChargeStationListTalosComponent rGChargeStationListTalosComponent, Map map) {
        rGChargeStationListTalosComponent.getClass();
        map.getClass();
        rGChargeStationListTalosComponent.m28764c((Map<String, ? extends Object>) map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m28763c(RGChargeStationListTalosComponent rGChargeStationListTalosComponent, Map map) {
        rGChargeStationListTalosComponent.getClass();
        map.getClass();
        rGChargeStationListTalosComponent.m28761b((Map<String, ? extends Object>) map);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onConfigurationChanged: " + configuration);
        }
        if (this.f28079t != null) {
            m28755a(new Bundle(this.f28079t), this.f34650o, true);
            C7424a.m39134a((AbstractRunnableC7425b) new C5910c(), 200L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        switch (c4323a.m19143f()) {
            case 1:
                m28748K();
                m28755a((Bundle) c4323a.m19128a("paramA", (Object) null), this.f34650o, false);
                m28751M();
                break;
            case 2:
                if (m28750L()) {
                    m28757a(this, false, 1, null);
                }
                break;
            case 3:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m28750L()));
            case 4:
                try {
                    final Map map = (Map) c4323a.m19127a("paramA");
                    ((C5892a) m21129l()).mo20781e().runOnUiThread(new Runnable() { // from class: com.baidu.navisdk.pronavi.newenergy.ui.charge.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            RGChargeStationListTalosComponent.m28756a(this.f28088a, map);
                        }
                    });
                    return C4330h.m19157a().m19159a(Boolean.TRUE);
                } catch (Exception e10) {
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38117c()) {
                        enumC7268i2.m38115c("ADD_VIA err: " + e10.getCause());
                        enumC7268i2.m38115c("ADD_VIA err: " + e10.getStackTrace());
                    }
                    return C4330h.m19157a().m19159a(Boolean.FALSE);
                }
            case 5:
                try {
                    final Map map2 = (Map) c4323a.m19127a("paramA");
                    ((C5892a) m21129l()).mo20781e().runOnUiThread(new Runnable() { // from class: com.baidu.navisdk.pronavi.newenergy.ui.charge.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            RGChargeStationListTalosComponent.m28760b(this.f28086a, map2);
                        }
                    });
                    return C4330h.m19157a().m19159a(Boolean.TRUE);
                } catch (Exception e11) {
                    EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                    if (enumC7268i3.m38117c()) {
                        enumC7268i3.m38115c("REMOVE_VIA err: " + e11.getCause());
                        enumC7268i3.m38115c("REMOVE_VIA err: " + e11.getLocalizedMessage());
                    }
                    return C4330h.m19157a().m19159a(Boolean.FALSE);
                }
            case 6:
                try {
                    final Map map3 = (Map) c4323a.m19127a("paramA");
                    ((C5892a) m21129l()).mo20781e().runOnUiThread(new Runnable() { // from class: com.baidu.navisdk.pronavi.newenergy.ui.charge.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            RGChargeStationListTalosComponent.m28763c(this.f28084a, map3);
                        }
                    });
                    return C4330h.m19157a().m19159a(Boolean.TRUE);
                } catch (Exception e12) {
                    EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
                    if (enumC7268i4.m38117c()) {
                        enumC7268i4.m38115c("CHANG_DEST err: " + e12.getCause());
                        enumC7268i4.m38115c("CHANG_DEST err: " + e12.getLocalizedMessage());
                    }
                    return C4330h.m19157a().m19159a(Boolean.FALSE);
                }
        }
        return super.mo19154a(c4323a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28756a(RGChargeStationListTalosComponent rGChargeStationListTalosComponent, Map map) {
        rGChargeStationListTalosComponent.getClass();
        map.getClass();
        rGChargeStationListTalosComponent.m28759a((Map<String, ? extends Object>) map);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28757a(RGChargeStationListTalosComponent rGChargeStationListTalosComponent, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        rGChargeStationListTalosComponent.m28765e(z10);
    }

    /* JADX INFO: renamed from: a */
    private final void m28755a(Bundle bundle, int i10, boolean z10) {
        C20221e0 c20221e0;
        BMTalosRootContainer.OnEventListener eventListener;
        ViewParent parent;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showList: " + bundle + ", " + i10 + ", " + z10);
        }
        if (bundle == null) {
            return;
        }
        Bundle bundle2 = this.f28079t;
        if (bundle2 != null) {
            bundle2.clear();
            c20221e0 = C20221e0.f100007a;
        } else {
            c20221e0 = null;
        }
        if (c20221e0 == null) {
            this.f28079t = new Bundle();
        }
        Bundle bundle3 = this.f28079t;
        bundle3.getClass();
        bundle3.putAll(bundle);
        Bundle bundle4 = this.f28079t;
        bundle4.getClass();
        String string = bundle4.getString("uid", null);
        Bundle bundle5 = this.f28079t;
        bundle5.getClass();
        int i11 = bundle5.getInt("src", 0);
        if (this.f28078s == null) {
            BMTalosRootContainer bMTalosRootContainerM28762c = m28762c(string);
            this.f28078s = bMTalosRootContainerM28762c;
            if (bMTalosRootContainerM28762c != null) {
                bMTalosRootContainerM28762c.setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.navisdk.pronavi.newenergy.ui.charge.c
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return RGChargeStationListTalosComponent.m28758a(view, motionEvent);
                    }
                });
                C20221e0 c20221e1 = C20221e0.f100007a;
            }
        }
        BMTalosRootContainer bMTalosRootContainer = this.f28078s;
        if (bMTalosRootContainer != null && (parent = bMTalosRootContainer.getParent()) != null) {
            ((ViewGroup) parent).removeAllViews();
        }
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            viewGroup.addView((View) this.f28078s, m28766f(i10));
        }
        ViewGroup viewGroup2 = this.f34645j;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f28078s;
        if (bMTalosRootContainer2 != null) {
            bMTalosRootContainer2.onResume(((C5892a) this.f22320i).mo20781e(), (ParamMap) null);
        }
        BMTalosRootContainer bMTalosRootContainer3 = this.f28078s;
        if (bMTalosRootContainer3 != null && (eventListener = bMTalosRootContainer3.getEventListener()) != null) {
            ((C5959d) eventListener).m29033c();
        }
        C7411b.m39083r().m39087a("11.11.0", String.valueOf(i11), "1", "0");
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c
    /* JADX INFO: renamed from: a */
    public int[] mo25026a() {
        return new int[]{4432};
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c
    /* JADX INFO: renamed from: a */
    public void mo25025a(Message message) {
        super.mo25025a(message);
        Integer numValueOf = message != null ? Integer.valueOf(message.what) : null;
        if (numValueOf != null && numValueOf.intValue() == 4432) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "MSG_NAVI_Type_DrivingRouteChange: ");
            }
            if (m28750L()) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m28758a(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // com.baidu.navisdk.module.routeresultbase.view.template.InterfaceC5331a
    /* JADX INFO: renamed from: a */
    public void mo25435a(int i10, String str, Map<String, ? extends Object> map) {
        TalosEventUtil.sendEvent(this.f28078s, str, map);
    }
}
