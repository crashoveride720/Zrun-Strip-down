package com.baidu.navisdk.pronavi.p139hd;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import com.baidu.mapapi.map.TextureMapView;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4717e;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.navimap.C5387a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6817m;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5626b implements InterfaceC4717e, RGHDMapGestureManager.OnMapActionCallback {

    /* JADX INFO: renamed from: a */
    private TextureMapView f27262a;

    /* JADX INFO: renamed from: b */
    private C5387a f27263b;

    /* JADX INFO: renamed from: c */
    private RGHDMapGestureManager f27264c;

    /* JADX INFO: renamed from: d */
    private AbstractRunnableC7425b f27265d;

    /* JADX INFO: renamed from: e */
    private boolean f27266e;

    /* JADX INFO: renamed from: g */
    private int f27268g;

    /* JADX INFO: renamed from: j */
    private long f27271j;

    /* JADX INFO: renamed from: k */
    private boolean f27272k;

    /* JADX INFO: renamed from: f */
    private boolean f27267f = true;

    /* JADX INFO: renamed from: h */
    private int f27269h = -1;

    /* JADX INFO: renamed from: i */
    private int f27270i = -1;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m27416a(int i10, int i11, boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "setMapStatus duration: " + i11 + ",isPortrait: " + z10 + ",toState:" + i10 + ',' + z11);
        }
        if (!mo27425a(i10)) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGHDBaseMapView", "setMapStatus: to normal");
                return;
            }
            return;
        }
        C5387a c5387a = this.f27263b;
        C7504b c7504bM25887c = c5387a != null ? c5387a.m25887c() : null;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "setMapStatus: " + c7504bM25887c);
        }
        if (c7504bM25887c != null) {
            mo27423a(c7504bM25887c, i10, z10);
            float fGetCarRotateAngle = (float) BNRouteGuider.getInstance().GetCarRotateAngle();
            c7504bM25887c.f36057b = fGetCarRotateAngle;
            if (fGetCarRotateAngle < 0.01f && fGetCarRotateAngle >= LlmConfig.TEMPERATURE_MIN) {
                c7504bM25887c.f36057b = 0.01f;
            }
            c7504bM25887c.f36058c = -45;
            Bundle bundle = new Bundle();
            boolean vehicleInfo = BNRouteGuider.getInstance().getVehicleInfo(bundle);
            double d10 = bundle.getDouble("vehicle_stPosX");
            double d11 = bundle.getDouble("vehicle_stPosY");
            if (!vehicleInfo || d10 == 0.0d || d11 == 0.0d) {
                GeoPoint geoPointM38715a = C7366h.m38715a();
                if (geoPointM38715a == null || (!geoPointM38715a.isValid() && C7365g.m38703j().m38711f())) {
                    geoPointM38715a = C7365g.m38703j().m38708c();
                }
                if (geoPointM38715a != null) {
                    Bundle bundleM38260b = C7286r.m38260b(((double) geoPointM38715a.getLongitudeE6()) / 100000.0d, ((double) geoPointM38715a.getLatitudeE6()) / 100000.0d);
                    c7504bM25887c.f36059d = bundleM38260b.getDouble("MCx_D");
                    c7504bM25887c.f36060e = bundleM38260b.getDouble("MCy_D");
                }
            } else {
                Bundle bundleM38260b2 = C7286r.m38260b(d10, d11);
                c7504bM25887c.f36059d = bundleM38260b2.getDouble("MCx_D");
                c7504bM25887c.f36060e = bundleM38260b2.getDouble("MCy_D");
            }
            c7504bM25887c.f36056a = -1.0f;
            C5387a c5387a2 = this.f27263b;
            if (c5387a2 != null) {
                int iM40164a = (z11 ? ViewOnKeyListenerC7547l.b.eAnimationArc : ViewOnKeyListenerC7547l.b.eAnimationAll).m40164a();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHDBaseMapView", "setMapStatus: " + c7504bM25887c);
                }
                c5387a2.m25881a(c7504bM25887c.f36064i, c7504bM25887c.f36065j);
                c5387a2.m25878a(c7504bM25887c, i11, iM40164a, true);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m27417n() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "cancelAutoEnterNaviMode: ");
        }
        AbstractRunnableC7425b abstractRunnableC7425b = this.f27265d;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m27418o() {
        TextureMapView textureMapView = this.f27262a;
        TextureMapView textureMapView2 = null;
        if (textureMapView == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView = null;
        }
        MapTextureView mapTextureView = textureMapView.getMap().getMapTextureView();
        mapTextureView.getClass();
        TextureMapView textureMapView3 = this.f27262a;
        if (textureMapView3 == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView3 = null;
        }
        MapController controller = textureMapView3.getMap().getMapTextureView().getController();
        controller.getClass();
        TextureMapView textureMapView4 = this.f27262a;
        if (textureMapView4 == null) {
            C15526s.m79949m("mMapSurfaceView");
        } else {
            textureMapView2 = textureMapView4;
        }
        Context context = textureMapView2.getContext();
        context.getClass();
        RGHDMapGestureManager rGHDMapGestureManager = new RGHDMapGestureManager(mapTextureView, controller, context);
        this.f27264c = rGHDMapGestureManager;
        rGHDMapGestureManager.m27413a(this);
        RGHDMapGestureManager rGHDMapGestureManager2 = this.f27264c;
        if (rGHDMapGestureManager2 != null) {
            rGHDMapGestureManager2.m27412a();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo27423a(C7504b c7504b, int i10, boolean z10);

    /* JADX INFO: renamed from: a */
    public abstract boolean mo27425a(int i10);

    /* JADX INFO: renamed from: b */
    public void m27427b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "onOrientationChange: " + i10);
        }
        boolean z10 = i10 != 2;
        this.f27267f = z10;
        mo21254a(this.f27268g, z10);
        m27428b(this.f27268g, 0, this.f27267f);
    }

    /* JADX INFO: renamed from: c */
    public void m27431c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "setMapFps: " + i10);
        }
        if (i10 < 0) {
            return;
        }
        this.f27269h = i10;
        C5387a c5387a = this.f27263b;
        if (c5387a != null) {
            c5387a.m25886b(i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m27434d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "setNativeFps: " + i10);
        }
        if (i10 < 0) {
            return;
        }
        this.f27270i = i10;
        TextureMapView textureMapView = this.f27262a;
        if (textureMapView == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView = null;
        }
        textureMapView.getMap().getMapTextureView().setFPS(i10);
    }

    /* JADX INFO: renamed from: e */
    public final void m27435e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "hideMapViewRoundCorner: ");
        }
        TextureMapView textureMapView = this.f27262a;
        if (textureMapView == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView = null;
        }
        if (textureMapView.getOutlineProvider() != null) {
            textureMapView.setOutlineProvider(null);
            textureMapView.setClipToOutline(false);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m27436f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "interruptFpsLimit");
        }
        TextureMapView textureMapView = this.f27262a;
        if (textureMapView == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView = null;
        }
        textureMapView.getMap().getMapTextureView().setFPS(60);
        C5387a c5387a = this.f27263b;
        if (c5387a != null) {
            c5387a.m25886b(0);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m27437g() {
        return this.f27272k;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m27438h() {
        return this.f27267f;
    }

    /* JADX INFO: renamed from: i */
    public abstract C5627c mo27439i();

    /* JADX INFO: renamed from: j */
    public void m27440j() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "onDestroy: ");
        }
        m27417n();
        RGHDMapGestureManager rGHDMapGestureManager = this.f27264c;
        if (rGHDMapGestureManager != null) {
            rGHDMapGestureManager.m27415b();
        }
        C5387a c5387a = this.f27263b;
        if (c5387a != null) {
            c5387a.m25888c(0);
        }
        C5387a c5387a2 = this.f27263b;
        if (c5387a2 != null) {
            c5387a2.m25885b();
        }
        TextureMapView textureMapView = null;
        this.f27263b = null;
        TextureMapView textureMapView2 = this.f27262a;
        if (textureMapView2 == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView2 = null;
        }
        if (textureMapView2.getParent() instanceof ViewGroup) {
            TextureMapView textureMapView3 = this.f27262a;
            if (textureMapView3 == null) {
                C15526s.m79949m("mMapSurfaceView");
                textureMapView3 = null;
            }
            ViewParent parent = textureMapView3.getParent();
            if (parent == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            TextureMapView textureMapView4 = this.f27262a;
            if (textureMapView4 == null) {
                C15526s.m79949m("mMapSurfaceView");
                textureMapView4 = null;
            }
            viewGroup.removeView(textureMapView4);
        }
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onDestroy --> mapController = ");
            TextureMapView textureMapView5 = this.f27262a;
            if (textureMapView5 == null) {
                C15526s.m79949m("mMapSurfaceView");
                textureMapView5 = null;
            }
            sb2.append(textureMapView5.getMap().getMapTextureView().getController());
            sb2.append(", mapAddr = ");
            TextureMapView textureMapView6 = this.f27262a;
            if (textureMapView6 == null) {
                C15526s.m79949m("mMapSurfaceView");
                textureMapView6 = null;
            }
            sb2.append(textureMapView6.getMap().getMapTextureView().getController().getMapId());
            enumC7268i.m38122e("RGHDBaseMapView", sb2.toString());
        }
        try {
            TextureMapView textureMapView7 = this.f27262a;
            if (textureMapView7 == null) {
                C15526s.m79949m("mMapSurfaceView");
            } else {
                textureMapView = textureMapView7;
            }
            textureMapView.onDestroy();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f27271j = 0L;
    }

    /* JADX INFO: renamed from: k */
    public void m27441k() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "onPause: ");
        }
        TextureMapView textureMapView = this.f27262a;
        if (textureMapView == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView = null;
        }
        textureMapView.onPause();
    }

    /* JADX INFO: renamed from: l */
    public void m27442l() {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "onResume");
        }
        TextureMapView textureMapView = this.f27262a;
        TextureMapView textureMapView2 = null;
        if (textureMapView == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView = null;
        }
        textureMapView.getMap().getMapTextureView().onRecycle();
        TextureMapView textureMapView3 = this.f27262a;
        if (textureMapView3 == null) {
            C15526s.m79949m("mMapSurfaceView");
        } else {
            textureMapView2 = textureMapView3;
        }
        textureMapView2.onResume();
    }

    /* JADX INFO: renamed from: m */
    public final void m27443m() {
        int i10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "recoveryFps");
        }
        if (this.f27262a == null) {
            C15526s.m79949m("mMapSurfaceView");
        }
        if (this.f27270i > -1) {
            TextureMapView textureMapView = this.f27262a;
            if (textureMapView == null) {
                C15526s.m79949m("mMapSurfaceView");
                textureMapView = null;
            }
            textureMapView.getMap().getMapTextureView().setFPS(this.f27270i);
        }
        C5387a c5387a = this.f27263b;
        if (c5387a == null || (i10 = this.f27269h) <= -1) {
            return;
        }
        c5387a.m25886b(i10);
    }

    @Override // com.baidu.navisdk.pronavi.hd.RGHDMapGestureManager.OnMapActionCallback
    public void onAction(int i10) {
        C6817m c6817mM37251g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "onAction: " + i10);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(RGFSMTable.FsmParamsKey.IS_FROM_SUB_BASE_MAP, true);
        switch (i10) {
            case 513:
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHDBaseMapView", "TYPE_GESTURE: EVENT_DOUBLE_TAP: ");
                }
                m27424a(true);
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MAP_MOVE, bundle);
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_map_double_tap"));
                break;
            case 514:
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHDBaseMapView", "TYPE_GESTURE: EVENT_SINGLE_TAP: ");
                }
                m27424a(true);
                if (RouteGuideFSM.getInstance().getTopState() == null || !C15526s.m79938b(RouteGuideFSM.getInstance().getTopState(), RGFSMTable.FsmState.DynamicLayer)) {
                    if (C6823s.m34780f0().m34930m(112) || C6823s.m34780f0().m34928l(108)) {
                        C6741d.m33915k().m33933i();
                    }
                    RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.TOUCH_MAP, bundle);
                    break;
                } else {
                    C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
                    if (c7008cM34236m != null && (c6817mM37251g = c7008cM34236m.m37251g()) != null) {
                        c6817mM37251g.m34696a(2, i10);
                        break;
                    }
                }
                break;
            case 517:
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHDBaseMapView", "TYPE_GESTURE: EVENT_LONGPRESS: ");
                }
                m27424a(true);
                if (C6823s.m34780f0().m34930m(112) || C6823s.m34780f0().m34928l(108)) {
                    C6741d.m33915k().m33933i();
                }
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MAP_MOVE, bundle);
                break;
            case 518:
                if (C6784b.m34169g0().m34184N()) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGHDBaseMapView", "TYPE_GESTURE: EVENT_SCROLL: ");
                    }
                    m27424a(true);
                    if (C6823s.m34780f0().m34930m(112) || C6823s.m34780f0().m34928l(108)) {
                        C6741d.m33915k().m33933i();
                    }
                    RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MAP_MOVE, bundle);
                    InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
                    if (interfaceC4704lM21161k != null) {
                        interfaceC4704lM21161k.mo19964X();
                    }
                } else if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("RGHDBaseMapView", "EVENT_SCROLL->导航进入onPause状态，不允许拖动地图！");
                }
                break;
            case 520:
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHDBaseMapView", "TYPE_GESTURE: EVENT_DOUBLE_FINGER_ZOOM: ");
                }
                m27424a(true);
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MAP_MOVE, bundle);
                break;
            case 521:
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHDBaseMapView", "TYPE_GESTURE: EVENT_DOUBLE_FINGER_ROTATE: ");
                }
                m27424a(true);
                break;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m27432c(boolean z10) {
        this.f27267f = z10;
    }

    /* JADX INFO: renamed from: c */
    public final C5387a m27430c() {
        return this.f27263b;
    }

    /* JADX INFO: renamed from: b */
    public void m27428b(int i10, int i11, boolean z10) {
        m27416a(i10, i11, z10, false);
    }

    /* JADX INFO: renamed from: b */
    public final RGHDMapGestureManager m27426b() {
        return this.f27264c;
    }

    /* JADX INFO: renamed from: b */
    public final void m27429b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "setMapNightMode --> isNightMode = " + z10);
        }
        C5387a c5387a = this.f27263b;
        if (c5387a != null) {
            c5387a.m25891d(z10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final View m27433d() {
        TextureMapView textureMapView = this.f27262a;
        if (textureMapView != null) {
            return textureMapView;
        }
        C15526s.m79949m("mMapSurfaceView");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final int m27419a() {
        return this.f27268g;
    }

    /* JADX INFO: renamed from: a */
    public View m27420a(Context context, int i10, String str, boolean z10) {
        context.getClass();
        str.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "onCreate: " + str + ", " + z10 + ", " + i10);
        }
        TextureMapView textureMapView = this.f27262a;
        if (textureMapView != null) {
            return textureMapView;
        }
        this.f27272k = z10;
        this.f27267f = i10 != 2;
        TextureMapView textureMapView2 = new TextureMapView(context);
        this.f27262a = textureMapView2;
        textureMapView2.showZoomControls(false);
        TextureMapView textureMapView3 = this.f27262a;
        if (textureMapView3 == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView3 = null;
        }
        textureMapView3.getMap().getMapTextureView().setOpaque(false);
        C5627c c5627cMo27439i = mo27439i();
        TextureMapView textureMapView4 = this.f27262a;
        if (textureMapView4 == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView4 = null;
        }
        MapController controller = textureMapView4.getMap().getMapTextureView().getController();
        controller.setMapTheme(14, new Bundle());
        controller.setMapScene(8);
        this.f27271j = controller.getMapId();
        C5387a c5387aM25870a = C5387a.m25870a(str, DefaultJniNavControl.sInstance.getJniEngineAddr(), this.f27271j);
        this.f27263b = c5387aM25870a;
        if (c5387aM25870a != null) {
            c5387aM25870a.m25888c(1);
            c5387aM25870a.m25893f(c5627cMo27439i.m27453e());
            if (z10) {
                c5387aM25870a.m25874a(2);
            }
        }
        TextureMapView textureMapView5 = this.f27262a;
        if (textureMapView5 == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView5 = null;
        }
        MapTextureView mapTextureView = textureMapView5.getMap().getMapTextureView();
        mapTextureView.setTraffic(c5627cMo27439i.m27459h());
        mapTextureView.setSatellite(c5627cMo27439i.m27455f());
        mapTextureView.setStreetRoad(c5627cMo27439i.m27457g());
        mapTextureView.setBaseIndoorMap(c5627cMo27439i.m27447b());
        AppBaseMap baseMap = controller.getBaseMap();
        if (baseMap != null) {
            baseMap.ShowHotMap(c5627cMo27439i.m27449c(), MapController.HeatMapType.CITY.getId());
            baseMap.ShowMistMap(c5627cMo27439i.m27451d(), C4666b.m21059g());
        }
        m27429b(!C7080b.m37803c());
        if (c5627cMo27439i.m27445a()) {
            m27418o();
        }
        TextureMapView textureMapView6 = this.f27262a;
        if (textureMapView6 != null) {
            return textureMapView6;
        }
        C15526s.m79949m("mMapSurfaceView");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void mo27421a(int i10, int i11, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "onHdStateSwitch --> from = " + i10 + ", to = " + i11 + ", isPortrait = " + z10);
        }
        this.f27267f = z10;
        this.f27268g = i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m27424a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "setBrowseStatus: " + z10 + ",cur status: " + this.f27266e);
        }
        if (z10 == this.f27266e) {
            return;
        }
        this.f27266e = z10;
        if (!z10) {
            m27416a(this.f27268g, 1000, this.f27267f, true);
        }
        if (this.f27270i > -1) {
            if (z10) {
                m27436f();
            } else {
                m27443m();
            }
        }
        C5387a c5387a = this.f27263b;
        if (c5387a != null) {
            c5387a.m25889c(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27422a(ViewOutlineProvider viewOutlineProvider) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDBaseMapView", "showMapViewRoundCorner: ");
        }
        if (viewOutlineProvider == null) {
            m27435e();
            return;
        }
        TextureMapView textureMapView = this.f27262a;
        if (textureMapView == null) {
            C15526s.m79949m("mMapSurfaceView");
            textureMapView = null;
        }
        textureMapView.setOutlineProvider(viewOutlineProvider);
        textureMapView.setClipToOutline(true);
    }
}
