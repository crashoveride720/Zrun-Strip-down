package com.baidu.navisdk.pronavi.newenergy.p151ui.charge;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.chargelist.C6664f;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6662d;
import com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6932d;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.AbstractC7079a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.model.C5416b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.newenergy.C5892a;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class RGChargeStationListComponent extends RGUiComponent<C5892a> implements InterfaceC6669b {

    /* JADX INFO: renamed from: w */
    public static final C5905a f28073w = new C5905a(null);

    /* JADX INFO: renamed from: s */
    private C6664f f28074s;

    /* JADX INFO: renamed from: t */
    private Bundle f28075t;

    /* JADX INFO: renamed from: u */
    private AbstractC7079a f28076u;

    /* JADX INFO: renamed from: v */
    private AbstractRunnableC7425b f28077v;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.charge.RGChargeStationListComponent$b */
    public static final class C5906b extends AbstractRunnableC7425b {
        public C5906b() {
            super("neChargeList");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6821q.m34723c().m34730b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.charge.RGChargeStationListComponent$c */
    public static final class C5907c extends AbstractC7079a {
        public C5907c() {
            super(10000L);
        }

        @Override // com.baidu.navisdk.p159ui.util.AbstractC7079a
        public void onFinish() {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGChargeStationListComponent(C5892a c5892a) {
        super(c5892a);
        c5892a.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m28717K() {
        C4338e c4338eM19198E;
        if (this.f34646k == null && C6741d.m33915k().m33930f() && C6741d.m33915k().m33925b() && (c4338eM19198E = C4338e.m19198E()) != null) {
            c4338eM19198E.m19241d();
        }
    }

    /* JADX INFO: renamed from: L */
    private final int m28719L() {
        return Math.max(0, EnumC5120b.INSTANCE.m23681f());
    }

    /* JADX INFO: renamed from: M */
    private final int m28720M() {
        return C4820j.m21710e() ? C7050b.m37601i() : BNSettingManager.getViaPointCount();
    }

    /* JADX INFO: renamed from: N */
    private final boolean m28721N() {
        View view = this.f34646k;
        return view != null && view.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: O */
    private final void m28722O() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showMoreMaxViaPointTip: ");
        }
        if (C4820j.m21710e()) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37785a(C4662R.string.nsdk_string_rg_max_add_via_exceeded, Integer.valueOf(m28720M())));
        } else {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_over));
        }
    }

    /* JADX INFO: renamed from: P */
    private final void m28723P() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "startAutoHideTime: ");
        }
        AbstractC7079a abstractC7079a = this.f28076u;
        if (abstractC7079a != null) {
            abstractC7079a.cancel();
        }
        C5907c c5907c = new C5907c();
        this.f28076u = c5907c;
        c5907c.start();
    }

    /* JADX INFO: renamed from: Q */
    private final void m28724Q() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "stopAutoHideTime: ");
        }
        AbstractC7079a abstractC7079a = this.f28076u;
        if (abstractC7079a != null) {
            abstractC7079a.cancel();
        }
        this.f28076u = null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private final void m28725a(Bundle bundle, int i10, boolean z10) {
        boolean zM33629a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showList: " + bundle + ", " + i10 + ", " + z10);
        }
        if (bundle == null) {
            return;
        }
        Bundle bundle2 = this.f28075t;
        if (bundle2 == null) {
            this.f28075t = new Bundle();
        } else {
            bundle2.clear();
        }
        Bundle bundle3 = this.f28075t;
        bundle3.getClass();
        bundle3.putAll(bundle);
        m28736g(i10);
        if (this.f28074s == null) {
            Activity activityMo20781e = ((C5892a) this.f22320i).mo20781e();
            activityMo20781e.getClass();
            this.f28074s = new C6664f(activityMo20781e, 2, false, m28719L(), m28720M(), null);
        }
        Bundle bundle4 = this.f28075t;
        bundle4.getClass();
        String string = bundle4.getString("uid", null);
        Bundle bundle5 = this.f28075t;
        bundle5.getClass();
        int i11 = bundle5.getInt("src", 0);
        C6664f c6664f = this.f28074s;
        c6664f.getClass();
        if (c6664f.getParentView() != null) {
            if (c6664f.m33633e()) {
                zM33629a = c6664f.m33629a(string);
            } else {
                ViewGroup parentView = c6664f.getParentView();
                parentView.getClass();
                m28727a(parentView, string, Integer.valueOf(i11));
            }
            c6664f.m33627a(this);
            c6664f.setBackBtnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.newenergy.ui.charge.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RGChargeStationListComponent.m28726a(view);
                }
            });
            m28730a(string, zM33629a);
            if (z10) {
            }
            m28723P();
        }
        View view = this.f34646k;
        if (view == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.FrameLayout");
            return;
        } else {
            FrameLayout frameLayout = (FrameLayout) view;
            frameLayout.addView(this.f28074s);
            m28727a(frameLayout, string, Integer.valueOf(i11));
        }
        zM33629a = true;
        c6664f.m33627a(this);
        c6664f.setBackBtnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.newenergy.ui.charge.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RGChargeStationListComponent.m28726a(view2);
            }
        });
        m28730a(string, zM33629a);
        if (z10) {
            m28723P();
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m28731c(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "cancelBubble: " + str);
        }
        if (str == null || str.length() == 0) {
            return;
        }
        BNMapController.getDynamicOverlay().cancelFocusIdsBySid(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE, str);
        Bundle bundle = this.f28075t;
        if (bundle != null) {
            bundle.remove("uid");
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m28732d(C6662d c6662d) {
        boolean zM23676c;
        RGRoutePlanFunc rGRoutePlanFunc;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addViaNode: " + c6662d);
        }
        if (c6662d == null) {
            return;
        }
        String strM22366f = c6662d.m22366f();
        if (strM22366f == null || strM22366f.length() == 0) {
            zM23676c = c6662d.m33561n() != null ? EnumC5120b.INSTANCE.m23676c(c6662d.m33561n()) : false;
        } else {
            zM23676c = EnumC5120b.INSTANCE.m23668a(strM22366f);
        }
        if (zM23676c) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_has_been_add_via));
            return;
        }
        String strM33565r = c6662d.m33565r();
        GeoPoint geoPoint = c6662d.m33561n() != null ? new GeoPoint(c6662d.m33561n()) : null;
        C5119a c5119a = new C5119a();
        c5119a.setName(strM33565r);
        c5119a.setGeoPoint(geoPoint);
        c5119a.setUID(strM22366f);
        c5119a.setIconType(1);
        c5119a.m23648c(IBNRouteResultManager.NearbySearchKeyword.Charging_Station);
        EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
        ArrayList<C5119a> arrayListM23679e = enumC5120b.m23679e();
        arrayListM23679e.getClass();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showAroundNeCsPoint --> onConfirmBtnClick() -->viaNodeList.size = " + arrayListM23679e.size());
        }
        if (C4820j.m21710e()) {
            int iM37601i = C7050b.m37601i();
            if (arrayListM23679e.size() >= iM37601i) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "showAroundNeCsPoint --> 途经点数量大于" + iM37601i + " 个，直接返回！！！");
                }
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37785a(C4662R.string.nsdk_string_rg_max_add_via_exceeded, Integer.valueOf(iM37601i)));
                return;
            }
        } else if (arrayListM23679e.size() >= BNSettingManager.getViaPointCount()) {
            if (EnumC7268i.f34756h0) {
                EnumC7268i.OPEN_SDK.m38126f(this.f22318g, "showAroundNeCsPoint --> " + BNSettingManager.getViaPointCount());
            }
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_over));
            return;
        }
        BNRoutePlaner.getInstance().m20503h(1);
        C6929b0.f33537E = 1;
        enumC5120b.m23667a(c5119a, false);
        Bundle bundle = new Bundle();
        bundle.putBoolean("smart_sort_via", true);
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28243a(geoPoint, strM33565r, strM22366f, 1, bundle);
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
    }

    /* JADX INFO: renamed from: e */
    private final void m28733e(C6662d c6662d) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "removeViaNode: " + c6662d);
        }
        if (c6662d == null) {
            return;
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        C5416b.m26061p().m26069a(new GeoPoint(c6662d.m33561n()), c6662d.m22366f());
        C6828x.m34987a().m35155D1();
    }

    /* JADX INFO: renamed from: f */
    private final int m28735f(int i10) {
        return i10 == 2 ? f28073w.m28746b() : f28073w.m28747a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    private final void m28736g(int i10) {
        if (this.f34646k == null) {
            this.f34646k = ((C5892a) this.f22320i).m26177B().findViewById(C4662R.id.navi_rg_new_energy_charge_list_layout);
        }
        View view = this.f34646k;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = m28735f(i10);
            if (i10 == 2) {
                marginLayoutParams.leftMargin = C6854a.m35415c().m35416a() + C7050b.m37578a(false, ((C5892a) m21129l()).m26182G());
                marginLayoutParams.width = C7050b.m37599g();
            } else {
                marginLayoutParams.width = -1;
            }
            this.f34646k.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.newenergy.ui.charge.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RGChargeStationListComponent.m28728a(this.f28083a, view2);
                }
            });
        }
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

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38120d()) {
            return null;
        }
        enumC7268i.m38122e(this.f22318g, "onContentViewCreate: ");
        return null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGChargeStationListComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.navi_rg_new_energy_charge_list_layout;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: s */
    public String[] mo27970s() {
        return new String[]{"normal"};
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.charge.RGChargeStationListComponent$a */
    public static final class C5905a {
        public /* synthetic */ C5905a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final int m28746b() {
            int iM31101e = C6378a.f29433a.m31101e() - C5121a.m23683e().m23694d();
            return C6784b.m34169g0().m34244u().mo21352h() ? iM31101e - C7050b.m37608p() : iM31101e;
        }

        /* JADX INFO: renamed from: a */
        public final int m28747a() {
            return C6378a.f29433a.m31099d() / 2;
        }

        private C5905a() {
        }
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: b */
    public void mo28742b(AbstractC4903i abstractC4903i) {
        InterfaceC6669b.a.m33645a(this, abstractC4903i);
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: b */
    public void mo28743b(C6662d c6662d) {
        InterfaceC6669b.a.m33646a((InterfaceC6669b) this, c6662d);
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: b */
    public void mo28741b() {
        m28722O();
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: c */
    public void mo28744c(C6662d c6662d) {
        c6662d.getClass();
        m28732d(c6662d);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m28724Q();
        AbstractRunnableC7425b abstractRunnableC7425b = this.f28077v;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
        }
        C6664f c6664f = this.f28074s;
        if (c6664f != null) {
            c6664f.m33635g();
        }
        C6664f c6664f2 = this.f28074s;
        if (c6664f2 != null) {
            c6664f2.m33632d();
        }
        this.f28074s = null;
        this.f28075t = null;
    }

    /* JADX INFO: renamed from: e */
    private final void m28734e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideList:" + z10);
        }
        m28724Q();
        this.f28075t = null;
        BNMapController.getDynamicOverlay().cancelFocusAll(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE);
        BNMapController.getDynamicOverlay().cancelZoom(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE);
        C6664f c6664f = this.f28074s;
        if (c6664f != null) {
            c6664f.m33630b(z10);
            c6664f.m33634f();
        }
        this.f28074s = null;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1) {
            m28717K();
            m28725a((Bundle) c4323a.m19128a("paramA", (Object) null), this.f34650o, false);
        } else if (iM19143f == 2) {
            m28729a(this, false, 1, null);
        } else if (iM19143f == 3) {
            return C4330h.m19157a().m19159a(Boolean.valueOf(m28721N()));
        }
        return super.mo19154a(c4323a);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28729a(RGChargeStationListComponent rGChargeStationListComponent, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        rGChargeStationListComponent.m28734e(z10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onConfigurationChanged: " + configuration);
        }
        C6664f c6664f = this.f28074s;
        if (c6664f != null) {
            c6664f.m33632d();
        }
        this.f34646k = null;
        AbstractRunnableC7425b abstractRunnableC7425b = this.f28077v;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
        }
        if (this.f28075t != null) {
            m28725a(new Bundle(this.f28075t), this.f34650o, true);
            if (this.f28077v == null) {
                this.f28077v = new C5906b();
            }
            C7424a.m39134a(this.f28077v, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28726a(View view) {
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
    }

    /* JADX INFO: renamed from: a */
    private final void m28727a(ViewGroup viewGroup, String str, Integer num) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showListView: " + str);
        }
        C6664f c6664f = this.f28074s;
        if (c6664f != null) {
            c6664f.m33626a(viewGroup);
        }
        C6664f c6664f2 = this.f28074s;
        if (c6664f2 != null) {
            c6664f2.m33628a(str, C6932d.m36467f().m36469a(), BNRouteGuider.getInstance().getAddDist(), true);
        }
        C7411b.m39083r().m39087a("11.11.0", String.valueOf(num), "1", "0");
    }

    /* JADX INFO: renamed from: a */
    private final void m28730a(String str, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "zoomMapBubble: " + str + ", " + z10);
        }
        BNMapController.getDynamicOverlay().showAll(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE);
        if (z10 && str != null && str.length() != 0) {
            BNMapController.getDynamicOverlay().focusIdsBySid(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE, str);
        } else {
            BNMapController.getDynamicOverlay().cancelFocusAll(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE);
        }
        if (str != null && str.length() != 0) {
            BNMapController.getDynamicOverlay().zoomBySid(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE, 3, new String[]{str}, new int[]{1});
        }
        BNMapController.getInstance().resetRouteDetailIndex();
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
            if (m28721N()) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28728a(RGChargeStationListComponent rGChargeStationListComponent, View view) {
        rGChargeStationListComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGChargeStationListComponent.f22318g, "mContentView: setOnClickListener");
        }
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: a */
    public void mo28740a(C6662d c6662d) {
        c6662d.getClass();
        m28733e(c6662d);
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: a */
    public void mo28739a(AbstractC4903i abstractC4903i) {
        abstractC4903i.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "selectedApproachNode: " + abstractC4903i);
        }
        if (abstractC4903i.m22367g()) {
            Bundle bundle = this.f28075t;
            if (bundle != null) {
                bundle.putString("uid", abstractC4903i.m22366f());
            }
            m28730a(abstractC4903i.m22366f(), true);
            return;
        }
        m28731c(abstractC4903i.m22366f());
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        C6664f c6664f = this.f28074s;
        if (c6664f != null) {
            c6664f.m33636h();
        }
    }
}
