package com.baidu.navisdk.p159ui.routeguide.control;

import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.routeguide.utils.C7049a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.C5568o;
import com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5884a;
import com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5885b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.q */
/* JADX INFO: loaded from: classes3.dex */
public class C6821q {

    /* JADX INFO: renamed from: a */
    private boolean f32352a;

    /* JADX INFO: renamed from: b */
    private final Bundle f32353b;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.q$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C6821q f32354a = new C6821q();
    }

    private C6821q() {
        this.f32352a = true;
        this.f32353b = new Bundle();
    }

    /* JADX INFO: renamed from: c */
    public static C6821q m34723c() {
        return b.f32354a;
    }

    /* JADX INFO: renamed from: d */
    private int m34724d() {
        return C6828x.m34987a().m35362x();
    }

    /* JADX INFO: renamed from: a */
    public void m34728a(ArrayList<GeoPoint> arrayList, Rect rect, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMapController", "updateMapView searchPois size :" + arrayList.size());
        }
        int size = arrayList.size();
        int longitudeE6 = Integer.MAX_VALUE;
        int longitudeE7 = 0;
        int latitudeE6 = 0;
        int latitudeE7 = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            GeoPoint geoPoint = arrayList.get(i10);
            if (geoPoint != null) {
                if (longitudeE6 > geoPoint.getLongitudeE6()) {
                    longitudeE6 = geoPoint.getLongitudeE6();
                }
                if (longitudeE7 < geoPoint.getLongitudeE6()) {
                    longitudeE7 = geoPoint.getLongitudeE6();
                }
                if (latitudeE6 < geoPoint.getLatitudeE6()) {
                    latitudeE6 = geoPoint.getLatitudeE6();
                }
                if (latitudeE7 > geoPoint.getLatitudeE6()) {
                    latitudeE7 = geoPoint.getLatitudeE6();
                }
            }
        }
        Bundle bundleM38262c = C7286r.m38262c(longitudeE7, latitudeE7);
        Bundle bundleM38262c2 = C7286r.m38262c(longitudeE6, latitudeE6);
        int i11 = bundleM38262c.getInt("MCx");
        int i12 = bundleM38262c.getInt("MCy");
        int i13 = bundleM38262c2.getInt("MCx");
        int i14 = bundleM38262c2.getInt("MCy");
        Bundle bundle = new Bundle();
        bundle.putLong("left", i13);
        bundle.putLong("right", i11);
        bundle.putLong("top", i14);
        bundle.putLong("bottom", i12);
        m34726a(new Rect(i13, i14, i11, i12), rect, z10, ViewOnKeyListenerC7547l.b.eAnimationNone, -1);
    }

    /* JADX INFO: renamed from: b */
    public void m34730b() {
        int iDip2px;
        int iM23694d;
        ViewOnKeyListenerC7547l mapController = BNMapController.getInstance().getMapController();
        if (mapController == null) {
            return;
        }
        C7049a c7049a = C7049a.f34325a;
        int iM37572e = c7049a.m37572e();
        int iM37571d = c7049a.m37571d();
        int i10 = 0;
        boolean z10 = C6938i.m36542u().m36568l() && this.f32352a;
        InterfaceC5885b interfaceC5885bM37600h = C7050b.m37600h();
        InterfaceC5884a interfaceC5884aMo28623a = interfaceC5885bM37600h != null ? interfaceC5885bM37600h.mo28623a(iM37572e, iM37571d) : null;
        if (interfaceC5884aMo28623a != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMapController", "setMapShowScreenRect: " + interfaceC5884aMo28623a.mo28625a());
            }
            this.f32353b.clear();
            this.f32353b.putBoolean("isEnlargeShow", z10);
            this.f32353b.putInt("enlargeHeight", C6828x.m34987a().m35341r());
            mapController.m40080b(interfaceC5884aMo28623a.mo28624a(C5255k.f25691a, C6784b.m34169g0().m34220c(), this.f32353b, C6784b.m34169g0().m34245v()));
            return;
        }
        if (C6784b.m34169g0().m34178H()) {
            BNMapController.getInstance().setMapShowScreenRect(0, 0, BNMapController.getInstance().getScreenWidth(), BNMapController.getInstance().getScreenHeight() - ScreenUtil.getInstance().dip2px(45));
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGMapController", "setMapShowScreenRect origin: " + iM37572e + SystemInfoUtil.COMMA + iM37571d);
        }
        int iM37805e = C7080b.m37805e(C4662R.dimen.nsdk_rg_toolbox_margin_left);
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_panel_height);
        if (1 == C5255k.f25691a) {
            if (z10) {
                iM23694d = C6828x.m34987a().m35341r();
            } else {
                iM23694d = (C6828x.m34987a().m35366y0() || C6828x.m34987a().m35184N0() || C7050b.m37611s()) ? C5121a.m23683e().m23694d() : 0;
                if (C6784b.m34169g0().m34244u().mo21352h()) {
                    iM23694d += ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
                }
                if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getCurrentState())) {
                    iM23694d += ScreenUtil.getInstance().dip2px(60);
                }
            }
            int iDip2px2 = RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getCurrentState()) ? iM37571d - ScreenUtil.getInstance().dip2px(200) : (iM37571d - dimensionPixelSize) - iM37805e;
            if (!C4820j.m21710e()) {
                int[] professionalNaviRouteMargin = BNSettingManager.getProfessionalNaviRouteMargin();
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGStateFullView", "left = " + professionalNaviRouteMargin[0] + ", top = " + professionalNaviRouteMargin[1] + ", right = " + professionalNaviRouteMargin[2] + ", bottom = " + professionalNaviRouteMargin[3]);
                }
                i10 = professionalNaviRouteMargin[0];
                iM23694d = professionalNaviRouteMargin[1];
                int iM31101e = C6378a.f29433a.m31101e() - professionalNaviRouteMargin[2];
                int iDip2px3 = iM37571d - (C6954y.m36851z().f33846a ? professionalNaviRouteMargin[3] + ScreenUtil.getInstance().dip2px(60) : professionalNaviRouteMargin[3]);
                iM37572e = iM31101e;
                iDip2px2 = iDip2px3;
            }
            int iM34722b = iDip2px2 - m34722b(true);
            int iM37588c = C7050b.m37588c(C6784b.m34169g0().m34245v());
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGMapController", "setMapShowScreenRect multiRouteTabHeight:" + iM37588c);
            }
            iDip2px = iM34722b - iM37588c;
            iM37571d = iM37572e;
        } else {
            int iM35353u = z10 ? C6851a.m35113X1().m35353u() : m34724d();
            int statusBarHeight = ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            if (C6854a.m35415c().m35423b()) {
                iM35353u += statusBarHeight;
            }
            i10 = C6784b.m34169g0().m34244u().mo21352h() ? statusBarHeight : 0;
            iDip2px = RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getCurrentState()) ? iM37572e - ScreenUtil.getInstance().dip2px(200) : iM37572e - iM37805e;
            int i11 = i10;
            i10 = iM35353u;
            iM23694d = i11;
        }
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGMapController", "setMapShowScreenRect left:" + i10 + " top:" + iM23694d + " right" + iM37571d + "bottom:" + iDip2px);
        }
        Rect rect = new Rect(i10, iM23694d, iM37571d, iDip2px);
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo19998e0() != null) {
            rect = interfaceC4704lM21161k.mo19998e0();
        }
        mapController.m40080b(rect);
    }

    /* JADX INFO: renamed from: a */
    public void m34726a(Rect rect, Rect rect2, boolean z10, ViewOnKeyListenerC7547l.b bVar, int i10) {
        m34727a(rect, rect2, z10, bVar, i10, false);
    }

    /* JADX INFO: renamed from: a */
    public void m34727a(Rect rect, Rect rect2, boolean z10, ViewOnKeyListenerC7547l.b bVar, int i10, boolean z11) {
        int i11;
        C4723c c4723cM37586b = C7050b.m37586b(1);
        if (c4723cM37586b.m21265a()) {
            i11 = z10 ? c4723cM37586b.f22392f : c4723cM37586b.f22393g;
        } else {
            i11 = 0;
        }
        BNMapController.getInstance().updateMapViewByBound(rect, rect2, z10, bVar, i10, i11, z11);
    }

    /* JADX INFO: renamed from: a */
    public void m34725a() {
        this.f32352a = true;
    }

    /* JADX INFO: renamed from: a */
    public void m34729a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMapController", "setBoundByEnlarge = " + z10);
        }
        this.f32352a = z10;
    }

    /* JADX INFO: renamed from: b */
    private int m34722b(boolean z10) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        C5568o c5568o = c5978bM34245v == null ? null : (C5568o) c5978bM34245v.mo25969c(C5568o.class);
        int iM27124b = 0;
        if ((c5568o != null && c5568o.m27131i()) && z10) {
            iM27124b = c5568o.m27124b(true);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMapController", "getHDMapHeight: " + z10 + ",curHDState: , size:" + iM27124b);
        }
        return iM27124b;
    }
}
