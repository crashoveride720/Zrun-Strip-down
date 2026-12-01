package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi;

import android.text.TextUtils;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.C4919y;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.module.asr.C4977g;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.module.asr.busi.AbstractC4967a;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6738a;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.f */
/* JADX INFO: loaded from: classes3.dex */
public class C6773f extends AbstractC4967a {

    /* JADX INFO: renamed from: f */
    private static C6773f f32078f;

    private C6773f() {
        super(C4338e.m19198E(), new a());
    }

    /* JADX INFO: renamed from: d */
    public static C6773f m34113d() {
        if (f32078f == null) {
            f32078f = new C6773f();
        }
        return f32078f;
    }

    /* JADX INFO: renamed from: a */
    public void m34114a(ArrayList<String> arrayList, ArrayList<String> arrayList2, boolean z10) {
        this.f23803d = z10;
        if (z10) {
            C4980b.m22796a("3.c.n.2");
        }
        if (C4977g.m22784a()) {
            C4978h.m22789c(JarUtils.getResources().getString(C4662R.string.asr_rg_pref_route_search_not_use));
            return;
        }
        ArrayList<C5119a> arrayListM23679e = EnumC5120b.INSTANCE.m23679e();
        int iM37601i = C7050b.m37601i();
        if (arrayListM23679e != null && arrayListM23679e.size() >= iM37601i) {
            C4978h.m22789c("已无法添加更多途经点，将继续当前导航");
            C6823s.m34780f0().m34854a("已无法添加更多途经点，将继续当前导航", false);
            C6823s.m34780f0().m34854a("已无法添加更多途经点，将继续当前导航", true);
            return;
        }
        C6822r.m34746h().m34754a(arrayList, arrayList2, 20);
        if (arrayList != null) {
            String str = arrayList.get(0);
            this.f23800a = str;
            if (arrayList2 != null) {
                if (TextUtils.equals(str, IBNRouteResultManager.NearbySearchKeyword.Gas_Station) || TextUtils.equals(this.f23800a, IBNRouteResultManager.NearbySearchKeyword.Charging_Station)) {
                    this.f23800a = arrayList2.get(0) + this.f23800a;
                } else {
                    this.f23800a = arrayList2.get(0);
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("routeSearch type:");
        sb2.append(arrayList == null ? "null" : arrayList.get(0));
        sb2.append(" detail:");
        sb2.append(arrayList2 != null ? arrayList2.get(0) : "null");
        C4978h.m22785a(sb2.toString());
    }

    @Override // com.baidu.navisdk.module.asr.busi.AbstractC4967a
    /* JADX INFO: renamed from: c */
    public String mo22740c() {
        return "0";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.f$a */
    public static class a implements AbstractC4967a.e {

        /* JADX INFO: renamed from: a */
        private String f32079a = "";

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.f$a$a, reason: collision with other inner class name */
        public class C21534a extends AbstractRunnableC7425b {
            public C21534a(String str) {
                super(str);
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                a.this.m34118f();
            }
        }

        /* JADX INFO: renamed from: d */
        private void m34116d() {
            ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22468a();
            C5412c.m26027b();
            C5412c.m26019a();
            BNMapController.getInstance().updateLayer(4);
            BNMapController.getInstance().clearLayer(4);
            BNMapController.getInstance().showLayer(4, false);
        }

        /* JADX INFO: renamed from: e */
        private static boolean m34117e() {
            if (!C6828x.m34987a().m35154D0()) {
                if (!C6929b0.m36405D().m36450s()) {
                    return false;
                }
                String strM37807g = C7080b.m37807g(C4662R.string.nsdk_intercept_pre_yawing_route_tip);
                C6823s.m34780f0().m34854a(strM37807g, false);
                C4338e.m19198E().m19236b(C4980b.m22799b(strM37807g));
                return true;
            }
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoiceAbstractAsrNearbySearchQuery", "isInterceptRecalRouteForVdrGuide: ");
            }
            String strM37807g2 = C7080b.m37807g(C4662R.string.nsdk_vdr_intercept_recal_route_tip);
            C6823s.m34780f0().m34854a(strM37807g2, false);
            C4338e.m19198E().m19236b(C4980b.m22799b(strM37807g2));
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m34118f() {
            m34116d();
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null) {
                c5978bM34245v.m29110c("RGScaleLogoComponent", 10001);
            }
            C6949t.m36781t().m36813s();
            C6822r.m34746h().m34753a(false);
        }

        @Override // com.baidu.navisdk.module.asr.busi.AbstractC4967a.e
        /* JADX INFO: renamed from: a */
        public void mo22743a(C4918x c4918x) {
            RGRoutePlanFunc rGRoutePlanFunc;
            if (c4918x == null || m34117e()) {
                return;
            }
            C7411b.m39083r().m39087a("3.g.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            ArrayList<C5119a> arrayListM23679e = EnumC5120b.INSTANCE.m23679e();
            int iM37601i = C7050b.m37601i();
            if (arrayListM23679e.size() >= iM37601i) {
                String strM37785a = C7080b.m37785a(C4662R.string.nsdk_string_rg_max_add_via_exceeded, Integer.valueOf(iM37601i));
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), strM37785a);
                m34118f();
                C4338e.m19198E().m19236b(C4980b.m22799b(strM37785a));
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
            C6929b0.f33537E = 1;
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
                return;
            }
            rGRoutePlanFunc.m28241a(c4918x.f23491k, c4918x.f23485e, c4918x.f23496p, c4918x.f23506z);
        }

        @Override // com.baidu.navisdk.module.asr.busi.AbstractC4967a.e
        /* JADX INFO: renamed from: b */
        public void mo22745b(C4918x c4918x) {
            RGRoutePlanFunc rGRoutePlanFunc;
            if (c4918x == null || m34117e()) {
                return;
            }
            BNRoutePlaner.getInstance().m20503h(0);
            C6929b0.f33537E = 13;
            this.f32079a = c4918x.f23485e;
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
                return;
            }
            rGRoutePlanFunc.m28244a(c4918x.f23485e, c4918x.f23491k, c4918x.f23496p);
        }

        @Override // com.baidu.navisdk.module.asr.busi.AbstractC4967a.e
        /* JADX INFO: renamed from: c */
        public void mo22746c() {
            m34118f();
            C4338e.m19198E().m19236b(C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.asr_rg_switch_route_cancel)));
        }

        @Override // com.baidu.navisdk.module.asr.busi.AbstractC4967a.e
        /* JADX INFO: renamed from: b */
        public void mo22744b() {
            C7424a.m39137c(new C21534a("XDVoiceAbstractAsrNearbySearchQuery"));
        }

        @Override // com.baidu.navisdk.module.asr.busi.AbstractC4967a.e
        /* JADX INFO: renamed from: a */
        public C4354a mo22741a(List<C4918x> list, int i10) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoiceAbstractAsrNearbySearchQuery", "getRouteSearchData confirmNum: " + i10);
            }
            String str = list.size() == 1 ? "route_search" : "route_search_multi_result";
            JSONArray jSONArray = new JSONArray();
            try {
                for (C4918x c4918x : list) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", c4918x.f23496p);
                    jSONObject.put("name", c4918x.f23485e);
                    jSONObject.put("address", c4918x.f23487g);
                    jSONObject.put("route_cost", c4918x.f23501u);
                    jSONObject.put("distance", c4918x.f23488h);
                    jSONObject.put(MapItem.KEY_CLICK_TAG, c4918x.f23500t);
                    jSONArray.put(jSONObject);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            C4354a c4354aM33899b = C6738a.m33898d().m33899b(str, jSONArray);
            c4354aM33899b.m19337a("confirm_num", Integer.valueOf(i10));
            return c4354aM33899b;
        }

        @Override // com.baidu.navisdk.module.asr.busi.AbstractC4967a.e
        /* JADX INFO: renamed from: a */
        public String mo22742a() {
            return this.f32079a;
        }
    }

    @Override // com.baidu.navisdk.module.asr.busi.AbstractC4967a
    /* JADX INFO: renamed from: a */
    public void mo22732a(List<C4918x> list, C4919y c4919y, boolean z10) {
        if (C5415a.m26041k().m26056f() != 1) {
            return;
        }
        super.mo22732a(list, c4919y, z10);
    }
}
