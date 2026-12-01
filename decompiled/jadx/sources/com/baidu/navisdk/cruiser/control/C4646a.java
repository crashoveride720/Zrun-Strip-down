package com.baidu.navisdk.cruiser.control;

import android.content.Context;
import android.os.Bundle;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.mapcontrol.NavMapManager;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.cruiser.listeners.InterfaceC4647a;
import com.baidu.navisdk.cruiser.prefer.C4648a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.map.C7527a;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.cruiser.control.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4646a {

    /* JADX INFO: renamed from: a */
    private Context f22161a;

    /* JADX INFO: renamed from: b */
    private boolean f22162b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4647a f22163c;

    /* JADX INFO: renamed from: d */
    private final BNMapObserver f22164d = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.cruiser.control.a$a */
    public class a implements BNMapObserver {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            EnumC7268i enumC7268i = EnumC7268i.CRUISE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("CruiseMapController", "update: " + i10 + ", event:" + i11);
            }
            if (1 == i10 && (i11 == 257 || i11 == 274)) {
                if (i11 == 274) {
                    C4646a.this.m20831l();
                }
                if (enumC7268i.m38120d()) {
                    if (i11 == 257) {
                        enumC7268i.m38122e("CruiseMapController", "update event_map_animation_finished");
                    } else {
                        enumC7268i.m38122e("CruiseMapController", "update EVENT_MAP_ZOOM_UPDATE");
                    }
                }
                if (C4646a.this.f22163c != null) {
                    C4646a.this.f22163c.m20840b(i11);
                }
                C4646a.this.m20838e();
            }
            if (2 != i10 || C4646a.this.f22163c == null) {
                return;
            }
            C4646a.this.f22163c.m20839a(i11);
        }
    }

    public C4646a(Context context) {
        this.f22162b = false;
        this.f22161a = context;
        this.f22162b = false;
    }

    /* JADX INFO: renamed from: a */
    private void m20823a(C4906l c4906l, boolean z10, boolean z11) {
        C7504b mapStatus = BNMapController.getInstance().getMapStatus();
        if (mapStatus != null) {
            mapStatus.f36057b = z10 ? LlmConfig.TEMPERATURE_MIN : m20826g();
            mapStatus.f36058c = z10 ? 0 : -45;
            mapStatus.f36065j = m20820a(this.f22161a.getResources().getConfiguration().orientation == 1, z10);
            mapStatus.f36064i = 0L;
            EnumC7268i enumC7268i = EnumC7268i.CRUISE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("CruiseMapController", "setMapStatus: north2D " + z10 + ", anim " + z11 + ", " + c4906l);
            }
            if (c4906l != null && c4906l.m22381b()) {
                Bundle bundleM38260b = C7286r.m38260b(c4906l.f23359b, c4906l.f23358a);
                int i10 = bundleM38260b.getInt("MCx");
                int i11 = bundleM38260b.getInt("MCy");
                mapStatus.f36059d = i10;
                mapStatus.f36060e = i11;
            }
            ViewOnKeyListenerC7547l.b bVar = z11 ? ViewOnKeyListenerC7547l.b.eAnimationArc : ViewOnKeyListenerC7547l.b.eAnimationNone;
            mapStatus.f36056a = -1.0f;
            BNMapController.getInstance().setCarLogoOffsetXY((int) mapStatus.f36064i, (int) mapStatus.f36065j, false);
            BNMapController.getInstance().setMapStatus(mapStatus, bVar);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m20825f() {
        C5412c.m26019a();
        C5412c.m26027b();
    }

    /* JADX INFO: renamed from: g */
    private float m20826g() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getVehicleInfo(bundle);
        return (float) (bundle.containsKey("vehicle_angle") ? bundle.getDouble("vehicle_angle") : BNRouteGuider.getInstance().GetCarRotateAngle());
    }

    /* JADX INFO: renamed from: h */
    private C4906l m20827h() {
        if (this.f22162b) {
            int[] iArr = {0};
            int[] iArr2 = {0};
            if (BNRouteGuider.getInstance().getCarPoint(iArr, iArr2) && iArr[0] != 0 && iArr2[0] != 0) {
                EnumC7268i enumC7268i = EnumC7268i.CRUISE;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("CruiseMapController", "getCarPointLocation: Engine value is valid");
                }
                C4906l c4906l = new C4906l();
                c4906l.f23359b = ((double) iArr[0]) / 100000.0d;
                c4906l.f23358a = ((double) iArr2[0]) / 100000.0d;
                return c4906l;
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.CRUISE;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("CruiseMapController", "getCarPointLocation: Engine value is invalid, engineStarted " + this.f22162b);
        }
        return C4864a.m22006g().m22016f();
    }

    /* JADX INFO: renamed from: i */
    private void m20828i() {
        boolean z10 = C4648a.m20841g().m20842a() == 2;
        EnumC7268i enumC7268i = EnumC7268i.CRUISE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CruiseMapController", "initMapStatus: isNorth2D " + z10);
        }
        if (z10) {
            m20832a();
        } else {
            m20822a(m20827h(), false);
        }
    }

    /* JADX INFO: renamed from: j */
    private int m20829j() {
        int iM20844b = C4648a.m20841g().m20844b();
        if (iM20844b < 15) {
            return 15;
        }
        if (iM20844b > 21) {
            return 18;
        }
        return iM20844b;
    }

    /* JADX INFO: renamed from: k */
    private void m20830k() {
        EnumC7268i enumC7268i = EnumC7268i.CRUISE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CruiseMapController", "setMapInitScaleLevel");
        }
        C7504b mapStatus = BNMapController.getInstance().getMapStatus();
        if (mapStatus == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("CruiseMapController", "setMapInitScaleLevel fail mapStatus is null");
                return;
            }
            return;
        }
        int iM20829j = m20829j();
        mapStatus.f36056a = iM20829j;
        mapStatus.f36057b = LlmConfig.TEMPERATURE_MIN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CruiseMapController", "onCreateView map level " + iM20829j);
        }
        BNMapController.getInstance().setMapStatus(mapStatus, ViewOnKeyListenerC7547l.b.eAnimationNone);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m20831l() {
        int zoomLevel = BNMapController.getInstance().getZoomLevel();
        EnumC7268i enumC7268i = EnumC7268i.CRUISE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CruiseMapController", "save MapScaleLevel = " + zoomLevel);
        }
        if (zoomLevel < 15) {
            zoomLevel = 15;
        } else if (zoomLevel > 21) {
            zoomLevel = 18;
        }
        C4648a.m20841g().m20843a(zoomLevel);
    }

    /* JADX INFO: renamed from: b */
    public void m20834b() {
        BNRouteGuider.getInstance().setFullViewState(false);
        BNMapController.getInstance().enableTouchEventLookover(true);
        BNRouteGuider.getInstance().setBrowseStatus(false);
        m20828i();
    }

    /* JADX INFO: renamed from: c */
    public void m20836c() {
        EnumC7268i enumC7268i = EnumC7268i.CRUISE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CruiseMapController", "initMapView");
        }
        BNMapController.getInstance().deleteAllObserver();
        C7527a.m39924c().m39929a(this.f22164d);
        m20825f();
        BNMapController.getInstance().setNightMode(false);
        BNRouteGuider.getInstance().setFullViewState(false);
        m20830k();
        boolean zM20848f = C4648a.m20841g().m20848f();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CruiseMapController", "initMapView mIsItsOpen: " + zM20848f);
        }
        m20835b(zM20848f);
    }

    /* JADX INFO: renamed from: d */
    public void m20837d() {
        EnumC7268i enumC7268i = EnumC7268i.CRUISE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CruiseMapController", "restoreMapView: ");
        }
        m20831l();
        BNRouteGuider.getInstance().setBrowseStatus(true);
        C7527a.m39924c().m39932b(this.f22164d);
        BNMapController.getInstance().setNightMode(true ^ C7080b.m37803c());
        if (C4820j.m21710e()) {
            NavMapManager.getInstance().syncMapTraffic();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m20838e() {
        BNMapController.getInstance().updateLayer(10);
    }

    /* JADX INFO: renamed from: b */
    public void m20835b(boolean z10) {
        BNMapController.getInstance().showTrafficMap(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m20833a(boolean z10) {
        this.f22162b = z10;
    }

    /* JADX INFO: renamed from: a */
    private void m20822a(C4906l c4906l, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.CRUISE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CruiseMapController", "changeToCar3DView with locData, anim " + z10);
        }
        m20823a(c4906l, false, z10);
        BNRouteGuider.getInstance().setRotateMode(0);
    }

    /* JADX INFO: renamed from: a */
    public void m20832a() {
        EnumC7268i enumC7268i = EnumC7268i.CRUISE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CruiseMapController", "changeToNorth2DView");
        }
        m20823a(m20827h(), true, true);
        BNRouteGuider.getInstance().setRotateMode(1);
    }

    /* JADX INFO: renamed from: a */
    private long m20820a(boolean z10, boolean z11) {
        long j10;
        long widthPixels;
        if (z11) {
            j10 = 0;
        } else {
            if (z10) {
                widthPixels = ScreenUtil.getInstance().getHeightPixels() - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_panel_height);
            } else {
                widthPixels = ((long) ScreenUtil.getInstance().getWidthPixels()) - (((long) JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_panel_height)) * 3);
            }
            j10 = (-widthPixels) / 4;
        }
        EnumC7268i enumC7268i = EnumC7268i.CRUISE;
        if (enumC7268i.m38114b()) {
            enumC7268i.m38113b("CruiseMapController", "getMapYOffset: isPortrait " + z10 + ", is2DNorth " + z11 + ", Y offset " + j10);
        }
        return j10;
    }
}
