package com.baidu.navisdk.p159ui.routeguide.control;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4585b;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.n */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class C6818n {

    /* JADX INFO: renamed from: a */
    private static volatile C6818n f32347a;

    /* JADX INFO: renamed from: f */
    public static C6818n m34704f() {
        if (f32347a == null) {
            synchronized (C6818n.class) {
                try {
                    if (f32347a == null) {
                        f32347a = new C6818n();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32347a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m34709a(GeoPoint geoPoint, int i10, String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "removeViaPtToCalcRoute --> geoPoint = " + geoPoint + "uid:" + str);
        }
        C4585b c4585bM34714c = m34714c();
        if (c4585bM34714c == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "removeViaPtToCalc RouterequestV2 is null!!!");
            }
            return false;
        }
        if (i10 > 0) {
            c4585bM34714c.f21873f = i10;
        }
        List<RoutePlanNode> list = c4585bM34714c.f21870c;
        if (list != null && list.size() > 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "removeViaPtToCalcRoute: before remove via, request is " + c4585bM34714c);
            }
            C5119a c5119a = !TextUtils.isEmpty(str) ? new C5119a(geoPoint, str) : new C5119a(geoPoint);
            EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
            C5119a c5119aM23674c = enumC5120b.m23674c(c5119a);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "removeViaPtToCalcRoute:before remove via, node is " + c5119aM23674c);
            }
            if (c5119aM23674c != null) {
                c4585bM34714c.f21870c.remove(c5119aM23674c);
                enumC5120b.m23680e(new C5119a(c5119aM23674c));
            }
        }
        Bundle bundle = new Bundle();
        c4585bM34714c.f21885r = bundle;
        bundle.putBoolean("force_clear_last_route_plan_node", false);
        BNRoutePlaner.getInstance().m20503h(3);
        C6784b.m34169g0().m34207a(c4585bM34714c, true);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m34713b() {
    }

    /* JADX INFO: renamed from: c */
    public C4585b m34714c() {
        C4585b c4585b = new C4585b();
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        GeoPoint geoPointM38716b = C7366h.m38716b();
        if (geoPointM38716b == null || !geoPointM38716b.isValid()) {
            if (C4820j.m21710e()) {
                return null;
            }
            c4585b.f21868a = c4927f.m22523o();
        }
        if (geoPointM38716b != null) {
            c4585b.f21868a = new RoutePlanNode(geoPointM38716b, 3, "我的位置", null);
        }
        RoutePlanNode routePlanNode = c4585b.f21868a;
        if (routePlanNode == null) {
            return null;
        }
        routePlanNode.mNodeType = 3;
        if (c4585b.f21870c == null) {
            c4585b.f21870c = new ArrayList();
        }
        c4585b.f21870c.addAll(EnumC5120b.INSTANCE.m23679e());
        RoutePlanNode routePlanNodeM22508g = c4927f.m22508g();
        c4585b.f21869b = routePlanNodeM22508g;
        if (routePlanNodeM22508g == null) {
            EnumC7268i.ROUTE_PLAN.m38105a("Common: ", "getNormalRPRequest return endNode is null");
            return null;
        }
        routePlanNodeM22508g.mNodeType = 1;
        c4585b.f21873f = 2;
        c4585b.f21874g = 0;
        c4585b.f21883p = null;
        return c4585b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m34715d() {
        return m34707a(0, 2);
    }

    /* JADX INFO: renamed from: e */
    public void m34716e() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m34712a(GeoPoint geoPoint, String str, String str2) {
        return m34710a(geoPoint, str, -1, str2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m34710a(GeoPoint geoPoint, String str, int i10, String str2) {
        return m34711a(geoPoint, str, i10, str2, 0, 1, 1, null, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m34711a(GeoPoint geoPoint, String str, int i10, String str2, int i11, int i12, int i13, Bundle bundle, boolean z10) {
        C4585b c4585bM34714c = m34714c();
        if (c4585bM34714c == null) {
            return false;
        }
        if (i10 > 0) {
            c4585bM34714c.f21873f = i10;
        }
        RoutePlanNode routePlanNode = new RoutePlanNode(geoPoint, i13, null, null);
        routePlanNode.mName = str;
        routePlanNode.mNodeType = i12;
        routePlanNode.mIconType = i11;
        routePlanNode.setUID(str2);
        if (!C4820j.m21710e() && z10) {
            c4585bM34714c.f21870c.add(routePlanNode);
        } else {
            c4585bM34714c.f21870c.add(0, routePlanNode);
        }
        Bundle bundle2 = new Bundle();
        c4585bM34714c.f21885r = bundle2;
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        c4585bM34714c.f21885r.putBoolean("force_clear_last_route_plan_node", false);
        StringBuilder sb2 = new StringBuilder("addViaPtToCalcRoute() --> viaNodes.size() = ");
        List<RoutePlanNode> list = c4585bM34714c.f21870c;
        sb2.append(list != null ? list.size() : 0);
        LogUtil.m37974e("RouteGuide", sb2.toString());
        LogUtil.m37974e("RouteGuide", "addViaPtToCalcRoute() --> requestV2 = " + c4585bM34714c);
        BNRoutePlaner.getInstance().m20503h(1);
        C6784b.m34169g0().m34207a(c4585bM34714c, true);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m34708a(GeoPoint geoPoint, int i10) {
        return m34709a(geoPoint, i10, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public void m34705a() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m34707a(int i10, int i11) {
        C4585b c4585bM34714c = m34714c();
        if (c4585bM34714c == null) {
            return false;
        }
        c4585bM34714c.f21874g = i10;
        c4585bM34714c.f21873f = i11;
        C6784b.m34169g0().m34225d0();
        BNRoutePlaner.getInstance().m20503h(1);
        C6784b.m34169g0().m34207a(c4585bM34714c, true);
        if (i10 == 0) {
            C6784b.m34169g0().m34229f().m37351b(C6784b.m34169g0().m34229f().m37348a());
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m34706a(int i10) {
        C4338e.m19198E().m19233a(true);
        return BNRoutePlaner.getInstance().m20362n(i10);
    }
}
