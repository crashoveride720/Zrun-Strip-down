package com.baidu.navisdk.p159ui.routeguide.control;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.C4919y;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6773f;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7049a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.C5410a;
import com.baidu.navisdk.poisearch.C5411b;
import com.baidu.navisdk.poisearch.C5414e;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.poisearch.model.C5416b;
import com.baidu.navisdk.pronavi.data.p138vm.C5571p;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.C7291t0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.r */
/* JADX INFO: loaded from: classes3.dex */
public class C6822r {

    /* JADX INFO: renamed from: a */
    private final C5410a f32355a = new C5410a();

    /* JADX INFO: renamed from: b */
    private final BNDynamicOverlay f32356b = BNMapController.getDynamicOverlay();

    /* JADX INFO: renamed from: c */
    private final Handler f32357c = new a("mSearchHandler");

    /* JADX INFO: renamed from: d */
    private final C7291t0.b f32358d = new b();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.r$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message.what == 1005) {
                C6822r.this.m34735a(message);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.r$b */
    public class b implements C7291t0.b {
        public b() {
        }

        @Override // com.baidu.navisdk.util.common.C7291t0.b
        public void onTick(int i10) {
            if (LogUtil.LOGGABLE) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "tick: " + i10);
            }
            if (i10 == 0) {
                EnumC7268i enumC7268i = EnumC7268i.SEARCH;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNearbySearchController", "onTick: end --> isNaviBegin: " + C7255b0.m38006t() + ", isRouteSearchMode: " + C5415a.m26041k().m26058h());
                }
                if (C7255b0.m38006t() && C5415a.m26041k().m26058h()) {
                    C6822r.this.m34756b();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.r$c */
    public class c extends AbstractRunnableC7425b {
        public c(C6822r c6822r, String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            BNMapController.getInstance().resetRouteDetailIndex();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.r$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private static final C6822r f32361a = new C6822r();
    }

    /* JADX INFO: renamed from: a */
    private List<C4918x> m34736a(C4919y c4919y, boolean z10, boolean z11) {
        LogUtil.m37974e("RGNearbySearchController", "route nearby search success");
        ArrayList<C4918x> arrayListM22436g = c4919y.m22436g();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGNearbySearchController", "handleSuccessPoi --> poiList.size = " + arrayListM22436g.size());
            C5411b.m26009a("handleSuccessPoi", arrayListM22436g);
        }
        if (C5415a.m26041k().m26056f() == 1) {
            int i10 = 0;
            while (i10 < arrayListM22436g.size()) {
                if (EnumC5120b.INSTANCE.m23676c(arrayListM22436g.get(i10).f23491k) || i10 > 2) {
                    arrayListM22436g.remove(i10);
                    i10--;
                }
                i10++;
            }
            C4978h.m22785a("route search. handleSuccessPoi ---> list:" + arrayListM22436g.size());
            if (arrayListM22436g.isEmpty()) {
                C4978h.m22785a("route search. --> no result");
                m34744c(c4919y, z10);
                return null;
            }
        }
        int iM26037e = C5414e.m26037e(c4919y.m22439j());
        if (!z10) {
            C5415a.m26041k().m26046a(true);
            C5415a.m26041k().m26055e(arrayListM22436g.size());
            C5415a.m26041k().f26417j = c4919y;
            if (C5414e.m26039g(c4919y.m22439j())) {
                LogUtil.m37974e("RGNearbySearchController", "handleNoResultPoi--> save nearby search key to phone: key = " + C5415a.m26041k().m26047b() + ", subkey = " + C5415a.m26041k().m26052d());
                C7269i0.m38129a(C4665a.m20958c().m20959a()).m38143b(C5415a.m26041k().m26047b(), TextUtils.isEmpty(C5415a.m26041k().m26052d()) ? "" : C5415a.m26041k().m26052d());
            }
        }
        BNMapController.getInstance().setRouteSearchStatus(true);
        if (!z10 && C5415a.m26041k().m26056f() == 1) {
            C6773f.m34113d().m22737b(arrayListM22436g, c4919y, z11);
        }
        C5415a.m26041k().m26048b(iM26037e);
        if (C6784b.m34169g0().m34179I()) {
            m34742b(arrayListM22436g);
        }
        m34752a(arrayListM22436g, z11);
        if (!C6784b.m34169g0().m34179I()) {
            m34738a(arrayListM22436g, iM26037e, C5415a.m26041k().m26056f(), z11);
        }
        if (z11) {
            String str = JarUtils.getResources().getString(C4662R.string.nsdk_string_nearby_search_other_results) + c4919y.m22439j();
            if (!z10 && C5415a.m26041k().m26056f() != 1) {
                C6823s.m34780f0().m34854a(str, false);
            }
        } else if (C5415a.m26041k().m26056f() != 1) {
            C7411b c7411bM39083r = C7411b.m39083r();
            StringBuilder sb2 = new StringBuilder("");
            sb2.append(arrayListM22436g.size() == 1 ? 1 : 2);
            c7411bM39083r.m39087a("3.5.3.2", "1", sb2.toString(), "" + (C5415a.m26041k().m26056f() + 1));
        }
        if (!z10) {
            m34761g();
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo20022o0() != null) {
            interfaceC4704lM21161k.mo20022o0().mo18823a(arrayListM22436g);
        }
        return arrayListM22436g;
    }

    /* JADX INFO: renamed from: b */
    private void m34741b(C4919y c4919y, boolean z10) {
        LogUtil.m37974e("RGNearbySearchController", "route nearby search fail");
        if (c4919y != null) {
            int iM22443n = c4919y.m22443n();
            C7411b.m39083r().m39087a("3.5.3.3", "" + iM22443n, null, "" + (C5415a.m26041k().m26056f() + 1));
        }
        BNMapController.getInstance().setRouteSearchStatus(false);
        C5415a.m26041k().m26055e(-1);
        String string = JarUtils.getResources().getString(C4662R.string.nsdk_string_nearby_search_fail);
        C6773f.m34113d().mo22732a((List<C4918x>) null, c4919y, false);
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo20022o0() != null) {
            interfaceC4704lM21161k.mo20022o0().onSearchFailed();
        }
        if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
            m34758d();
        } else if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getTopState()) && C6784b.m34169g0().m34179I()) {
            m34758d();
        }
        if (z10) {
            return;
        }
        C6823s.m34780f0().m34854a(string, false);
    }

    /* JADX INFO: renamed from: c */
    private void m34744c(C4919y c4919y, boolean z10) {
        LogUtil.m37974e("RGNearbySearchController", "route nearby search no result");
        if (c4919y != null) {
            c4919y.m22433d();
            C7411b.m39083r().m39087a("3.5.3.2", "1", "0", "" + (C5415a.m26041k().m26056f() + 1));
            if (!z10) {
                C5415a.m26041k().m26046a(true);
                C5415a.m26041k().m26055e(0);
                C5415a.m26041k().f26417j = c4919y;
                if (C5414e.m26039g(c4919y.m22439j())) {
                    LogUtil.m37974e("RGNearbySearchController", "handleNoResultPoi--> save nearby search key to phone: key = " + C5415a.m26041k().m26047b() + ", subkey = " + C5415a.m26041k().m26052d());
                    C7269i0.m38129a(C4665a.m20958c().m20959a()).m38143b(C5415a.m26041k().m26047b(), TextUtils.isEmpty(C5415a.m26041k().m26052d()) ? "" : C5415a.m26041k().m26052d());
                }
            }
            BNMapController.getInstance().setRouteSearchStatus(false);
            String string = (!TextUtils.isEmpty(c4919y.m22446q()) && C5414e.m26038f(c4919y.m22439j())) ? JarUtils.getResources().getString(C4662R.string.nsdk_string_nearby_search_no_brand_result) : JarUtils.getResources().getString(C4662R.string.nsdk_string_nearby_search_no_result);
            if (C5415a.m26041k().m26056f() == 1) {
                C5415a.m26041k().m26046a(false);
                C6773f.m34113d().mo22732a((List<C4918x>) null, c4919y, false);
            } else if (!C6784b.m34169g0().m34179I()) {
                m34752a(new ArrayList<>(), false);
            }
            if (!z10) {
                m34761g();
            }
            if (!z10) {
                C6823s.m34780f0().m34854a(string, false);
            }
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k == null || interfaceC4704lM21161k.mo20022o0() == null) {
            return;
        }
        interfaceC4704lM21161k.mo20022o0().mo18823a(null);
    }

    /* JADX INFO: renamed from: d */
    private boolean m34745d(C4919y c4919y, boolean z10) {
        LogUtil.m37974e("RGNearbySearchController", "route nearby search other result");
        if (c4919y != null) {
            ArrayList<C4918x> arrayListM22436g = c4919y.m22436g();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGNearbySearchController", "handleOtherResultPoi --> poiList.size = " + arrayListM22436g.size());
                C5411b.m26009a("handleOtherResultPoi", arrayListM22436g);
            }
            if (arrayListM22436g != null && arrayListM22436g.size() > 0 && C5415a.m26041k().m26056f() != 1) {
                C7411b c7411bM39083r = C7411b.m39083r();
                StringBuilder sb2 = new StringBuilder("");
                sb2.append(arrayListM22436g.size() == 1 ? 1 : 2);
                c7411bM39083r.m39087a("3.5.3.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, sb2.toString(), "" + (C5415a.m26041k().m26056f() + 1));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static C6822r m34746h() {
        return d.f32361a;
    }

    /* JADX INFO: renamed from: i */
    private boolean m34747i() {
        C5571p c5571p;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5571p = (C5571p) c5978bM34245v.mo25969c(C5571p.class)) == null) {
            return false;
        }
        return c5571p.m27134d();
    }

    /* JADX INFO: renamed from: e */
    public void m34759e() {
        if (!C7259d0.m38034b(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_nearby_search_net_error));
        } else {
            if (C5411b.m26013b()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_nearby_search_offline_route_error));
                return;
            }
            C6784b.m34169g0().m34229f().m37351b(C6784b.m34169g0().m34229f().m37348a());
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null) {
                c5978bM34245v.m20786j().m19141e("RGNearbySearchComponent").m19123a(10001).m19126a();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m34760f() {
        m34743b(true);
        if (C6784b.m34169g0().m34179I()) {
            m34757c();
        }
        C6828x.m34987a().m35245a0();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29110c("RGScaleLogoComponent", 10001);
        }
        C6949t.m36781t().m36813s();
        C5411b.m26014c();
    }

    /* JADX INFO: renamed from: g */
    public void m34761g() {
        if (!C6784b.m34170h0() || !C5415a.m26041k().m26058h() || C5416b.m26061p().m26088m() || C5416b.m26061p().m26085j() || C5416b.m26061p().m26086k() || C5416b.m26061p().m26084i()) {
            return;
        }
        this.f32355a.m26004a(this.f32358d);
    }

    /* JADX INFO: renamed from: d */
    public void m34758d() {
        m34753a(true);
    }

    /* JADX INFO: renamed from: b */
    private void m34743b(boolean z10) {
        C5571p c5571p;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5571p = (C5571p) c5978bM34245v.mo25969c(C5571p.class)) == null) {
            return;
        }
        c5571p.m27133a(z10);
    }

    /* JADX INFO: renamed from: b */
    public void m34756b() {
        C7411b.m39083r().m39089b("3.f");
        C6784b.m34169g0().m34173C();
        m34760f();
        C6851a.m35113X1().m35248b();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGNearbySearchComponent").m19123a(10005).m19126a();
        }
        C6851a.m35113X1().m35283e0();
        C6851a.m35113X1().m35245a0();
        C6851a.m35113X1().m35288f0();
        C6851a.m35113X1().m35171J();
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo20022o0() != null) {
            interfaceC4704lM21161k.mo20022o0().onSearchExit();
        }
        m34758d();
    }

    /* JADX INFO: renamed from: b */
    private void m34742b(ArrayList<C4918x> arrayList) {
        if (C6784b.m34169g0().m34179I()) {
            ArrayList<C4873b> arrayListM34734a = m34734a(arrayList);
            if (arrayListM34734a.isEmpty()) {
                return;
            }
            C5416b.m26061p().m26066a(arrayList.get(0));
            this.f32356b.setDataSet(BNDynamicOverlay.Key.J_POI_LAYER, arrayListM34734a);
            this.f32356b.showAll(BNDynamicOverlay.Key.J_POI_LAYER);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34757c() {
        this.f32356b.clear(BNDynamicOverlay.Key.J_POI_LAYER);
        this.f32356b.cancelFocusAll(BNDynamicOverlay.Key.J_POI_LAYER);
        this.f32356b.cancelZoom(BNDynamicOverlay.Key.J_POI_LAYER);
        this.f32356b.hideAll(BNDynamicOverlay.Key.J_POI_LAYER);
    }

    /* JADX INFO: renamed from: a */
    private boolean m34740a(Context context, ArrayList<String> arrayList, ArrayList<String> arrayList2, int i10, Handler handler, int i11) {
        m34760f();
        m34743b(false);
        boolean zM26011a = C5411b.m26011a(context, arrayList, arrayList2, i10, handler, i11);
        if (zM26011a) {
            return zM26011a;
        }
        LogUtil.m37974e("RGNearbySearchController", "asyncRouteSearchPoiByType: Error");
        C7411b.m39083r().m39087a("3.5.3.3", "0", null, "" + (i11 + 1));
        if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
            m34758d();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public List<C4918x> m34735a(Message message) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGNearbySearchComponent").m19123a(10008).m19126a();
        }
        if (!C5415a.m26041k().f26410c) {
            LogUtil.m37974e("RGNearbySearchController", "handleRouteSearch has been cancel");
            if (C5415a.m26041k().m26056f() == 1) {
                C6741d.m33915k().m33933i();
            }
            return null;
        }
        C5415a.m26041k().f26410c = false;
        C4539j c4539j = (C4539j) message.obj;
        if (message.arg1 != 0) {
            C7411b.m39083r().m39087a("3.5.3.3", "0", null, "" + (C5415a.m26041k().m26056f() + 1));
            C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_nearby_search_fail), false);
            C6773f.m34113d().mo22732a((List<C4918x>) null, (C4919y) null, false);
            LogUtil.m37974e("RGNearbySearchController", "route search pager fail");
            return null;
        }
        return m34748a((C4919y) c4539j.f21758b, false);
    }

    /* JADX INFO: renamed from: a */
    public List<C4918x> m34748a(C4919y c4919y, boolean z10) {
        LogUtil.m37974e("RGNearbySearchController", "showRouteSearchPoiList: --> isByOrientationChange" + z10);
        if (m34747i()) {
            return null;
        }
        if (C5415a.m26041k().m26056f() == 1 && !C6741d.m33915k().m33930f() && !C4338e.m19198E().m19253n()) {
            LogUtil.m37974e("XDVoice", "show route search by voice, not roused, return");
            return null;
        }
        if (c4919y != null && 6 == c4919y.m22444o()) {
            int iM22442m = c4919y.m22442m();
            int iM22443n = c4919y.m22443n();
            int iM22433d = c4919y.m22433d();
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("RGNearbySearchController", "showRouteSearchPoiList: --> result: " + iM22442m + ", status: " + iM22443n + ", enType: " + iM22433d);
            }
            if (iM22442m != 0) {
                if (iM22443n == 11) {
                    m34744c(c4919y, z10);
                } else {
                    m34741b(c4919y, z10);
                }
                return null;
            }
            boolean zM34745d = iM22433d == 1 ? m34745d(c4919y, z10) : false;
            ArrayList<C4918x> arrayListM22436g = c4919y.m22436g();
            if (arrayListM22436g != null && arrayListM22436g.size() > 0) {
                return m34736a(c4919y, z10, zM34745d);
            }
            m34741b(c4919y, z10);
        } else {
            m34741b(c4919y, z10);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m34749a() {
        this.f32355a.m26003a();
    }

    /* JADX INFO: renamed from: a */
    public void m34752a(ArrayList<C4918x> arrayList, boolean z10) {
        if (C6784b.m34169g0().m34179I()) {
            if (arrayList.isEmpty()) {
                return;
            }
            int i10 = arrayList.get(0).f23479B;
            Bundle bundle = new Bundle();
            bundle.putInt("key_type_show_views", 8);
            bundle.putBoolean("key_type_need_auto_exit", true);
            bundle.putInt("key_auto_exit_time", 40000);
            bundle.putInt("id", i10);
            bundle.putBoolean("isOtherResult", z10);
            if (C6938i.m36542u().m36568l()) {
                C6784b.m34169g0().m34249z();
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            }
            if (RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getTopState())) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
            return;
        }
        if (!RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
            LogUtil.m37974e("RGNearbySearchController", "entry nearby search state with result");
            if (C6938i.m36542u().m36568l()) {
                C6784b.m34169g0().m34249z();
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            }
            if (RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getTopState())) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_NEARBY_SEARCH);
            return;
        }
        LogUtil.m37974e("RGNearbySearchController", "is already in nearby search state");
        C6828x.m34987a().m35315l(1);
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGNearbySearchComponent").m19123a(10004).m19126a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34753a(boolean z10) {
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo20012k0();
        }
        if (C6741d.m33915k().m33928d() && z10) {
            C6741d.m33915k().m33933i();
        } else if (C6784b.m34169g0().m34179I()) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        } else {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_NEARBY_SEARCH);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m34754a(ArrayList<String> arrayList, ArrayList<String> arrayList2, int i10) {
        if (arrayList == null || arrayList.size() == 0 || TextUtils.isEmpty(arrayList.get(0))) {
            return false;
        }
        if (arrayList2 == null || arrayList2.size() == 0 || TextUtils.isEmpty(arrayList2.get(0))) {
            arrayList2 = new ArrayList<>();
            arrayList2.add(C7269i0.m38129a(C4665a.m20958c().m20959a()).m38134a(arrayList.get(0), ""));
        }
        if (arrayList.size() != 0 && !TextUtils.isEmpty(arrayList.get(0))) {
            String strM26040h = C5414e.m26040h(arrayList2.get(0));
            arrayList2.clear();
            arrayList2.add(strM26040h);
            if (arrayList2.size() != 0 && !TextUtils.isEmpty(arrayList2.get(0))) {
                C7411b.m39083r().m39087a("3.5.3.7", C5414e.m26030a(arrayList2.get(0)), "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            } else {
                C7411b.m39083r().m39087a("3.5.3", C5414e.m26035c(arrayList.get(0)), null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            }
        }
        return m34755a(arrayList, arrayList2, i10, 1);
    }

    /* JADX INFO: renamed from: a */
    public boolean m34755a(ArrayList<String> arrayList, ArrayList<String> arrayList2, int i10, int i11) {
        if (arrayList != null && arrayList.size() != 0) {
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410308", "410308");
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410309", arrayList.get(0));
            boolean zM34740a = m34740a(C4665a.m20958c().m20959a(), arrayList, arrayList2, i10, this.f32357c, i11);
            if (zM34740a) {
                C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
                if (c5978bM34245v != null) {
                    c5978bM34245v.m20786j().m19141e("RGNearbySearchComponent").m19123a(10007).m19126a();
                }
                return zM34740a;
            }
            C5978b c5978bM34245v2 = C6784b.m34169g0().m34245v();
            if (c5978bM34245v2 != null) {
                c5978bM34245v2.m20786j().m19141e("RGNearbySearchComponent").m19123a(10002).m19126a();
            }
            C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_nearby_search_net_error), false);
            return zM34740a;
        }
        LogUtil.m37974e("RGNearbySearchController", "key word is null");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m34751a(int i10, boolean z10) {
        BNDynamicOverlay bNDynamicOverlay = this.f32356b;
        if (z10) {
            bNDynamicOverlay.zoomAll(BNDynamicOverlay.Key.J_POI_LAYER);
        } else {
            bNDynamicOverlay.zoom(BNDynamicOverlay.Key.J_POI_LAYER, 1, null, new int[]{1, 4});
        }
        this.f32356b.focusIds(BNDynamicOverlay.Key.J_POI_LAYER, i10);
        C7424a.m39137c(new c(this, "RGNearbySearchController:resetRouteDetailIndex"));
    }

    /* JADX INFO: renamed from: a */
    public void m34750a(int i10) {
        if (C6784b.m34169g0().m34179I()) {
            this.f32356b.cancelFocusAll(BNDynamicOverlay.Key.J_POI_LAYER);
            this.f32356b.focusIds(BNDynamicOverlay.Key.J_POI_LAYER, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m34738a(ArrayList<C4918x> arrayList, int i10, int i11, boolean z10) {
        float fM23694d;
        boolean zM35163G0 = C6828x.m34987a().m35163G0();
        Rect rect = new Rect();
        C6378a c6378a = C6378a.f29433a;
        int iM31099d = c6378a.m31099d();
        int iM31101e = c6378a.m31101e();
        C4723c c4723cM37586b = C7050b.m37586b(1);
        if (c4723cM37586b.m21265a()) {
            iM31099d -= zM35163G0 ? c4723cM37586b.f22392f : c4723cM37586b.f22393g;
        }
        if (zM35163G0) {
            rect.left = 0;
            if (i11 == 1) {
                fM23694d = JarUtils.getResources().getDisplayMetrics().density * 210.0f;
            } else {
                fM23694d = c4723cM37586b.m21265a() ? LlmConfig.TEMPERATURE_MIN : C5121a.m23683e().m23694d();
            }
            rect.top = (iM31099d - ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c())) - ((int) (fM23694d + 0.5f));
            rect.right = iM31101e;
            float dimension = JarUtils.getResources().getDimension(C4662R.dimen.nsdk_rg_cp_bottom_height);
            rect.bottom = (int) (0.5f + dimension);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNearbySearchController", "updatePoiBkgLayer: " + dimension + SystemInfoUtil.COMMA + iM31099d + SystemInfoUtil.COMMA + fM23694d + SystemInfoUtil.COMMA + ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c()));
            }
        } else {
            rect.left = C6828x.m34987a().m35362x();
            C7049a c7049a = C7049a.f34325a;
            rect.top = c7049a.m37568a() - ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            int iM37570c = c7049a.m37570c();
            if (c4723cM37586b.m21265a()) {
                iM37570c -= c4723cM37586b.f22393g;
            }
            rect.right = iM37570c;
            rect.bottom = (int) JarUtils.getResources().getDimension(C4662R.dimen.nsdk_rg_cp_bottom_height);
        }
        C5411b.m26010a(arrayList, i10, i11);
        m34739a(arrayList, i11, zM35163G0, rect, z10);
    }

    /* JADX INFO: renamed from: a */
    private void m34739a(List<C4918x> list, int i10, boolean z10, Rect rect, boolean z11) {
        Rect rectM26005a;
        RoutePlanNode routePlanNodeM22508g;
        if (i10 == 1) {
            Bundle bundle = new Bundle();
            int[] iArr = new int[list.size() * 2];
            int i11 = 0;
            for (C4918x c4918x : list) {
                iArr[i11] = c4918x.f23491k.getLongitudeE6();
                iArr[i11 + 1] = c4918x.f23491k.getLatitudeE6();
                i11 += 2;
            }
            bundle.putIntArray("geoList", iArr);
            BNRouteGuider.getInstance().getRouteInfoInUniform(13, bundle);
            rectM26005a = new Rect();
            rectM26005a.left = (int) bundle.getDouble("bound_left");
            rectM26005a.right = (int) bundle.getDouble("bound_right");
            rectM26005a.top = (int) bundle.getDouble("bound_top");
            rectM26005a.bottom = (int) bundle.getDouble("bound_bottom");
        } else {
            ArrayList arrayList = new ArrayList(list);
            if (!z11) {
                GeoPoint geoPointM38715a = C7366h.m38715a();
                if (geoPointM38715a != null && geoPointM38715a.isValid()) {
                    C4918x c4918x2 = new C4918x();
                    c4918x2.f23491k = geoPointM38715a;
                    arrayList.add(c4918x2);
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGNearbySearchController", "updatePoiBkgLayer --> carPt = " + geoPointM38715a);
                }
                C4918x c4918x3 = new C4918x();
                C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
                if (c4927f != null && (routePlanNodeM22508g = c4927f.m22508g()) != null) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("RGNearbySearchController", "updatePoiBkgLayer --> endPoint = " + routePlanNodeM22508g.getGeoPoint());
                    }
                    c4918x3.f23491k = routePlanNodeM22508g.getGeoPoint();
                    arrayList.add(c4918x3);
                }
            }
            rectM26005a = C5411b.m26005a(arrayList);
        }
        C6821q.m34723c().m34727a(rectM26005a, rect, z10, ViewOnKeyListenerC7547l.b.eAnimationViewall, 1000, true);
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<C4873b> m34734a(ArrayList<C4918x> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<C4873b> arrayList2 = new ArrayList<>();
            int size = arrayList.size();
            int i10 = 0;
            for (C4918x c4918x : arrayList) {
                C4873b c4873bM34732a = m34732a(c4918x, i10, size);
                c4918x.f23479B = c4873bM34732a.f23040a;
                arrayList2.add(c4873bM34732a);
                i10++;
            }
            return arrayList2;
        }
        return new ArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    private C4873b m34732a(C4918x c4918x, int i10, int i11) {
        String value;
        int i12;
        C4873b c4873b = new C4873b();
        c4873b.m22037a(C7286r.m38259a(c4918x.f23491k));
        if (i11 == 1) {
            String value2 = C5414e.m26031a().get("default");
            for (Map.Entry<String, String> entry : C5414e.m26031a().entrySet()) {
                String key = entry.getKey() == null ? "" : entry.getKey();
                if (key.length() == 4 && !TextUtils.isEmpty(c4918x.f23478A) && (TextUtils.equals(c4918x.f23478A, key) || TextUtils.equals(c4918x.f23478A.substring(0, 2), key))) {
                    value2 = entry.getValue();
                    break;
                }
            }
            String[] strArr = {"", value2, c4918x.f23485e, "", "", ""};
            c4873b.m22042b(1591);
            c4873b.m22040a(strArr);
            return c4873b;
        }
        Iterator<Map.Entry<String, String>> it = C5414e.m26034b().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                value = "";
                break;
            }
            Map.Entry<String, String> next = it.next();
            String key2 = next.getKey() == null ? "" : next.getKey();
            if (key2.length() == 4 && !TextUtils.isEmpty(c4918x.f23478A) && (TextUtils.equals(c4918x.f23478A, key2) || TextUtils.equals(c4918x.f23478A.substring(0, 2), key2))) {
                value = next.getValue();
                break;
            }
        }
        for (Map.Entry<String, String> entry2 : C5414e.m26034b().entrySet()) {
            if (TextUtils.equals(String.valueOf(c4918x.f23499s), entry2.getKey() == null ? "" : entry2.getKey())) {
                value = entry2.getValue();
                break;
            }
        }
        String[] strArr2 = new String[6];
        strArr2[0] = String.valueOf(i10 + 1);
        if (TextUtils.isEmpty(value)) {
            i12 = i10 > 4 ? 1611 : 1599;
            strArr2[1] = "";
        } else {
            i12 = i10 > 4 ? 1609 : 1590;
            strArr2[1] = value;
        }
        strArr2[2] = m34733a(c4918x.f23485e);
        if (!TextUtils.isEmpty(c4918x.f23500t)) {
            strArr2[3] = "1801";
            strArr2[4] = "143";
            strArr2[5] = c4918x.f23500t;
        } else {
            strArr2[3] = "-1";
            strArr2[4] = "0";
            strArr2[5] = "";
        }
        c4873b.m22042b(i12);
        c4873b.m22040a(strArr2);
        return c4873b;
    }

    /* JADX INFO: renamed from: a */
    private String m34733a(String str) {
        int length = str.length();
        if (length < 9) {
            return str;
        }
        return str.substring(0, 4) + "..." + str.substring(length - 5, length);
    }
}
