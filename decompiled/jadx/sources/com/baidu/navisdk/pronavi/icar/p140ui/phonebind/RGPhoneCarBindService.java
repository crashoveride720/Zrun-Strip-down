package com.baidu.navisdk.pronavi.icar.p140ui.phonebind;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.model.datastruct.C4884d;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.icar.p140ui.phonebind.data.C5672a;
import com.baidu.navisdk.pronavi.icar.p140ui.phonebind.model.C5673a;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGPhoneCarBindService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private C5673a f27378q;

    /* JADX INFO: renamed from: r */
    private int f27379r;

    /* JADX INFO: renamed from: s */
    private String f27380s;

    /* JADX INFO: renamed from: t */
    private C4884d f27381t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.phonebind.RGPhoneCarBindService$a */
    public static final class C5669a extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGPhoneCarBindService<C> f27382a;

        public C5669a(RGPhoneCarBindService<C> rGPhoneCarBindService) {
            this.f27382a = rGPhoneCarBindService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            String str = ((Func) this.f27382a).f22318g;
            str.getClass();
            return str;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public boolean mustOnMainThread() {
            return false;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            int i12 = C6929b0.f33537E;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27382a).f22318g + ':', "resultMsg = " + i10 + ", calcRouteType = " + i12 + ",refreshType =" + ((RGPhoneCarBindService) this.f27382a).f27379r + ", subType = " + i11 + ", extraData = " + bundle);
            }
            if (this.f27382a.m27651b(i10, i12)) {
                ((RGPhoneCarBindService) this.f27382a).f27378q.m27661b().postValue(new C5672a(i10, ((RGPhoneCarBindService) this.f27382a).f27379r, i12, ((RGPhoneCarBindService) this.f27382a).f27380s));
                return;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27382a).f22318g + ':', "don't send car bind data = " + i12);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGPhoneCarBindService(C c10) {
        super(c10);
        c10.getClass();
        this.f27378q = (C5673a) c10.m25951b(C5673a.class);
        this.f27379r = 3;
        this.f27380s = "";
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0088  */
    /* JADX INFO: renamed from: a */
    private final boolean m27648a(C4884d c4884d, C4884d c4884d2) {
        boolean z10;
        if (c4884d == null || c4884d2 == null) {
            this.f27379r = 1;
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g + ':', "isSameRoute: lastRouteData = " + c4884d2);
            enumC7268i.m38122e(this.f22318g + ':', "isSameRoute: curRouteData = " + c4884d);
        }
        if (C15526s.m79938b(c4884d.m22226g().getName(), "我的位置") && C15526s.m79938b(c4884d2.m22226g().getName(), "我的位置")) {
            z10 = true;
        } else {
            RoutePlanNode routePlanNodeM22226g = c4884d.m22226g();
            routePlanNodeM22226g.getClass();
            RoutePlanNode routePlanNodeM22226g2 = c4884d2.m22226g();
            routePlanNodeM22226g2.getClass();
            if (m27647a(routePlanNodeM22226g, routePlanNodeM22226g2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g + ':', "isSameRoute: isSameStartNode = " + z10);
        }
        if (!z10) {
            this.f27379r = 2;
            return false;
        }
        RoutePlanNode routePlanNodeM22220b = c4884d.m22220b();
        routePlanNodeM22220b.getClass();
        RoutePlanNode routePlanNodeM22220b2 = c4884d2.m22220b();
        routePlanNodeM22220b2.getClass();
        boolean zM27647a = m27647a(routePlanNodeM22220b, routePlanNodeM22220b2);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g + ':', "isSameRoute : isSameEndNode = " + zM27647a);
        }
        if (!zM27647a) {
            this.f27379r = 1;
            return false;
        }
        boolean z11 = c4884d.m22214a().size() == c4884d2.m22214a().size();
        if (!z11) {
            this.f27379r = 2;
            return false;
        }
        if (c4884d.m22214a().size() > 0) {
            int size = c4884d.m22214a().size();
            for (int i10 = 0; i10 < size; i10++) {
                RoutePlanNode routePlanNode = c4884d.m22214a().get(i10);
                routePlanNode.getClass();
                RoutePlanNode routePlanNode2 = c4884d2.m22214a().get(i10);
                routePlanNode2.getClass();
                if (!m27647a(routePlanNode, routePlanNode2)) {
                    this.f27379r = 2;
                    return false;
                }
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(this.f22318g + ':', "isSameRoute : isSameApproachNode = " + z11);
        }
        return z10 && zM27647a && z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final boolean m27651b(int i10, int i11) {
        if (i11 == 19 || i11 == 17 || i11 == 18) {
            return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4;
        }
        return false;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGPhoneCarBindService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5669a(this);
    }

    /* JADX INFO: renamed from: y */
    public final void m27655y() {
        C4884d c4884d = this.f27381t;
        if (c4884d != null) {
            c4884d.m22215a(2);
            m27645a(c4884d, 19);
        }
        m27656z();
    }

    /* JADX INFO: renamed from: z */
    public final void m27656z() {
        this.f27381t = null;
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() == 589825) {
            C4884d c4884d = (C4884d) c4323a.m19127a("cur_route_param");
            String strM19129a = c4323a.m19129a("paramA", "");
            String strM19129a2 = c4323a.m19129a("paramB", "");
            String[] strArr = (String[]) c4323a.m19128a("paramC", (Object) null);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g + ':', " execute : curRouteParam = " + c4884d + ", sessionId = " + strM19129a + ", mrsl = " + strM19129a2);
            }
            strM19129a.getClass();
            strM19129a2.getClass();
            m27646a(c4884d, strM19129a, strM19129a2, strArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private final void m27646a(C4884d c4884d, String str, String str2, String[] strArr) {
        if (c4884d == null) {
            return;
        }
        if (this.f27381t == null) {
            RGRoutePlanFunc rGRoutePlanFunc = (RGRoutePlanFunc) m21978c("RGRoutePlanFunc");
            this.f27381t = rGRoutePlanFunc != null ? rGRoutePlanFunc.m28225B() : null;
        }
        String name = c4884d.m22220b().getName();
        name.getClass();
        this.f27380s = name;
        c4884d.m22215a(56);
        if (c4884d.m22224e() == null) {
            c4884d.m22217a(new Bundle());
        }
        Bundle bundleM22224e = c4884d.m22224e();
        if (bundleM22224e != null) {
            bundleM22224e.putString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_MRSL, str2);
            if (strArr != null) {
                if (!(strArr.length == 0)) {
                    bundleM22224e.putStringArray("otherMrslList", strArr);
                }
            }
            bundleM22224e.putString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_SESSION_ID, str);
        }
        Bundle bundle = new Bundle();
        bundle.putString("source", "new_route_from_phone");
        C6823s.m34780f0().m34869b(144, bundle);
        if (m27648a(c4884d, this.f27381t)) {
            this.f27379r = 3;
            m27645a(c4884d, 18);
        } else {
            m27645a(c4884d, 17);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m27645a(C4884d c4884d, int i10) {
        BNRoutePlaner.getInstance().m20503h(0);
        C6929b0.f33537E = i10;
        int i11 = this.f27379r != 1 ? -1 : 0;
        RGRoutePlanFunc rGRoutePlanFunc = (RGRoutePlanFunc) m21978c("RGRoutePlanFunc");
        if (rGRoutePlanFunc != null) {
            rGRoutePlanFunc.m28237a(c4884d, i11);
        }
    }

    /* JADX INFO: renamed from: a */
    private final boolean m27647a(RoutePlanNode routePlanNode, RoutePlanNode routePlanNode2) {
        if (!TextUtils.isEmpty(routePlanNode.getUID()) && !TextUtils.isEmpty(routePlanNode2.getUID()) && TextUtils.equals(routePlanNode.getUID(), routePlanNode2.getUID())) {
            return true;
        }
        GeoPoint geoPoint = routePlanNode.getGeoPoint();
        if (geoPoint == null) {
            geoPoint = new GeoPoint();
        }
        GeoPoint geoPoint2 = routePlanNode2.getGeoPoint();
        if (geoPoint2 == null) {
            geoPoint2 = new GeoPoint();
        }
        boolean z10 = (geoPoint.isValid() || geoPoint2.isValid()) ? false : true;
        boolean zEquals = TextUtils.equals(routePlanNode.getName(), routePlanNode2.getName());
        if (!zEquals) {
            return false;
        }
        if (!z10 && !geoPoint2.approximate(geoPoint)) {
            return false;
        }
        long jM27643a = z10 ? 0L : m27643a(geoPoint, geoPoint2);
        if (zEquals) {
            jM27643a = Long.MIN_VALUE;
        } else if (z10) {
            jM27643a = Long.MAX_VALUE;
        }
        return jM27643a <= Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: a */
    private final long m27643a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        long longitudeE6 = geoPoint.getLongitudeE6() - geoPoint2.getLongitudeE6();
        long latitudeE6 = geoPoint.getLatitudeE6() - geoPoint2.getLatitudeE6();
        return (longitudeE6 * longitudeE6) + (latitudeE6 * latitudeE6);
    }
}
