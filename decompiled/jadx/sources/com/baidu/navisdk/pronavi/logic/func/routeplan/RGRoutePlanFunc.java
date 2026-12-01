package com.baidu.navisdk.pronavi.logic.func.routeplan;

import android.os.Bundle;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4585b;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m;
import com.baidu.navisdk.model.datastruct.C4884d;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.AbstractC4922a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicFunc;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGRoutePlanFunc<C extends C5758a> extends RGBaseLogicFunc<C> {

    /* JADX INFO: renamed from: k */
    private final Object f27772k;

    /* JADX INFO: renamed from: l */
    private final ArrayList<InterfaceC5785a> f27773l;

    /* JADX INFO: renamed from: m */
    private RoutePlanNode f27774m;

    /* JADX INFO: renamed from: n */
    private RoutePlanNode f27775n;

    /* JADX INFO: renamed from: o */
    private int f27776o;

    /* JADX INFO: renamed from: p */
    private String f27777p;

    /* JADX INFO: renamed from: q */
    private String f27778q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC20227i f27779r;

    /* JADX INFO: renamed from: s */
    private RoutePlanNode f27780s;

    /* JADX INFO: renamed from: t */
    private C4884d f27781t;

    /* JADX INFO: renamed from: u */
    private C4884d f27782u;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc$a */
    public interface InterfaceC5783a {
        /* JADX INFO: renamed from: a */
        void mo28262a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc$b */
    public static final class C5784b extends AbstractC15528u implements InterfaceC16556a<ArrayList<InterfaceC5783a>> {

        /* JADX INFO: renamed from: a */
        public static final C5784b f27783a = new C5784b();

        public C5784b() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final ArrayList<InterfaceC5783a> invoke() {
            return new ArrayList<>(4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGRoutePlanFunc(C c10) {
        super(c10);
        c10.getClass();
        this.f27772k = new Object();
        this.f27773l = new ArrayList<>();
        this.f27779r = C20228j.m95603a(C5784b.f27783a);
    }

    /* JADX INFO: renamed from: D */
    private final ArrayList<InterfaceC5783a> m28216D() {
        return (ArrayList) this.f27779r.getValue();
    }

    /* JADX INFO: renamed from: A */
    public final C4884d m28224A() {
        C4884d c4884d = this.f27782u;
        if (c4884d != null) {
            return c4884d.m99642clone();
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final C4884d m28225B() {
        synchronized (this.f27772k) {
            try {
                if (this.f27781t == null) {
                    C4884d c4884d = new C4884d();
                    AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
                    if (abstractC4922aM22466a == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
                    }
                    C4927f c4927f = (C4927f) abstractC4922aM22466a;
                    GeoPoint geoPointM38716b = C7366h.m38716b();
                    if (geoPointM38716b == null || !geoPointM38716b.isValid()) {
                        if (C4820j.m21710e()) {
                            return null;
                        }
                        c4884d.m22221b(c4927f.m22523o());
                    }
                    if (c4884d.m22226g() == null) {
                        c4884d.m22221b(new RoutePlanNode(geoPointM38716b, 3, "我的位置", null));
                    }
                    c4884d.m22226g().setNodeType(3);
                    ArrayList<RoutePlanNode> arrayList = new ArrayList<>();
                    arrayList.addAll(EnumC5120b.INSTANCE.m23671b());
                    c4884d.m22219a(arrayList);
                    c4884d.m22218a(c4927f.m22508g());
                    this.f27781t = c4884d;
                }
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "getSearchParam --> searchParam before sync searchParam =  " + this.f27781t);
                }
                ArrayList<Bundle> arrayList2 = new ArrayList<>();
                ArrayList<RoutePlanNode> arrayList3 = new ArrayList<>();
                BNRoutePlaner.getInstance().m20353b(arrayList2);
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38106a(this.f22318g, "getSearchParam", "engineNodeList-1", arrayList2);
                }
                if (arrayList2.size() >= 2) {
                    int size = arrayList2.size();
                    for (int i10 = 1; i10 < size; i10++) {
                        if (i10 == arrayList2.size() - 1) {
                            C4884d c4884d2 = this.f27781t;
                            if (c4884d2 != null) {
                                Bundle bundle = arrayList2.get(i10);
                                bundle.getClass();
                                Bundle bundle2 = bundle;
                                C4884d c4884d3 = this.f27781t;
                                c4884d2.m22218a(m28219a(bundle2, c4884d3 != null ? c4884d3.m22222c() : null, false, true));
                            }
                        } else {
                            Bundle bundle3 = arrayList2.get(i10);
                            bundle3.getClass();
                            Bundle bundle4 = bundle3;
                            C4884d c4884d4 = this.f27781t;
                            RoutePlanNode routePlanNodeM28219a = m28219a(bundle4, c4884d4 != null ? c4884d4.m22222c() : null, false, false);
                            if (routePlanNodeM28219a != null) {
                                arrayList3.add(routePlanNodeM28219a);
                            }
                        }
                    }
                }
                C4884d c4884d5 = this.f27781t;
                if (c4884d5 != null) {
                    c4884d5.m22219a(arrayList3);
                }
                C4884d c4884d6 = this.f27781t;
                if (c4884d6 != null) {
                    c4884d6.m22215a(2);
                }
                C4884d c4884d7 = this.f27781t;
                if (c4884d7 != null) {
                    c4884d7.m22217a(new Bundle());
                }
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(this.f22318g, "getSearchParam --> searchParam after sync engineNodeList " + this.f27781t);
                }
                C4884d c4884d8 = this.f27781t;
                return c4884d8 != null ? c4884d8.m99642clone() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final boolean m28226C() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshRoute");
        }
        return m28253c(2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28237a(C4884d c4884d, int i10) {
        C4884d c4884dM28224A;
        c4884d.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "searchRoute --> destChangeType = " + i10);
            enumC7268i.m38122e(this.f22318g, "searchRoute --> param = " + c4884d);
            enumC7268i.m38125f("pro nav searchRoute");
        }
        if (C4820j.m21710e()) {
            int iM37601i = C7050b.m37601i();
            ArrayList<RoutePlanNode> arrayListM22214a = c4884d.m22214a();
            if ((arrayListM22214a != null ? arrayListM22214a.size() : 0) > iM37601i) {
                TipTool.onCreateToastDialog(m21129l().mo20774a(), "途经点最多可添加" + iM37601i + (char) 20010);
                return false;
            }
        } else {
            ArrayList<RoutePlanNode> arrayListM22214a2 = c4884d.m22214a();
            if ((arrayListM22214a2 != null ? arrayListM22214a2.size() : 0) >= BNSettingManager.getViaPointCount()) {
                if (EnumC7268i.f34756h0) {
                    EnumC7268i.OPEN_SDK.m38126f(this.f22318g, "searchRoute --> " + BNSettingManager.getViaPointCount());
                }
                TipTool.onCreateToastDialog(m21129l().mo20774a(), "途经点添加超过最大限制");
                return false;
            }
        }
        m28227a(m28225B());
        m28249b(c4884d);
        if (i10 != -1 && (c4884dM28224A = m28224A()) != null) {
            this.f27776o = i10;
            this.f27778q = BNRoutePlaner.getInstance().m20377x();
            this.f27777p = null;
            if (i10 == 1) {
                this.f27774m = c4884dM28224A.m22220b();
            } else if (i10 != 2) {
                C6784b.m34169g0().m34240q().m24967a((RoutePlanNode) null);
                C6784b.m34169g0().m34240q().m24970b(null);
                this.f27775n = c4884d.m22220b();
            } else {
                this.f27774m = c4884dM28224A.m22220b();
                Bundle bundleM22224e = c4884d.m22224e();
                if (bundleM22224e != null) {
                    this.f27777p = bundleM22224e.getString("park_uid", null);
                }
            }
            this.f27780s = c4884d.m22220b();
            if (c4884d.m22224e() == null) {
                c4884d.m22217a(new Bundle());
            }
            c4884d.m22224e().putInt("dest_change_type", i10);
            Iterator<T> it = m28216D().iterator();
            while (it.hasNext()) {
                ((InterfaceC5783a) it.next()).mo28262a();
            }
        }
        AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
        if (abstractC4922aM22466a == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
            return false;
        }
        C4927f c4927f = (C4927f) abstractC4922aM22466a;
        RoutePlanNode routePlanNodeM22220b = c4884d.m22220b();
        C4884d c4884dM28224A2 = m28224A();
        RoutePlanNode routePlanNodeM22220b2 = c4884dM28224A2 != null ? c4884dM28224A2.m22220b() : null;
        if (routePlanNodeM22220b2 != null && routePlanNodeM22220b != null && (!C15526s.m79938b(routePlanNodeM22220b2.getUID(), routePlanNodeM22220b.getUID()) || routePlanNodeM22220b2.getLatitudeE6() != routePlanNodeM22220b.getLatitudeE6() || routePlanNodeM22220b2.getLongitudeE6() != routePlanNodeM22220b.getLongitudeE6() || !C15526s.m79938b(routePlanNodeM22220b2.mName, routePlanNodeM22220b.mName))) {
            c4927f.m22486a((String) null);
        }
        C4585b c4585b = new C4585b();
        c4585b.f21868a = c4884d.m22226g();
        c4585b.f21869b = c4884d.m22220b();
        c4585b.f21870c = c4884d.m22214a();
        c4585b.f21871d = c4884d.m22225f();
        c4585b.f21872e = c4884d.m22227h();
        c4585b.f21873f = c4884d.m22223d();
        c4585b.f21876i = m28222b(c4884d.m22224e());
        c4585b.f21874g = 0;
        c4585b.f21875h = m28217a(c4884d.m22224e());
        c4585b.f21883p = null;
        Bundle bundle = new Bundle();
        Bundle bundleM22224e2 = c4884d.m22224e();
        if (bundleM22224e2 != null) {
            bundle.putAll(bundleM22224e2);
        }
        bundle.putBoolean("force_clear_last_route_plan_node", false);
        bundle.putInt(BNaviCommonParams.RoutePlanKey.VEHICLE_TYPE, C5369b.m25766i().mo21370c());
        bundle.putInt("calc_route_sub_vehicle_type", C5369b.m25766i().mo21367a());
        bundle.putBoolean("calc_route_in_navi", true);
        String strM22514i = c4927f.m22514i();
        if (strM22514i != null) {
            bundle.putString("permit_info_id", strM22514i);
        }
        c4585b.f21885r = bundle;
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        InterfaceC4728m interfaceC4728mM37256l = c7008cM34236m != null ? c7008cM34236m.m37256l() : null;
        if (interfaceC4728mM37256l != null) {
            interfaceC4728mM37256l.mo21331a(c4585b.f21885r, c4585b.f21873f);
        }
        c4585b.f21873f = interfaceC4728mM37256l != null ? interfaceC4728mM37256l.mo21330a(c4585b.f21873f) : 2;
        synchronized (this.f27773l) {
            Iterator<InterfaceC5785a> it2 = this.f27773l.iterator();
            while (it2.hasNext()) {
                if (it2.next().mo28263a(c4585b)) {
                    return false;
                }
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
            return BNRoutePlaner.getInstance().m20485a(c4585b, true);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m28252b(RoutePlanNode routePlanNode) {
        routePlanNode.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "deleteViaNode --> viaNode = " + routePlanNode);
        }
        return m28231a(routePlanNode, 2);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m28253c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshRoute --> entry = " + i10);
        }
        C4884d c4884dM28225B = m28225B();
        if (c4884dM28225B == null) {
            return false;
        }
        c4884dM28225B.m22215a(i10);
        C6784b.m34169g0().m34225d0();
        BNRoutePlaner.getInstance().m20503h(1);
        m28221a(this, c4884dM28225B, 0, 2, (Object) null);
        C6784b.m34169g0().m34229f().m37351b(C6784b.m34169g0().m34229f().m37348a());
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m28254d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshRouteWhenFail --> isIndoorPark = " + z10);
        }
        C4884d c4884dM28225B = m28225B();
        if (c4884dM28225B == null) {
            return false;
        }
        if (z10) {
            c4884dM28225B.m22215a(57);
            c4884dM28225B.m22224e().putInt("net_mode", 1);
        }
        C6784b.m34169g0().m34225d0();
        BNRoutePlaner.getInstance().m20503h(1);
        m28221a(this, c4884dM28225B, 0, 2, (Object) null);
        return true;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGRoutePlanFunc";
    }

    /* JADX INFO: renamed from: t */
    public final boolean m28255t() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "deleteAllViaNode");
        }
        C4884d c4884dM28225B = m28225B();
        if (c4884dM28225B == null) {
            return false;
        }
        c4884dM28225B.m22219a(new ArrayList<>());
        BNRoutePlaner.getInstance().m20503h(3);
        return m28221a(this, c4884dM28225B, 0, 2, (Object) null);
    }

    /* JADX INFO: renamed from: u */
    public final RoutePlanNode m28256u() {
        return this.f27780s;
    }

    /* JADX INFO: renamed from: v */
    public final RoutePlanNode m28257v() {
        return this.f27775n;
    }

    /* JADX INFO: renamed from: w */
    public final String m28258w() {
        return this.f27777p;
    }

    /* JADX INFO: renamed from: x */
    public final RoutePlanNode m28259x() {
        return this.f27774m;
    }

    /* JADX INFO: renamed from: y */
    public final String m28260y() {
        return this.f27778q;
    }

    /* JADX INFO: renamed from: z */
    public final int m28261z() {
        return this.f27776o;
    }

    /* JADX INFO: renamed from: b */
    private final int m28222b(Bundle bundle) {
        if (bundle == null || !bundle.containsKey("net_mode")) {
            return -1;
        }
        return bundle.getInt("net_mode", -1);
    }

    /* JADX INFO: renamed from: b */
    public final void m28249b(C4884d c4884d) {
        C4884d c4884dM99642clone;
        synchronized (this.f27772k) {
            if (c4884d != null) {
                try {
                    c4884dM99642clone = c4884d.m99642clone();
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                c4884dM99642clone = null;
            }
            this.f27781t = c4884dM99642clone;
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m28251b(InterfaceC5785a interfaceC5785a) {
        interfaceC5785a.getClass();
        synchronized (this.f27773l) {
            this.f27773l.remove(interfaceC5785a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m28250b(InterfaceC5783a interfaceC5783a) {
        if (interfaceC5783a != null) {
            m28216D().remove(interfaceC5783a);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m28223c(RoutePlanNode routePlanNode) {
        if (routePlanNode != null) {
            if (C15526s.m79938b(routePlanNode.getName(), "我的位置")) {
                routePlanNode.setFrom(3);
                routePlanNode.setNodeType(3);
                return;
            }
            GeoPoint geoPoint = routePlanNode.getGeoPoint();
            if (geoPoint != null && geoPoint.isValid()) {
                routePlanNode.setFrom(1);
                routePlanNode.setNodeType(1);
            } else {
                routePlanNode.setFrom(2);
                routePlanNode.setNodeType(2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final RoutePlanNode m28219a(Bundle bundle, ArrayList<RoutePlanNode> arrayList, boolean z10, boolean z11) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        boolean z12 = bundle.getBoolean("isPassed", false);
        if (!z10 && !z11 && z12) {
            return null;
        }
        String string = bundle.getString("keyword", "");
        String string2 = bundle.getString("roadNodeName", "");
        if (z10) {
            string = "我的位置";
        } else {
            if (string.length() == 0) {
                string = string2;
            }
            if (string.length() == 0) {
                string = "地图上的点";
            }
        }
        GeoPoint geoPoint = new GeoPoint();
        double d10 = bundle.getDouble("x", 0.0d);
        double d11 = ComplexPt.TEN_THOUSAND;
        geoPoint.setLongitudeE6((int) (d10 * d11));
        geoPoint.setLatitudeE6((int) (bundle.getDouble("y", 0.0d) * d11));
        String string3 = bundle.getString("uid", "");
        int districtID = bundle.getInt("cityId", -1);
        String string4 = bundle.getString("floor", "");
        String string5 = bundle.getString("cityName", "");
        int parkType = bundle.getInt("nodeParkType", 0);
        int iconType = bundle.getInt("iconType", 0);
        RoutePlanNode routePlanNodeM28220a = m28220a(string, string3, geoPoint, arrayList);
        if (routePlanNodeM28220a != null) {
            if (C15526s.m79938b(string, "我的位置")) {
                if (routePlanNodeM28220a.getGeoPoint().isValid()) {
                    geoPoint = routePlanNodeM28220a.getGeoPoint();
                }
                routePlanNodeM28220a.setGeoPoint(geoPoint);
                if (districtID == -1) {
                    districtID = 0;
                }
                routePlanNodeM28220a.setDistrictID(districtID);
                routePlanNodeM28220a.setFrom(3);
                routePlanNodeM28220a.setNodeType(3);
                routePlanNodeM28220a.isUserPokingPoint = false;
                return routePlanNodeM28220a;
            }
            routePlanNodeM28220a.setUID(string3.length() == 0 ? routePlanNodeM28220a.getUID() : string3);
            routePlanNodeM28220a.setGeoPoint(geoPoint);
            if (districtID <= 0) {
                districtID = routePlanNodeM28220a.getDistrictID() > 0 ? routePlanNodeM28220a.getDistrictID() : 0;
            }
            routePlanNodeM28220a.setDistrictID(districtID);
            if (string4.length() == 0) {
                string4 = routePlanNodeM28220a.getFloorId();
            }
            routePlanNodeM28220a.setFloorId(string4);
            if (string5.length() == 0) {
                string5 = routePlanNodeM28220a.getCityName();
            }
            routePlanNodeM28220a.setCityName(string5);
            if (parkType <= 0) {
                parkType = routePlanNodeM28220a.getParkType() > 0 ? routePlanNodeM28220a.getParkType() : 0;
            }
            routePlanNodeM28220a.setParkType(parkType);
            if (iconType <= 0) {
                iconType = routePlanNodeM28220a.getIconType() > 0 ? routePlanNodeM28220a.getIconType() : 0;
            }
            routePlanNodeM28220a.setIconType(iconType);
            if (routePlanNodeM28220a.getGeoPoint().isValid()) {
                routePlanNodeM28220a.setFrom(1);
                routePlanNodeM28220a.setNodeType(1);
                routePlanNodeM28220a.isUserPokingPoint = string3.length() == 0;
                return routePlanNodeM28220a;
            }
            routePlanNodeM28220a.setFrom(2);
            routePlanNodeM28220a.setNodeType(2);
            return routePlanNodeM28220a;
        }
        RoutePlanNode routePlanNode = new RoutePlanNode();
        if (C15526s.m79938b(string, "我的位置")) {
            routePlanNode.setName(string);
            routePlanNode.setGeoPoint(geoPoint);
            if (districtID == -1) {
                districtID = 0;
            }
            routePlanNode.setDistrictID(districtID);
            routePlanNode.setFrom(3);
            routePlanNode.setNodeType(3);
            routePlanNode.isUserPokingPoint = false;
            return routePlanNode;
        }
        if (string.length() == 0) {
            string = routePlanNode.getName();
        }
        routePlanNode.setName(string);
        routePlanNode.setUID(string3.length() == 0 ? routePlanNode.getUID() : string3);
        routePlanNode.setGeoPoint(geoPoint);
        if (districtID <= 0) {
            districtID = routePlanNode.getDistrictID() > 0 ? routePlanNode.getDistrictID() : 0;
        }
        routePlanNode.setDistrictID(districtID);
        if (string4.length() == 0) {
            string4 = routePlanNode.getFloorId();
        }
        routePlanNode.setFloorId(string4);
        if (string5.length() == 0) {
            string5 = routePlanNode.getCityName();
        }
        routePlanNode.setCityName(string5);
        if (parkType <= 0) {
            parkType = routePlanNode.getParkType() > 0 ? routePlanNode.getParkType() : 0;
        }
        routePlanNode.setParkType(parkType);
        if (iconType <= 0) {
            iconType = routePlanNode.getIconType() > 0 ? routePlanNode.getIconType() : 0;
        }
        routePlanNode.setIconType(iconType);
        if (routePlanNode.getGeoPoint().isValid()) {
            routePlanNode.setFrom(1);
            routePlanNode.setNodeType(1);
            routePlanNode.isUserPokingPoint = string3.length() == 0;
            return routePlanNode;
        }
        routePlanNode.setFrom(2);
        routePlanNode.setNodeType(2);
        return routePlanNode;
    }

    /* JADX INFO: renamed from: a */
    private final RoutePlanNode m28220a(String str, String str2, GeoPoint geoPoint, ArrayList<RoutePlanNode> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<RoutePlanNode> it = arrayList.iterator();
        long j10 = Long.MAX_VALUE;
        while (true) {
            boolean z10 = false;
            if (it.hasNext()) {
                RoutePlanNode next = it.next();
                if (str2 != null && str2.length() != 0 && C15526s.m79938b(str2, next.getUID())) {
                    return next;
                }
                GeoPoint geoPoint2 = next.getGeoPoint();
                if (geoPoint2 == null) {
                    geoPoint2 = new GeoPoint();
                }
                GeoPoint geoPoint3 = geoPoint == null ? new GeoPoint() : geoPoint;
                boolean z11 = (geoPoint2.isValid() || geoPoint3.isValid()) ? false : true;
                if (str != null && str.length() != 0 && C15526s.m79938b(str, next.getName())) {
                    z10 = true;
                }
                if (z11 || geoPoint3.approximate(geoPoint2)) {
                    long jM28218a = z11 ? 0L : m28218a(geoPoint2, geoPoint3);
                    if (z10) {
                        jM28218a = Long.MIN_VALUE;
                    } else if (z11) {
                        jM28218a = Long.MAX_VALUE;
                    }
                    if (jM28218a < j10) {
                        arrayList2.clear();
                        arrayList2.add(next);
                        j10 = jM28218a;
                    } else if (jM28218a == j10) {
                        arrayList2.add(next);
                    }
                }
            } else {
                if (arrayList2.isEmpty()) {
                    return null;
                }
                return (RoutePlanNode) arrayList2.get(0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final long m28218a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        long longitudeE6 = geoPoint.getLongitudeE6() - geoPoint2.getLongitudeE6();
        long latitudeE6 = geoPoint.getLatitudeE6() - geoPoint2.getLatitudeE6();
        return (longitudeE6 * longitudeE6) + (latitudeE6 * latitudeE6);
    }

    /* JADX INFO: renamed from: a */
    private final int m28217a(Bundle bundle) {
        if (bundle == null || !bundle.containsKey("rp_intent")) {
            return -1;
        }
        return bundle.getInt("rp_intent", -1);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28247a(ArrayList<RoutePlanNode> arrayList) {
        arrayList.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addViaNode --> viaNodeList = " + arrayList);
        }
        Iterator<RoutePlanNode> it = arrayList.iterator();
        while (it.hasNext()) {
            m28223c(it.next());
        }
        C4884d c4884dM28225B = m28225B();
        if (c4884dM28225B == null) {
            return false;
        }
        ArrayList<RoutePlanNode> arrayListM22214a = c4884dM28225B.m22214a();
        if (arrayListM22214a == null) {
            arrayListM22214a = new ArrayList<>();
        }
        arrayListM22214a.addAll(0, arrayList);
        c4884dM28225B.m22219a(arrayListM22214a);
        BNRoutePlaner.getInstance().m20503h(1);
        return m28221a(this, c4884dM28225B, 0, 2, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28240a(GeoPoint geoPoint, String str, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addViaNode --> name = " + str + ", uid = " + str2 + ", geoPoint = " + geoPoint);
        }
        return m28238a(geoPoint, str, -1, str2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28241a(GeoPoint geoPoint, String str, String str2, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addViaNode --> name = " + str + ", uid = " + str2 + ", geoPoint = " + geoPoint + ", iconType = " + i10);
        }
        return m28239a(geoPoint, str, -1, str2, i10, 1, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28243a(GeoPoint geoPoint, String str, String str2, int i10, Bundle bundle) {
        Bundle bundle2;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str3 = this.f22318g;
            StringBuilder sb2 = new StringBuilder("addViaNode --> name = ");
            sb2.append(str);
            sb2.append(", uid = ");
            sb2.append(str2);
            sb2.append(", geoPoint = ");
            sb2.append(geoPoint);
            sb2.append(", iconType = ");
            sb2.append(i10);
            sb2.append(", bundle = ");
            bundle2 = bundle;
            sb2.append(bundle2);
            enumC7268i.m38122e(str3, sb2.toString());
        } else {
            bundle2 = bundle;
        }
        return m28239a(geoPoint, str, -1, str2, i10, 1, 1, bundle2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28242a(GeoPoint geoPoint, String str, String str2, int i10, int i11, int i12) {
        int i13;
        int i14;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str3 = this.f22318g;
            StringBuilder sb2 = new StringBuilder("addViaNode --> name = ");
            sb2.append(str);
            sb2.append(", uid = ");
            sb2.append(str2);
            sb2.append(", geoPoint = ");
            sb2.append(geoPoint);
            sb2.append(", iconType = ");
            sb2.append(i10);
            sb2.append(", nodeType = ");
            i13 = i11;
            sb2.append(i13);
            sb2.append(", from = ");
            i14 = i12;
            sb2.append(i14);
            enumC7268i.m38122e(str3, sb2.toString());
        } else {
            i13 = i11;
            i14 = i12;
        }
        return m28239a(geoPoint, str, -1, str2, i10, i13, i14, null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28238a(GeoPoint geoPoint, String str, int i10, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addViaNode --> name = " + str + ", uid = " + str2 + ", geoPoint = " + geoPoint + ", entry = " + i10);
        }
        return m28239a(geoPoint, str, i10, str2, 0, 1, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28239a(GeoPoint geoPoint, String str, int i10, String str2, int i11, int i12, int i13, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addViaNode --> name = " + str + ", uid = " + str2 + ", geoPoint = " + geoPoint + ", iconType = " + i11 + ", nodeType = " + i12 + ", from = " + i13 + ", entry = " + i10 + ", bundle = " + bundle);
        }
        C4884d c4884dM28225B = m28225B();
        if (c4884dM28225B == null) {
            return false;
        }
        RoutePlanNode routePlanNode = new RoutePlanNode(geoPoint, i13, str, null);
        routePlanNode.setNodeType(i12);
        routePlanNode.setIconType(i11);
        routePlanNode.setUID(str2);
        c4884dM28225B.m22216a(0, routePlanNode);
        if (i10 > 0) {
            c4884dM28225B.m22215a(i10);
        }
        c4884dM28225B.m22217a(bundle);
        BNRoutePlaner.getInstance().m20503h(1);
        return m28221a(this, c4884dM28225B, 0, 2, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28248a(List<String> list) {
        C4884d c4884dM28225B;
        ArrayList<RoutePlanNode> arrayListM22214a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "deleteViaNodeByIndex --> nodeList = " + list);
        }
        if (list == null || (c4884dM28225B = m28225B()) == null || (arrayListM22214a = c4884dM28225B.m22214a()) == null) {
            return false;
        }
        if (list.size() == arrayListM22214a.size()) {
            arrayListM22214a.clear();
        } else {
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i10 = size - 1;
                    String str = list.get(size);
                    int i11 = (str != null ? Integer.parseInt(str) : 0) - 1;
                    if (i11 >= 0 && i11 < arrayListM22214a.size()) {
                        arrayListM22214a.remove(i11);
                    }
                    if (i10 < 0) {
                        break;
                    }
                    size = i10;
                }
            }
        }
        BNRoutePlaner.getInstance().m20503h(3);
        return m28221a(this, c4884dM28225B, 0, 2, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28231a(RoutePlanNode routePlanNode, int i10) {
        RoutePlanNode routePlanNodeM28220a;
        ArrayList<RoutePlanNode> arrayListM22214a;
        routePlanNode.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "deleteViaNode --> viaNode = " + routePlanNode + ", entry = " + i10);
        }
        C4884d c4884dM28225B = m28225B();
        if (c4884dM28225B == null || (routePlanNodeM28220a = m28220a(routePlanNode.getName(), routePlanNode.getUID(), routePlanNode.getGeoPoint(), c4884dM28225B.m22214a())) == null || (arrayListM22214a = c4884dM28225B.m22214a()) == null || !arrayListM22214a.remove(routePlanNodeM28220a)) {
            return false;
        }
        if (i10 > 0) {
            c4884dM28225B.m22215a(i10);
        }
        BNRoutePlaner.getInstance().m20503h(3);
        return m28221a(this, c4884dM28225B, 0, 2, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28236a(RoutePlanNode routePlanNode, RoutePlanNode routePlanNode2, int i10) {
        routePlanNode.getClass();
        routePlanNode2.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "modifyViaNode --> oldVia = " + routePlanNode + ", newVia = " + routePlanNode2 + ", entry = " + i10);
        }
        m28223c(routePlanNode2);
        C4884d c4884dM28225B = m28225B();
        if (c4884dM28225B != null) {
            if (i10 > 0) {
                c4884dM28225B.m22215a(i10);
            }
            ArrayList<RoutePlanNode> arrayListM22214a = c4884dM28225B.m22214a();
            if (arrayListM22214a != null) {
                int iIndexOf = arrayListM22214a.indexOf(routePlanNode);
                if (iIndexOf >= 0) {
                    arrayListM22214a.add(iIndexOf, routePlanNode2);
                    arrayListM22214a.remove(routePlanNode);
                }
                BNRoutePlaner.getInstance().m20503h(2);
                return m28221a(this, c4884dM28225B, 0, 2, (Object) null);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28244a(String str, GeoPoint geoPoint, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeDestNode --> name = " + str + ", uid = " + str2 + ", point = " + geoPoint);
        }
        return m28245a(str, geoPoint, str2, 2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28246a(String str, GeoPoint geoPoint, String str2, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeDestNode --> name = " + str + ", uid = " + str2 + ", point = " + geoPoint + ", isDeleteViaNodes = " + z10);
        }
        RoutePlanNode routePlanNode = new RoutePlanNode();
        routePlanNode.setName(str);
        routePlanNode.setGeoPoint(geoPoint);
        routePlanNode.setUID(str2);
        return m28234a(routePlanNode, 2, -1, 0, z10, (Bundle) null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28245a(String str, GeoPoint geoPoint, String str2, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeDestNode --> name = " + str + ", uid = " + str2 + ", point = " + geoPoint + ", entry = " + i10);
        }
        RoutePlanNode routePlanNode = new RoutePlanNode();
        routePlanNode.setName(str);
        routePlanNode.setGeoPoint(geoPoint);
        routePlanNode.setUID(str2);
        return m28232a(routePlanNode, i10, -1);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28230a(RoutePlanNode routePlanNode) {
        routePlanNode.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeDestNode --> destNode = " + routePlanNode);
        }
        return m28232a(routePlanNode, 2, -1);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28235a(RoutePlanNode routePlanNode, int i10, Bundle bundle) {
        routePlanNode.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeDestNode --> destNode = " + routePlanNode + ", destChangeType = " + i10 + ", extraData = " + bundle);
        }
        return m28234a(routePlanNode, 2, -1, i10, false, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28232a(RoutePlanNode routePlanNode, int i10, int i11) {
        routePlanNode.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeDestNode --> destNode = " + routePlanNode + ", entry = " + i10 + ", networkMode = " + i11);
        }
        return m28233a(routePlanNode, i10, i11, 0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28233a(RoutePlanNode routePlanNode, int i10, int i11, int i12) {
        routePlanNode.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeDestNode --> destNode = " + routePlanNode + ", entry = " + i10 + ", networkMode = " + i11 + ", destChangeType = " + i12);
        }
        return m28234a(routePlanNode, i10, i11, i12, false, (Bundle) null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28234a(RoutePlanNode routePlanNode, int i10, int i11, int i12, boolean z10, Bundle bundle) {
        routePlanNode.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeDestNode --> destNode = " + routePlanNode + ", entry = " + i10 + ", networkMode = " + i11 + ", destChangeType = " + i12 + ", isDeleteViaNodes = " + z10 + ", extraData = " + bundle);
        }
        m28223c(routePlanNode);
        C4884d c4884dM28225B = m28225B();
        if (c4884dM28225B == null) {
            return false;
        }
        if (i10 > 0) {
            c4884dM28225B.m22215a(i10);
        }
        if (z10) {
            c4884dM28225B.m22219a(new ArrayList<>());
        }
        c4884dM28225B.m22218a(routePlanNode);
        if (bundle == null) {
            bundle = new Bundle();
        }
        c4884dM28225B.m22217a(bundle);
        c4884dM28225B.m22224e().putBoolean("force_clear_last_route_plan_node", false);
        if (i11 != -1) {
            c4884dM28225B.m22224e().putInt("net_mode", i11);
        }
        BNRoutePlaner.getInstance().f21838w = c4884dM28225B.m22220b();
        BNSettingManager.setEndNode(c4884dM28225B.m22220b());
        LogUtil.m37974e(this.f22318g, "setEndNodeToCalcRoute endNode " + BNRoutePlaner.getInstance().f21838w);
        if (BNRoutePlaner.getInstance().m20371s() != 4) {
            BNRoutePlaner.getInstance().m20366p(1);
            BNRoutePlaner.getInstance().m20503h(0);
        } else {
            BNRoutePlaner.getInstance().m20366p(4);
            BNRoutePlaner.getInstance().m20503h(2);
        }
        return m28237a(c4884dM28225B, i12);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m28221a(RGRoutePlanFunc rGRoutePlanFunc, C4884d c4884d, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        return rGRoutePlanFunc.m28237a(c4884d, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m28227a(C4884d c4884d) {
        this.f27782u = c4884d != null ? c4884d.m99642clone() : null;
    }

    /* JADX INFO: renamed from: a */
    public final void m28229a(InterfaceC5785a interfaceC5785a) {
        interfaceC5785a.getClass();
        synchronized (this.f27773l) {
            try {
                if (!this.f27773l.contains(interfaceC5785a)) {
                    this.f27773l.add(interfaceC5785a);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28228a(InterfaceC5783a interfaceC5783a) {
        if (interfaceC5783a == null || m28216D().contains(interfaceC5783a)) {
            return;
        }
        m28216D().add(interfaceC5783a);
    }
}
