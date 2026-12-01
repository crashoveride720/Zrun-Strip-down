package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.model.datastruct.C4884d;
import com.baidu.navisdk.model.datastruct.C4905k;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.AbstractC4922a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.vehiclemanager.C5368a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p687vo.C19606c0;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C6772e {

    /* JADX INFO: renamed from: a */
    private int f32074a;

    /* JADX INFO: renamed from: b */
    private C4866b f32075b;

    /* JADX INFO: renamed from: c */
    private final AbstractHandlerC4544d f32076c = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.e$a */
    public static final class a extends AbstractHandlerC7427b {
        public a() {
            super("PRoute");
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4099);
            observe(4175);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            message.getClass();
            EnumC7268i.ASR.m38122e("RGAsrDirectCalRoute", "PRoute message's what is" + message.what);
            if (message.what == 4099) {
                if (message.arg1 == 0) {
                    Bundle bundle = new Bundle();
                    BNRoutePlaner.getInstance().m20338a(new ArrayList<>(), bundle);
                    if (bundle.containsKey("unRoutePlanID")) {
                        if (C6772e.this.f32074a == bundle.getInt("unRoutePlanID")) {
                            C6772e.this.m34107b();
                            C5368a.m25764a(bundle, C5369b.m25766i().mo21370c());
                        }
                    }
                } else {
                    C6772e.this.m34102a();
                }
            }
            C7439b.m39159b(this);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m34105a(List<? extends C4866b.a> list) {
        RGRoutePlanFunc rGRoutePlanFunc;
        C7439b.m39156a(this.f32076c);
        C6929b0.f33537E = 14;
        C4866b.a aVar = (C4866b.a) C20771a0.m97544j0(list);
        List<? extends C4866b.a> listSubList = list.size() > 1 ? list.subList(0, C20803r.m97727n(list)) : null;
        RoutePlanNode routePlanNodeM34101a = m34101a(aVar);
        ArrayList<RoutePlanNode> arrayList = new ArrayList<>();
        if (listSubList != null) {
            Iterator<? extends C4866b.a> it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(m34101a(it.next()));
            }
        }
        Bundle bundle = new Bundle();
        C4866b c4866b = this.f32075b;
        if (!TextUtils.isEmpty(c4866b != null ? c4866b.f22979c : null)) {
            C4866b c4866b2 = this.f32075b;
            bundle.putString("speech_id", c4866b2 != null ? c4866b2.f22979c : null);
        }
        bundle.putBoolean("force_clear_last_route_plan_node", false);
        C4884d c4884d = new C4884d();
        AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
        if (abstractC4922aM22466a == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
            return;
        }
        C4927f c4927f = (C4927f) abstractC4922aM22466a;
        GeoPoint geoPointM38716b = C7366h.m38716b();
        if ((geoPointM38716b == null || !geoPointM38716b.isValid()) && !C4820j.m21710e()) {
            c4884d.m22221b(c4927f.m22523o());
        }
        if (c4884d.m22226g() == null) {
            c4884d.m22221b(new RoutePlanNode(geoPointM38716b, 3, "我的位置", null));
        }
        c4884d.m22226g().setNodeType(3);
        c4884d.m22219a(arrayList);
        c4884d.m22218a(routePlanNodeM34101a);
        c4884d.m22217a(bundle);
        c4884d.m22215a(2);
        BNRoutePlaner.getInstance().f21838w = c4884d.m22220b();
        BNSettingManager.setEndNode(c4884d.m22220b());
        if (BNRoutePlaner.getInstance().m20371s() != 4) {
            BNRoutePlaner.getInstance().m20366p(1);
            BNRoutePlaner.getInstance().m20503h(0);
        } else {
            BNRoutePlaner.getInstance().m20366p(4);
            BNRoutePlaner.getInstance().m20503h(2);
        }
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28237a(c4884d, 0);
        }
        this.f32074a = BNRoutePlaner.getInstance().m20375v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m34107b() {
        String strM93824Q;
        String strM93824Q2;
        C4866b c4866b = this.f32075b;
        if (c4866b != null) {
            String str = c4866b.f22999m;
            if (str != null) {
                C4905k c4905kM22378a = C4905k.f23352f.m22378a(C4666b.m21087r());
                strM93824Q2 = C19606c0.m93824Q(str, "home", String.valueOf(c4905kM22378a != null ? c4905kM22378a.m22368a() : null), false, 4, null);
            } else {
                strM93824Q2 = null;
            }
            c4866b.f22999m = strM93824Q2;
        }
        C4866b c4866b2 = this.f32075b;
        if (c4866b2 != null) {
            String str2 = c4866b2.f22999m;
            if (str2 != null) {
                C4905k c4905kM22378a2 = C4905k.f23352f.m22378a(C4666b.m21081m());
                strM93824Q = C19606c0.m93824Q(str2, "company", String.valueOf(c4905kM22378a2 != null ? c4905kM22378a2.m22368a() : null), false, 4, null);
            } else {
                strM93824Q = null;
            }
            c4866b2.f22999m = strM93824Q;
        }
        C4338e c4338eM19198E = C4338e.m19198E();
        C4866b c4866b3 = this.f32075b;
        c4338eM19198E.m19229a(c4866b3 != null ? c4866b3.f22999m : null);
    }

    /* JADX INFO: renamed from: c */
    private final boolean m34110c(List<? extends C4866b.a> list) {
        for (C4866b.a aVar : list) {
            if (TextUtils.equals(aVar.f23027a, "home")) {
                C4905k c4905kM22378a = C4905k.f23352f.m22378a(C4666b.m21087r());
                if (c4905kM22378a == null) {
                    C4338e.m19198E().m19229a(C7080b.m37807g(C4662R.string.asr_direct_cal_route_no_home));
                    return false;
                }
                m34103a(aVar, c4905kM22378a);
            } else if (TextUtils.equals(aVar.f23027a, "company")) {
                C4905k c4905kM22378a2 = C4905k.f23352f.m22378a(C4666b.m21081m());
                if (c4905kM22378a2 == null) {
                    C4338e.m19198E().m19229a(C7080b.m37807g(C4662R.string.asr_direct_cal_route_no_company));
                    return false;
                }
                m34103a(aVar, c4905kM22378a2);
            } else {
                continue;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m34111d(List<? extends C4866b.a> list) {
        int size = list.size() - 1;
        ArrayList<C5119a> arrayListM23679e = EnumC5120b.INSTANCE.m23679e();
        arrayListM23679e.getClass();
        int size2 = arrayListM23679e.size();
        int iM37601i = C7050b.m37601i();
        if (size + size2 <= iM37601i) {
            return true;
        }
        C4338e.m19198E().m19229a(C7080b.m37785a(C4662R.string.asr_direct_cal_route_too_many_via_node, C7283p0.m38209a(iM37601i)));
        return false;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m34108b(List<? extends C4866b.a> list) {
        if (list != null && list.size() > 0) {
            GeoPoint geoPointM38716b = C7366h.m38716b();
            if (geoPointM38716b != null && geoPointM38716b.isValid()) {
                return true;
            }
            C4338e.m19198E().m19229a(C7080b.m37807g(C4662R.string.asr_rg_gps_error));
            return false;
        }
        C4338e.m19198E().m19229a(C7080b.m37807g(C4662R.string.asr_direct_cal_route_cal_fail));
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m34112a(C4866b c4866b) {
        c4866b.getClass();
        this.f32075b = c4866b;
        List<C4866b.a> list = c4866b.f22959L0;
        if (m34108b(list)) {
            list.getClass();
            if (m34111d(list) && m34110c(list)) {
                m34105a(list);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final RoutePlanNode m34101a(C4866b.a aVar) {
        RoutePlanNode routePlanNode = new RoutePlanNode();
        routePlanNode.setFrom(aVar.f23031e);
        routePlanNode.setName(aVar.f23028b);
        routePlanNode.setUID(aVar.f23027a);
        routePlanNode.setGeoPoint(new GeoPoint(aVar.f23029c, aVar.f23030d));
        return routePlanNode;
    }

    /* JADX INFO: renamed from: a */
    private final void m34103a(C4866b.a aVar, C4905k c4905k) {
        aVar.f23028b = c4905k.m22368a();
        aVar.f23027a = c4905k.m22377e();
        aVar.f23029c = c4905k.m22371b();
        aVar.f23030d = c4905k.m22374c();
        if (c4905k.m22376d() == 1) {
            aVar.f23031e = 4;
        } else {
            aVar.f23031e = 5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m34102a() {
        C4338e.m19198E().m19229a(C7080b.m37807g(C4662R.string.asr_direct_cal_route_cal_fail));
    }
}
