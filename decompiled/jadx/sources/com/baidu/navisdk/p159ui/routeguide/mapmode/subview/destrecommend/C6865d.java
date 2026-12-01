package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend;

import android.os.Bundle;
import com.baidu.navisdk.comapi.commontool.C4550d;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.walk.InterfaceC4743a;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7271j0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.UIMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6865d implements InterfaceC6866e {

    /* JADX INFO: renamed from: j */
    private static final BNDynamicOverlay f32775j = BNMapController.getDynamicOverlay();

    /* JADX INFO: renamed from: a */
    private final C6864c f32776a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6867f f32777b;

    /* JADX INFO: renamed from: e */
    private C6864c.a f32780e;

    /* JADX INFO: renamed from: f */
    private int f32781f;

    /* JADX INFO: renamed from: c */
    private int f32778c = -1;

    /* JADX INFO: renamed from: d */
    private int f32779d = -1;

    /* JADX INFO: renamed from: g */
    private final AbstractRunnableC7425b f32782g = new a("drc_cl");

    /* JADX INFO: renamed from: h */
    AbstractC4584a f32783h = new b();

    /* JADX INFO: renamed from: i */
    private final BNDynamicOverlay.OnClickListener f32784i = new d();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.d$a */
    public class a extends AbstractRunnableC7425b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6865d.this.mo35610c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.d$b */
    public class b extends AbstractC4584a {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.d$b$a */
        public class a extends AbstractRunnableC7425b {
            public a(String str) {
                super(str);
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                C6865d.this.f32777b.mo35582b();
                BNMapController.getInstance().showLayer(8, false);
            }
        }

        public b() {
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return null;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 1) {
                C6865d.this.f32777b.mo35579a();
                return;
            }
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4) {
                    EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("DestRecommend", "calc car failed");
                    }
                    if (C6865d.this.f32778c == -1) {
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("DestRecommend", "calc route id -1");
                            return;
                        }
                        return;
                    } else {
                        C6865d.this.f32777b.mo35582b();
                        C6865d.this.f32777b.mo35583b(UIMsg.UI_TIP_DEFAULT_SERVER_ERROR);
                        BNMapController.getInstance().resetRouteDetailIndex(false);
                        BNRoutePlaner.getInstance().m20490b(C6865d.this.f32783h);
                        C6865d.this.f32778c = -1;
                        return;
                    }
                }
                return;
            }
            EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_GUIDE;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("DestRecommend", "calc car success");
            }
            if (C6865d.this.f32778c == -1) {
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("DestRecommend", "calc route id -1");
                    return;
                }
                return;
            }
            BNMapController.getInstance().setPreFinishStatus(false);
            BNMapController.getInstance().resetRouteDetailIndex(false);
            BNMapController.getInstance().setRouteDetailIndex(-1);
            C6865d.f32775j.focusIds(BNDynamicOverlay.Key.DEST_RECOMMEND_POI, C6865d.this.f32780e.f32763a);
            C6865d c6865d = C6865d.this;
            c6865d.m35589a(1, c6865d.f32780e.f32766d, C6865d.this.f32780e.f32765c, C6865d.this.m35602h());
            BNRoutePlaner.getInstance().m20490b(C6865d.this.f32783h);
            C7424a.m39137c(new a("dt_rp_scu"));
            C6865d.this.f32778c = -1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.d$c */
    public class c implements InterfaceC4743a.a {
        public c(C6865d c6865d) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.d$d */
    public class d implements BNDynamicOverlay.OnClickListener {
        public d() {
        }

        @Override // com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay.OnClickListener
        public void onClicked(int i10, int i11, String str, MapItem mapItem) {
            if (i10 == 10023) {
                C6865d.this.m35612e();
            } else if (i10 == 10022) {
                C6865d.this.m35609b(i11);
            }
            C6865d.this.mo35606a();
        }
    }

    public C6865d(InterfaceC6867f interfaceC6867f, C6864c c6864c) {
        this.f32777b = interfaceC6867f;
        this.f32776a = c6864c;
    }

    /* JADX INFO: renamed from: a */
    private void m35590a(C6864c.a aVar) {
        RGRoutePlanFunc rGRoutePlanFunc;
        BNRoutePlaner.getInstance().m20481a(this.f32783h, true);
        C6784b.m34169g0().m34217b(false);
        C6929b0.m36405D().f33557r = false;
        C7054f.f34366a.m37679a(C6784b.m34169g0().m34233j(), "RGRouteGuideService", 600017);
        Bundle bundleM38261b = C7286r.m38261b(aVar.f32766d.m39801c(), aVar.f32766d.m39802d());
        GeoPoint geoPoint = new GeoPoint();
        geoPoint.setLongitudeE6(bundleM38261b.getInt("LLx"));
        geoPoint.setLatitudeE6(bundleM38261b.getInt("LLy"));
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28244a(aVar.f32767e, geoPoint, aVar.f32764b);
        }
        this.f32778c = BNRoutePlaner.getInstance().m20375v();
    }

    /* JADX INFO: renamed from: c */
    private void m35596c(C6864c.a aVar) {
        this.f32777b.mo35579a();
        int iM20989a = C4666b.m20989a(aVar.f32766d, aVar.f32764b, aVar.f32767e, new c(this));
        this.f32779d = iM20989a;
        if (iM20989a == -1) {
            this.f32777b.mo35583b(UIMsg.UI_TIP_DEFAULT_SERVER_ERROR);
            this.f32777b.mo35582b();
        }
    }

    /* JADX INFO: renamed from: g */
    private C7505c m35601g() {
        GeoPoint geoPointM38716b = C7366h.m38716b();
        if (geoPointM38716b == null) {
            return null;
        }
        Bundle bundleM38262c = C7286r.m38262c(geoPointM38716b.getLongitudeE6(), geoPointM38716b.getLatitudeE6());
        return new C7505c(bundleM38262c.getInt("MCx"), bundleM38262c.getInt("MCy"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public String m35602h() {
        int remainDist = BNRouteGuider.getInstance().getRemainDist();
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DestRecommend", "total dist:" + remainDist);
        }
        return "驾车" + C7283p0.m38211a(remainDist, C7283p0.a.ZH);
    }

    /* JADX INFO: renamed from: i */
    private void m35603i() {
        m35604j();
        TTSPlayerControl.stopVoiceTTSOutput();
        BNMapController.getInstance().resetRouteDetailIndex();
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_EXIT_ARRIVE_DEST);
        C6815k.m34664g().m34669b(1008);
        C6828x.m34987a().m35216Z0();
        BNMapController.getInstance().showLayer(8, true);
        C7271j0.m38152d().m38200a(502);
        C7271j0.m38152d().m38205b(502);
    }

    /* JADX INFO: renamed from: j */
    private void m35604j() {
        if (2 != C5232a.f25532j) {
            C4550d.m20144c().m20148a(C4665a.m20958c().m20959a(), System.currentTimeMillis() / 1000);
            C4550d.m20144c().m20147a(C4665a.m20958c().m20959a(), C4550d.f21790c);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m35605k() {
        C4666b.m21023b();
        BNMapController.getInstance().setPreFinishStatus(true);
        BNMapController.getInstance().clearLayer(8);
        BNMapController.getInstance().showLayer(8, false);
        BNRouteGuider.getInstance().removeRoute(0);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6866e
    /* JADX INFO: renamed from: b */
    public void mo35608b() {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DestRecommend", "model :" + this.f32776a);
        }
        this.f32777b.mo35580a(this.f32776a.f32759b);
        this.f32777b.mo35581a(this.f32776a.f32760c);
        C6864c c6864c = this.f32776a;
        if (c6864c.f32761d == 0) {
            mo35607a(0);
        } else if (c6864c.f32762e != null) {
            C7411b.m39083r().mo21702a("3.y.2.8", this.f32776a.f32759b);
            C7411b c7411bM39083r = C7411b.m39083r();
            C6864c c6864c2 = this.f32776a;
            c7411bM39083r.m39086a("3.y.2.9", c6864c2.f32759b, c6864c2.f32762e.f32764b);
            m35594b(this.f32776a.f32762e);
        }
        f32775j.addClickedListener(this.f32784i);
        BNMapController.getInstance().setRedLineRender(false);
        RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
        if (routePlanNodeM22508g != null) {
            C7411b.m39083r().m39087a("3.y.2.7", this.f32776a.f32761d + "", this.f32776a.f32758a, routePlanNodeM22508g.getUID());
        }
        C7424a.m39134a(this.f32782g, 20000L);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6866e
    /* JADX INFO: renamed from: d */
    public void mo35611d() {
        int i10 = this.f32779d;
        if (i10 != -1) {
            C4666b.m21024b(i10);
            this.f32779d = -1;
        }
        if (this.f32778c != -1) {
            BNRoutePlaner.getInstance().m20363o();
            this.f32778c = -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m35612e() {
        C6864c.a aVar = this.f32780e;
        if (aVar == null) {
            return;
        }
        C6864c c6864c = this.f32776a;
        if (aVar == c6864c.f32762e) {
            C7411b.m39083r().m39086a("3.y.2.a", this.f32776a.f32759b, this.f32780e.f32764b);
        } else {
            C6864c.b bVar = c6864c.f32760c.get(this.f32781f);
            if (bVar != null) {
                C7411b.m39083r().m39086a("3.y.2.a", bVar.f32771a, this.f32780e.f32764b);
            }
        }
        C6864c.a aVar2 = this.f32780e;
        int i10 = aVar2.f32770h;
        if (i10 == 0) {
            m35599e(aVar2);
        } else if (i10 == 1) {
            m35603i();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6866e
    public void onDestroy() {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DestRecommend", "onDestroy");
        }
        C4666b.m21023b();
        BNRoutePlaner.getInstance().m20490b(this.f32783h);
        BNDynamicOverlay bNDynamicOverlay = f32775j;
        bNDynamicOverlay.removeClickedListener(this.f32784i);
        bNDynamicOverlay.clear(BNDynamicOverlay.Key.DEST_RECOMMEND_POI);
        bNDynamicOverlay.clear(BNDynamicOverlay.Key.DEST_RECOMMEND_NAVI_TIP);
        BNMapController.getInstance().setRedLineRender(BNCommSettingManager.getInstance().getShowCarLogoToEnd());
        mo35606a();
    }

    /* JADX INFO: renamed from: d */
    private void m35598d(C6864c.a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        m35592a(arrayList);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6866e
    /* JADX INFO: renamed from: c */
    public void mo35610c() {
        C6784b.m34169g0().m34188R();
        C7411b.m39083r().m39089b("3.y.2.b");
    }

    /* JADX INFO: renamed from: e */
    private void m35599e(C6864c.a aVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("x", aVar.f32766d.m39801c());
        bundle.putInt("y", aVar.f32766d.m39802d());
        bundle.putString("uid", aVar.f32764b);
        bundle.putString("name", aVar.f32767e);
        C6784b.m34169g0().m34202a(2, false, bundle);
    }

    /* JADX INFO: renamed from: a */
    private C6864c.a m35587a(long j10) {
        List<C6864c.a> list;
        C6864c c6864c = this.f32776a;
        if (c6864c == null) {
            return null;
        }
        C6864c.a aVar = c6864c.f32762e;
        if (aVar != null && aVar.f32763a == j10) {
            return aVar;
        }
        List<C6864c.b> list2 = c6864c.f32760c;
        if (list2 == null) {
            return null;
        }
        Iterator<C6864c.b> it = list2.iterator();
        while (it.hasNext() && (list = it.next().f32774d) != null) {
            for (C6864c.a aVar2 : list) {
                if (aVar2.f32763a == j10) {
                    return aVar2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m35592a(List<C6864c.a> list) {
        f32775j.clear(BNDynamicOverlay.Key.DEST_RECOMMEND_POI);
        ArrayList arrayList = new ArrayList();
        for (C6864c.a aVar : list) {
            arrayList.add(new C4873b().m22036a(aVar.f32763a).m22042b(aVar.f32769g).m22040a(aVar.f32767e).m22037a(aVar.f32766d));
        }
        C7505c c7505cM35601g = m35601g();
        if (c7505cM35601g != null) {
            arrayList.add(new C4873b().m22042b(0).m22037a(c7505cM35601g));
        }
        BNDynamicOverlay bNDynamicOverlay = f32775j;
        bNDynamicOverlay.setDataSet(BNDynamicOverlay.Key.DEST_RECOMMEND_POI, (List<C4873b>) arrayList);
        bNDynamicOverlay.showAll(BNDynamicOverlay.Key.DEST_RECOMMEND_POI);
        bNDynamicOverlay.zoomAll(BNDynamicOverlay.Key.DEST_RECOMMEND_POI);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6866e
    /* JADX INFO: renamed from: a */
    public void mo35607a(int i10) {
        C6864c.b bVar;
        List<C6864c.a> list;
        List<C6864c.b> list2 = this.f32776a.f32760c;
        if (list2 == null || list2.size() == 0 || (bVar = this.f32776a.f32760c.get(i10)) == null || (list = bVar.f32774d) == null || list.size() == 0) {
            return;
        }
        this.f32781f = i10;
        m35594b(bVar.f32774d.get(0));
        C7411b.m39083r().mo21702a("3.y.2.8", bVar.f32771a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35589a(int i10, C7505c c7505c, String... strArr) {
        int i11 = i10 == 1 ? 1143 : 1141;
        if (strArr != null && strArr.length > 0 && strArr[0] == null) {
            strArr[0] = "";
        }
        C4873b c4873bM22040a = new C4873b().m22037a(c7505c).m22042b(i11).m22040a(strArr);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c4873bM22040a);
        BNDynamicOverlay bNDynamicOverlay = f32775j;
        bNDynamicOverlay.setDataSet(BNDynamicOverlay.Key.DEST_RECOMMEND_NAVI_TIP, (List<C4873b>) arrayList);
        bNDynamicOverlay.showAll(BNDynamicOverlay.Key.DEST_RECOMMEND_NAVI_TIP);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6866e
    /* JADX INFO: renamed from: a */
    public void mo35606a() {
        C7424a.m39130a(this.f32782g);
    }

    /* JADX INFO: renamed from: b */
    private void m35594b(C6864c.a aVar) {
        C6864c c6864c = this.f32776a;
        C6864c.a aVar2 = c6864c.f32762e;
        if (aVar == aVar2) {
            m35598d(aVar2);
        } else {
            C6864c.b bVar = c6864c.f32760c.get(this.f32781f);
            m35592a(bVar.f32774d);
            C7411b.m39083r().m39086a("3.y.2.9", bVar.f32771a, aVar.f32764b);
        }
        m35605k();
        if (aVar == null) {
            return;
        }
        mo35611d();
        int i10 = aVar.f32770h;
        if (i10 == 0) {
            m35596c(aVar);
        } else if (i10 == 1) {
            m35590a(aVar);
        }
        this.f32780e = aVar;
        f32775j.clear(BNDynamicOverlay.Key.DEST_RECOMMEND_NAVI_TIP);
    }

    /* JADX INFO: renamed from: b */
    public void m35609b(int i10) {
        if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("DestRecommend", "calcRoute: is not Connect Network");
            }
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C4662R.string.nsdk_string_rp_toast_network_unconnected);
            return;
        }
        m35594b(m35587a(i10));
    }
}
