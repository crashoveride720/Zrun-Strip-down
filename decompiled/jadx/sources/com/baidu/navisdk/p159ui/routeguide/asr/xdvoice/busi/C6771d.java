package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.abtest.model.C4943l;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.vehiclemanager.C5368a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.instruction.C6744c;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7049a;
import com.baidu.navisdk.p159ui.search.model.C7071a;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6771d extends AbstractC6768a {

    /* JADX INFO: renamed from: m */
    private static C6771d f32066m;

    /* JADX INFO: renamed from: k */
    private final AbstractHandlerC4544d f32067k;

    /* JADX INFO: renamed from: l */
    private final BNMapObserver f32068l;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.d$a */
    public class a extends AbstractHandlerC7427b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4099);
            observe(4175);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            EnumC7268i.ASR.m38122e("XDVoiceModifyDestination", "PRoute message's what is" + message.what);
            if (message.what == 4099) {
                if (message.arg1 == 0) {
                    Bundle bundle = new Bundle();
                    BNRoutePlaner.getInstance().m20338a(new ArrayList<>(), bundle);
                    if (bundle.containsKey("unRoutePlanID")) {
                        int i10 = bundle.getInt("unRoutePlanID");
                        C6771d c6771d = C6771d.this;
                        if (c6771d.f32044a == i10) {
                            c6771d.m34078g();
                            C5368a.m25764a(bundle, C5369b.m25766i().mo21370c());
                        }
                    }
                } else {
                    C6771d.this.m34094b(false);
                }
            }
            C7439b.m39159b(C6771d.this.f32067k);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.d$b */
    public class b implements BNMapObserver {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.d$b$a */
        public class a extends C6920u.l {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f32071a;

            public a(int i10) {
                this.f32071a = i10;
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
                C6771d.this.m34066a(this.f32071a);
            }
        }

        public b() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            String str;
            if (1 == i10 && i11 == 265) {
                if (C6929b0.m36405D().m36456y()) {
                    EnumC7268i.ASR.m38122e("XDVoiceModifyDestination", "EVENT_CLICKED_POI_BKG_LAYER return isyawing");
                    return;
                }
                if (C6771d.this.m34075d()) {
                    String str2 = ((MapItem) obj).mUid;
                    EnumC7268i.ASR.m38122e("XDVoiceModifyDestination", "layerID = " + str2);
                    int iM26015a = C5412c.m26015a(str2);
                    if (iM26015a >= 0) {
                        C7071a c7071a = C6771d.this.f32047d.get(iM26015a);
                        C5415a.m26041k().m26051c(iM26015a);
                        BNMapController.getInstance().focusItem(4, iM26015a, true);
                        BNMapController.getInstance().updateLayer(4);
                        if (TextUtils.isEmpty(c7071a.f34454e) || TextUtils.equals(c7071a.f34454e, "0")) {
                            StringBuilder sb2 = new StringBuilder();
                            C7283p0.m38219a((int) c7071a.f34464o, C7283p0.a.ZH, sb2);
                            str = "距离" + C6771d.this.m34064a(sb2.toString());
                        } else {
                            str = "距离" + c7071a.f34454e;
                        }
                        C6823s.m34780f0().m34853a(c7071a.f34451b, str, new a(iM26015a));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.d$c */
    public class c extends AbstractRunnableC7425b {
        public c(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5415a.m26041k().m26046a(false);
            C5415a.m26041k().m26055e(-1);
            BNMapController.getInstance().setRouteSearchStatus(false);
            C6771d.this.m34098l();
            C6803d.m34416j().m34423b(C6771d.this.f32068l);
        }
    }

    private C6771d() {
        super(C4338e.m19198E());
        this.f32067k = new a("PRoute");
        this.f32068l = new b();
    }

    /* JADX INFO: renamed from: a */
    private void m34092a(List<C4918x> list) {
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
            float fM34063a = m34063a(210.0f);
            C6378a c6378a = C6378a.f29433a;
            rect.top = (c6378a.m31099d() - ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c())) - ((int) fM34063a);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m34094b(boolean z10) {
        String string = JarUtils.getResources().getString(C4662R.string.asr_rg_error_planing_select_route, this.f32045b);
        C4978h.m22789c(string);
        if (z10) {
            C6823s.m34780f0().m34854a(string, false);
        }
        if (this.f32053j == null) {
            return;
        }
        if (TextUtils.equals(this.f32046c, "home")) {
            C7411b.m39083r().m39087a("3.c.j.2.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, mo34072c(), this.f32053j.m19261v() ? "1" : "0");
        } else if (TextUtils.equals(this.f32046c, "company")) {
            C7411b.m39083r().m39087a("3.c.j.3.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, mo34072c(), this.f32053j.m19261v() ? "1" : "0");
        }
    }

    /* JADX INFO: renamed from: j */
    private void m34096j() {
        ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22468a();
        C5412c.m26027b();
        C5412c.m26019a();
        BNMapController.getInstance().updateLayer(4);
        BNMapController.getInstance().clearLayer(4);
        BNMapController.getInstance().showLayer(4, false);
    }

    /* JADX INFO: renamed from: k */
    public static C6771d m34097k() {
        if (f32066m == null) {
            f32066m = new C6771d();
        }
        return f32066m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m34098l() {
        m34096j();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29110c("RGScaleLogoComponent", 10001);
        }
        C6949t.m36781t().m36813s();
        C6822r.m34746h().m34753a(false);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.AbstractC6768a
    /* JADX INFO: renamed from: c */
    public String mo34072c() {
        return "0";
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.AbstractC6768a
    /* JADX INFO: renamed from: e */
    public boolean mo34076e() {
        C7424a.m39137c(new c("XDVoiceModifyDestination"));
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.AbstractC6768a
    /* JADX INFO: renamed from: f */
    public void mo34077f() {
        m34094b(true);
    }

    /* JADX INFO: renamed from: h */
    public void m34099h() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("当前终点就是");
        sb2.append(((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g().getName());
        sb2.append("预计通行");
        StringBuilder sbM33941a = C6744c.m33941a(sb2);
        C4338e.m19198E().m19241d();
        m34074d(sbM33941a.toString());
    }

    /* JADX INFO: renamed from: i */
    public void m34100i() {
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
        C5415a.m26041k().m26046a(true);
        BNMapController.getInstance().setRouteSearchStatus(true);
        C5415a c5415aM26041k = C5415a.m26041k();
        List<C7071a> list = this.f32047d;
        c5415aM26041k.m26055e(list == null ? -1 : list.size());
        if (!RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
            if (C6938i.m36542u().m36568l()) {
                C6784b.m34169g0().m34249z();
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_NEARBY_SEARCH);
        }
        m34092a(C7071a.m37755a(this.f32047d));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.AbstractC6768a
    /* JADX INFO: renamed from: a */
    public void mo34067a(C7071a c7071a, int i10) {
        RGRoutePlanFunc rGRoutePlanFunc;
        C6823s.m34780f0().m34916f(140);
        C7439b.m39156a(this.f32067k);
        GeoPoint geoPointM38716b = C7366h.m38716b();
        if (geoPointM38716b != null && geoPointM38716b.isValid()) {
            if (C6744c.m33943c()) {
                return;
            }
            if (this.f32051h) {
                this.f32045b = c7071a.f34451b;
            }
            C6929b0.f33537E = 5;
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(this.f32052i)) {
                bundle.putString("speech_id", this.f32052i);
            }
            bundle.putBoolean("force_clear_last_route_plan_node", false);
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28234a(new RoutePlanNode(c7071a.f34461l, i10, c7071a.f34451b, "", c7071a.f34450a), 2, -1, 0, true, bundle);
            }
            this.f32044a = BNRoutePlaner.getInstance().m20375v();
            if (TextUtils.equals(this.f32046c, "home")) {
                Bundle bundleM38262c = C7286r.m38262c(c7071a.f34461l.getLongitudeE6(), c7071a.f34461l.getLatitudeE6());
                C4666b.m21029b(this.f32045b, bundleM38262c.getInt("MCx"), bundleM38262c.getInt("MCy"));
                return;
            } else {
                if (TextUtils.equals(this.f32046c, "company")) {
                    Bundle bundleM38262c2 = C7286r.m38262c(c7071a.f34461l.getLongitudeE6(), c7071a.f34461l.getLatitudeE6());
                    C4666b.m21011a(this.f32045b, bundleM38262c2.getInt("MCx"), bundleM38262c2.getInt("MCy"));
                    return;
                }
                return;
            }
        }
        C4978h.m22789c(JarUtils.getResources().getString(C4662R.string.asr_rg_gps_error));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.AbstractC6768a
    /* JADX INFO: renamed from: a */
    public void mo34065a() {
        m34096j();
        C5232a.f25542t = true;
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            C4943l.m22634x().m22637a(c4927f.m22508g());
        }
    }
}
