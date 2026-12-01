package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.module.asr.busi.AbstractC4968b;
import com.baidu.navisdk.module.asr.busi.C4969c;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.InterfaceC5235c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7049a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.search.model.C7071a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6770c extends AbstractC4968b {

    /* JADX INFO: renamed from: g */
    private final BNMapObserver f32060g = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.c$a */
    public class a implements BNMapObserver {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            if (C6929b0.m36405D().m36456y()) {
                EnumC7268i.ASR.m38122e("XDVoice", "EVENT_CLICKED_POI_BKG_LAYER return isyawing");
                return;
            }
            if (C6770c.this.mo22758d()) {
                String str = ((MapItem) obj).mUid;
                EnumC7268i.ASR.m38122e("XDVoice", "layerID = " + str);
                C6770c.this.m22757d(C5412c.m26015a(str));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.c$b */
    public class b implements InterfaceC5235c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32062a;

        public b(int i10) {
            this.f32062a = i10;
        }

        @Override // com.baidu.navisdk.module.pronavi.InterfaceC5235c
        /* JADX INFO: renamed from: a */
        public void mo24813a() {
            if (((AbstractC4968b) C6770c.this).f23817a != null) {
                ((AbstractC4968b) C6770c.this).f23817a.m19241d();
            }
            BNRoutePlaner.getInstance().m20360l(this.f32062a);
            C6851a.m35113X1().m35276d0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.c$c */
    public class c extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32064a;

        public c(int i10) {
            this.f32064a = i10;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C6770c.this.m34089e(this.f32064a);
            C6770c.this.m22763i();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m34083a(List<C4918x> list) {
        BNMapController.getInstance().updateLayer(3);
        if (list == null) {
            return;
        }
        C5412c.m26019a();
        C5412c.m26024a(list, -1, 1, -1);
        BNMapController.getInstance().updateLayer(4);
        BNMapController.getInstance().showLayer(4, true);
        int i10 = 0;
        boolean z10 = C6828x.m34987a().m35144A() == 1;
        Rect rect = new Rect();
        if (z10) {
            rect.left = 0;
            float fM22765a = C4969c.m22765a(210.0f);
            C6378a c6378a = C6378a.f29433a;
            rect.top = (c6378a.m31099d() - ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c())) - ((int) fM22765a);
            rect.right = c6378a.m31101e();
            rect.bottom = (int) (JarUtils.getResources().getDimension(C4662R.dimen.nsdk_rg_cp_bottom_height) + 0.5f);
        } else {
            C7049a c7049a = C7049a.f34325a;
            rect.left = c7049a.m37570c() / 4;
            rect.top = c7049a.m37568a() - ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            rect.right = c7049a.m37570c();
            rect.bottom = (int) JarUtils.getResources().getDimension(C4662R.dimen.nsdk_rg_cp_bottom_height);
        }
        Bundle bundle = new Bundle();
        int[] iArr = new int[list.size() * 2];
        for (C4918x c4918x : list) {
            iArr[i10] = c4918x.f23491k.getLongitudeE6();
            iArr[i10 + 1] = c4918x.f23491k.getLatitudeE6();
            i10 += 2;
        }
        bundle.putIntArray("geoList", iArr);
        BNRouteGuider.getInstance().getRouteInfoInUniform(13, bundle);
        Rect rect2 = new Rect();
        rect2.left = (int) bundle.getDouble("bound_left");
        rect2.right = (int) bundle.getDouble("bound_right");
        rect2.top = (int) bundle.getDouble("bound_top");
        rect2.bottom = (int) bundle.getDouble("bound_bottom");
        C6821q.m34723c().m34726a(rect2, rect, z10, ViewOnKeyListenerC7547l.b.eAnimationViewall, 1000);
    }

    /* JADX INFO: renamed from: j */
    private void m34087j() {
        ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22468a();
        C5412c.m26027b();
        C5412c.m26019a();
        BNMapController.getInstance().updateLayer(4);
        BNMapController.getInstance().clearLayer(4);
        BNMapController.getInstance().showLayer(4, false);
    }

    /* JADX INFO: renamed from: k */
    private void m34088k() {
        C6823s.m34780f0().m34941u();
        C5415a.m26041k().m26046a(false);
        C5415a.m26041k().m26055e(-1);
        BNMapController.getInstance().setRouteSearchStatus(false);
        m34087j();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29110c("RGScaleLogoComponent", 10001);
        }
        C6949t.m36781t().m36813s();
        C6803d.m34416j().m34423b(this.f32060g);
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_NEARBY_SEARCH);
    }

    @Override // com.baidu.navisdk.module.asr.busi.AbstractC4968b
    /* JADX INFO: renamed from: b */
    public void mo22753b(int i10) {
        String str;
        if (i10 < 0 || i10 >= this.f23819c.size()) {
            return;
        }
        C7071a c7071a = this.f23819c.get(i10);
        C5415a.m26041k().m26051c(i10);
        BNMapController.getInstance().focusItem(4, i10, true);
        BNMapController.getInstance().updateLayer(4);
        if (TextUtils.isEmpty(c7071a.f34454e) || TextUtils.equals(c7071a.f34454e, "0")) {
            StringBuilder sb2 = new StringBuilder();
            C7283p0.m38219a((int) c7071a.f34464o, C7283p0.a.ZH, sb2);
            str = "距离" + m34085c(sb2.toString());
        } else {
            str = "距离" + c7071a.f34454e;
        }
        C6823s.m34780f0().m34876b(c7071a.f34451b, str, new c(i10));
    }

    @Override // com.baidu.navisdk.module.asr.busi.AbstractC4968b
    /* JADX INFO: renamed from: c */
    public void mo22756c(int i10) {
        C7411b.m39083r().m39087a("3.c.l.1.9", "0", "0", C4338e.m19198E().m19261v() ? "1" : "0");
        C6851a.m35113X1().m35267c("信息查询中", new b(i10));
    }

    /* JADX INFO: renamed from: e */
    public void m34089e(int i10) {
        m34088k();
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_NEARBY_SEARCH);
    }

    @Override // com.baidu.navisdk.module.asr.busi.AbstractC4968b
    /* JADX INFO: renamed from: f */
    public void mo22760f() {
        m34088k();
    }

    @Override // com.baidu.navisdk.module.asr.busi.AbstractC4968b
    /* JADX INFO: renamed from: g */
    public void mo22761g() {
        C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.asr_rg_pref_change_route_not_use), false);
    }

    @Override // com.baidu.navisdk.module.asr.busi.AbstractC4968b
    /* JADX INFO: renamed from: h */
    public void mo22762h() {
        C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nav_voice_eta_query_search_error), false);
    }

    /* JADX INFO: renamed from: c */
    private String m34085c(String str) {
        return (!TextUtils.isEmpty(str) && str.contains(".0")) ? str.replace(".0", "") : str;
    }

    @Override // com.baidu.navisdk.module.asr.busi.AbstractC4968b
    /* JADX INFO: renamed from: a */
    public void mo22748a(int i10) {
        RGRoutePlanFunc rGRoutePlanFunc;
        List<C7071a> list = this.f23819c;
        if (list == null || i10 < 0 || i10 >= list.size()) {
            return;
        }
        C7071a c7071a = this.f23819c.get(i10);
        ArrayList<C5119a> arrayListM23679e = EnumC5120b.INSTANCE.m23679e();
        int iM37601i = C7050b.m37601i();
        if (arrayListM23679e != null && arrayListM23679e.size() >= iM37601i) {
            String strM37785a = C7080b.m37785a(C4662R.string.nsdk_string_rg_max_add_via_exceeded, Integer.valueOf(iM37601i));
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), strM37785a);
            this.f23817a.m19236b(C4980b.m22799b(strM37785a));
            m22759e();
            return;
        }
        BNRoutePlaner.getInstance().m20503h(1);
        if (C5415a.m26041k().m26058h()) {
            C5415a.m26041k().m26046a(false);
            C5415a.m26041k().m26055e(-1);
            C5412c.m26019a();
            BNMapController.getInstance().updateLayer(4);
            BNMapController.getInstance().showLayer(4, false);
        }
        C6929b0.m36405D();
        C6929b0.f33537E = 8;
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
            return;
        }
        rGRoutePlanFunc.m28240a(c7071a.f34461l, c7071a.f34451b, c7071a.f34450a);
    }

    @Override // com.baidu.navisdk.module.asr.busi.InterfaceC4972f
    /* JADX INFO: renamed from: a */
    public void mo22774a() {
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
        C5415a.m26041k().m26046a(true);
        BNMapController.getInstance().setRouteSearchStatus(true);
        C5415a c5415aM26041k = C5415a.m26041k();
        List<C7071a> list = this.f23819c;
        c5415aM26041k.m26055e(list == null ? -1 : list.size());
        if (!RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
            if (C6938i.m36542u().m36568l()) {
                C6784b.m34169g0().m34249z();
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_NEARBY_SEARCH);
        }
        m34083a(C7071a.m37755a(this.f23819c));
    }
}
