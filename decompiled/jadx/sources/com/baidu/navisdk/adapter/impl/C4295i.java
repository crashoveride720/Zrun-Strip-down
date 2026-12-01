package com.baidu.navisdk.adapter.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.baidu.baidunavis.baseline.BNOuterMapViewManager;
import com.baidu.navisdk.C4815i;
import com.baidu.navisdk.C6410r;
import com.baidu.navisdk.adapter.IBNMiniMapViewManager;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.navimap.C5387a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.C7292u;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4295i implements IBNMiniMapViewManager {

    /* JADX INFO: renamed from: q */
    private static int f21149q;

    /* JADX INFO: renamed from: a */
    private MapTextureView f21150a;

    /* JADX INFO: renamed from: b */
    private C5387a f21151b;

    /* JADX INFO: renamed from: e */
    private Rect f21154e;

    /* JADX INFO: renamed from: f */
    private boolean f21155f;

    /* JADX INFO: renamed from: h */
    private View f21157h;

    /* JADX INFO: renamed from: l */
    private boolean f21161l;

    /* JADX INFO: renamed from: c */
    private long f21152c = 0;

    /* JADX INFO: renamed from: d */
    private int f21153d = -1;

    /* JADX INFO: renamed from: g */
    private int f21156g = 3000;

    /* JADX INFO: renamed from: i */
    private boolean f21158i = false;

    /* JADX INFO: renamed from: j */
    private long[] f21159j = new long[2];

    /* JADX INFO: renamed from: k */
    private final int[] f21160k = new int[4];

    /* JADX INFO: renamed from: m */
    private final AbstractC7421f<String, String> f21162m = new a("MiniMapViewManager-setBrowse", null);

    /* JADX INFO: renamed from: n */
    private NaviMapViewListenerImpl f21163n = new NaviMapViewListenerImpl();

    /* JADX INFO: renamed from: o */
    private final AbstractC7421f<String, String> f21164o = new e("MiniMapViewImpl-fullView", null);

    /* JADX INFO: renamed from: p */
    int f21165p = 10;

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.i$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4295i.this.m19025a(true);
            if (C4295i.this.f21151b == null) {
                return null;
            }
            boolean z10 = C4295i.this.f21155f;
            C4295i c4295i = C4295i.this;
            if (z10) {
                c4295i.fullView(true);
                return null;
            }
            c4295i.f21151b.m25889c(false);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.i$b */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            C4295i c4295i = C4295i.this;
            c4295i.m19021a(c4295i.m19029d());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.i$c */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!C4295i.this.f21158i) {
                return true;
            }
            C4295i.this.m19032a();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.i$d */
    public class d extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MapController f21169a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C4295i c4295i, String str, MapController mapController) {
            super(str);
            this.f21169a = mapController;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MiniMapViewImpl", "delayDestroy --> mapController = " + this.f21169a + ", mapAddr = " + this.f21169a.getMapId());
            }
            MapController mapController = this.f21169a;
            if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
                return;
            }
            baseMap.Release();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.i$e */
    public class e extends AbstractC7421f<String, String> {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "fullViewTask --> execute fullView!");
            }
            C4295i c4295i = C4295i.this;
            c4295i.fullView(c4295i.f21155f);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19021a(Rect rect) {
        if (this.f21151b == null || rect == null || rect.isEmpty()) {
            return;
        }
        int[] iArr = this.f21160k;
        int i10 = iArr[0];
        if (i10 == 0 && iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0) {
            int i11 = rect.right;
            int i12 = rect.left;
            int i13 = this.f21165p;
            rect.right = i11 - (i12 + i13);
            rect.bottom -= rect.top + i13;
            rect.left = i13;
            rect.top = i13;
        } else {
            rect.right -= rect.left + iArr[2];
            rect.bottom -= rect.top + iArr[3];
            rect.left = i10;
            rect.top = iArr[1];
        }
        Rect rect2 = this.f21154e;
        if (rect2 != null && rect.left == rect2.left && rect.right == rect2.right && rect.top == rect2.top && rect.bottom == rect2.bottom) {
            return;
        }
        LogUtil.out("MiniMapViewImpl", "minimap rect:" + rect.left + "|" + rect.top + "|" + rect.right + "|" + rect.bottom);
        this.f21154e = rect;
        this.f21151b.m25877a(rect);
    }

    /* JADX INFO: renamed from: b */
    private void m19026b(MapController mapController) {
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().getZoomLevel());
        bundle.putDouble("centerptx", BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().getMapStatus().centerPtX);
        bundle.putDouble("centerpty", BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().getMapStatus().centerPtY);
        bundle.putDouble("centerptz", BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().getMapStatus().centerPtZ);
        bundle.putInt("left", 0);
        bundle.putInt("top", 0);
        int iDip2px = ScreenUtil.getInstance().dip2px(BNMapObserver.EventMapView.EVENT_CLICKED_POI_BKG_LAYER);
        bundle.putInt("right", ScreenUtil.getInstance().getWidthPixels() - ScreenUtil.getInstance().dip2px(68));
        bundle.putInt("bottom", iDip2px);
        bundle.putString("modulePath", C7285q0.m38240j().m38241a());
        bundle.putString("appSdcardPath", SysOSUtil.getInstance().getSdcardPath());
        bundle.putString("appCachePath", SysOSUtil.getInstance().getOutputDirPath());
        bundle.putString("appSecondCachePath", SysOSUtil.getInstance().getOutputDirPath());
        bundle.putInt("mapTmpMax", 20971520);
        bundle.putInt("domTmpMax", 20971520);
        bundle.putInt("itsTmpMax", BmLocated.ALIGN_LEFT_TOP);
        bundle.putInt("ssgTmpMax", 20971520);
        mapController.initMapResources(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public Rect m19029d() {
        Rect rect = new Rect();
        int[] iArr = new int[2];
        MapTextureView mapTextureView = this.f21150a;
        if (mapTextureView != null) {
            mapTextureView.getLocationOnScreen(iArr);
            int i10 = iArr[0];
            rect.left = i10;
            rect.right = i10 + this.f21150a.getWidth();
            int i11 = iArr[1];
            rect.top = i11;
            rect.bottom = i11 + this.f21150a.getHeight();
        }
        return rect;
    }

    /* JADX INFO: renamed from: e */
    private void m19031e() {
        MapTextureView mapTextureView = this.f21150a;
        if (mapTextureView == null) {
            return;
        }
        mapTextureView.getViewTreeObserver().addOnGlobalLayoutListener(new b());
        this.f21157h.setOnTouchListener(new c());
    }

    /* JADX INFO: renamed from: c */
    public void m19034c() {
        C5387a c5387a = this.f21151b;
        if (c5387a != null) {
            c5387a.m25875a(1, getAuthResult());
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void fullView(boolean z10) {
        int i10;
        C4815i.m21698b().m21701a("MiniMapViewImplfullView");
        C5387a c5387a = this.f21151b;
        if (c5387a == null) {
            return;
        }
        boolean zM25880a = c5387a.m25880a();
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("MiniMapViewImpl", "fullView --> isMapViewCameraAvailable = " + zM25880a + ", mFullViewRetryCount = " + this.f21153d);
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21164o, true);
        this.f21155f = z10;
        if (!zM25880a && (i10 = this.f21153d) >= 0) {
            this.f21153d = i10 - 1;
            C7418c.m39119a().mo39124a(this.f21164o, new C7420e(0, 3), 100L);
            return;
        }
        LogUtil.out("MiniMapViewImpl", "fullview change:" + this.f21155f);
        this.f21153d = 5;
        this.f21151b.m25892e(this.f21155f);
        if (this.f21155f) {
            this.f21151b.m25879a(false);
        } else {
            m19025a(true);
        }
        MapTextureView mapTextureView = this.f21150a;
        if (mapTextureView != null) {
            mapTextureView.requestRender();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public boolean getAuthResult() {
        C4815i.m21698b().m21701a("MiniMapViewImplgetAuthResult");
        if (!C7255b0.m38006t() || C5369b.m25766i().mo21370c() == 1) {
            return true;
        }
        return BNSettingManager.getMiniMapLicense();
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public Bitmap getMapViewBitmap() {
        MapTextureView mapTextureView = this.f21150a;
        if (mapTextureView != null) {
            return mapTextureView.getBitmap();
        }
        return null;
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void offset(long j10, long j11) {
        C4815i.m21698b().m21701a("MiniMapViewImploffset");
        long[] jArr = this.f21159j;
        jArr[0] = j10;
        jArr[1] = j11;
        long[] jArr2 = this.f21159j;
        PointF pointF = new PointF(jArr2[0], jArr2[1]);
        C5387a c5387a = this.f21151b;
        if (c5387a != null) {
            c5387a.m25883a(pointF, (Rect) null);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public View onCreate(Context context) {
        LogUtil.m37974e("MiniMapViewImpl", "onCreate");
        C4815i.m21698b().m21701a("MiniMapViewImplonCreate");
        if (!getAuthResult()) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.f21157h = new View(context);
        if (this.f21150a == null) {
            ScreenUtil.getInstance().init(context);
            MapTextureView mapTextureView = new MapTextureView(context);
            this.f21150a = mapTextureView;
            mapTextureView.setOpaque(false);
            boolean zM38306a = C7292u.m38306a(8, 8, 8, 0, 24, 8);
            MapTextureView mapTextureView2 = this.f21150a;
            if (zM38306a) {
                mapTextureView2.setEGLConfigChooser(8, 8, 8, 0, 24, 8);
            } else {
                mapTextureView2.setEGLConfigChooser(true);
            }
            MapController mapController = new MapController();
            mapController.createByDuplicateAppBaseMap(BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().getMapId());
            m19026b(mapController);
            m19031e();
            mapController.setMapTheme(1, new Bundle());
            mapController.setMapScene(8);
            this.f21150a.attachBaseMapController(mapController);
            this.f21150a.setTraffic(true);
            this.f21152c = mapController.getMapId();
            C5387a c5387aM25870a = C5387a.m25870a("sdk-mini-map" + f21149q, DefaultJniNavControl.sInstance.getJniEngineAddr(), this.f21152c);
            this.f21151b = c5387aM25870a;
            f21149q = f21149q + 1;
            c5387aM25870a.m25888c(1);
            this.f21151b.m25889c(false);
            this.f21151b.m25894g(true);
            this.f21151b.m25875a(6, true);
            this.f21151b.m25875a(8, true);
            this.f21151b.m25875a(4, true);
            this.f21151b.m25875a(3, true);
            this.f21153d = 5;
            m19025a(true);
            m19024a(mapController);
        }
        frameLayout.addView(this.f21150a, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.f21157h, new FrameLayout.LayoutParams(-1, -1));
        C6410r.m31239c().m31241a(this);
        return frameLayout;
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void onDestroy() {
        C4815i.m21698b().m21701a("MiniMapViewImplonDestroy");
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("MiniMapViewImpl", "onDestroy");
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21164o, true);
        MapTextureView mapTextureView = this.f21150a;
        if (mapTextureView != null) {
            MapController controller = mapTextureView.getController();
            C7424a.m39133a((AbstractRunnableC7425b) new d(this, "MiniMapViewImpl-delayDestroy", controller), 10001, 10000L);
            if (controller != null) {
                controller.setNaviMapViewListener(null);
            }
        }
        this.f21163n.setRouteClickedListener(null);
        this.f21163n = null;
        this.f21152c = 0L;
        this.f21150a = null;
        this.f21153d = -1;
        C5387a c5387a = this.f21151b;
        if (c5387a != null) {
            c5387a.m25888c(0);
            this.f21151b.m25875a(6, true);
            this.f21151b.m25875a(8, true);
            this.f21151b.m25875a(4, true);
            this.f21151b.m25875a(3, false);
            this.f21151b.m25894g(false);
            this.f21151b.m25885b();
            this.f21151b = null;
        }
        C6410r.m31239c().m31244b(this);
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void onPause() {
        C4815i.m21698b().m21701a("MiniMapViewImplonPause");
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("MiniMapViewImpl", "onPause");
        }
        MapTextureView mapTextureView = this.f21150a;
        if (mapTextureView == null || this.f21161l) {
            return;
        }
        mapTextureView.onPause();
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void onResume() {
        C4815i.m21698b().m21701a("MiniMapViewImplonResume");
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("MiniMapViewImpl", "onResume");
        }
        MapTextureView mapTextureView = this.f21150a;
        if (mapTextureView != null) {
            mapTextureView.onRecycle();
            this.f21150a.onResume();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void openBackgroundDrawNavi(boolean z10) {
        this.f21161l = z10;
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public boolean setDIYImageToMap(Bitmap bitmap, IBNMiniMapViewManager.MapDIYImageTypeEnum mapDIYImageTypeEnum) {
        C4815i.m21698b().m21701a("MiniMapViewImplsetDIYImageToMap");
        C5387a c5387a = this.f21151b;
        if (c5387a == null) {
            return false;
        }
        return c5387a.m25882a(bitmap, mapDIYImageTypeEnum.getType());
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void setFullViewMarginSize(int i10, int i11, int i12, int i13) {
        int[] iArr = this.f21160k;
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
        m19021a(m19029d());
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void setMapDpiScale(float f10) {
        LogUtil.out("MiniMapViewImpl", "底图" + BNMapController.getInstance().getDpiScale() + "多实例底图" + BNMapController.getInstance().getDpiScale(this.f21152c));
        float dpiScale = BNMapController.getInstance().getDpiScale();
        if (f10 != LlmConfig.TEMPERATURE_MIN) {
            BNMapController.getInstance().setDpiScale(dpiScale * f10, this.f21152c);
            LogUtil.out("MiniMapViewImpl", "底图" + BNMapController.getInstance().getDpiScale() + "多实例底图" + BNMapController.getInstance().getDpiScale(this.f21152c));
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void setMapElementShow(boolean z10, ArrayList<IBNMiniMapViewManager.MapElementTypeEnum> arrayList) {
        C4815i.m21698b().m21701a("MiniMapViewImplsetMapElementShow");
        if (this.f21151b == null || arrayList == null) {
            return;
        }
        int[] iArr = new int[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            iArr[i10] = arrayList.get(i10).getType();
        }
        this.f21151b.m25876a(14, z10, iArr);
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void setNaviMode(int i10) {
        C4815i.m21698b().m21701a("MiniMapViewImplsetNaviMode");
        if (this.f21151b == null) {
            return;
        }
        if (i10 == 5) {
            fullView(true);
        }
        this.f21151b.m25888c(i10);
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void setNightMode(boolean z10) {
        C4815i.m21698b().m21701a("MiniMapViewImplsetNightMode");
        C5387a c5387a = this.f21151b;
        if (c5387a == null) {
            return;
        }
        c5387a.m25891d(z10);
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void setRouteClickedListener(IBNMiniMapViewManager.IRouteClickedListener iRouteClickedListener) {
        NaviMapViewListenerImpl naviMapViewListenerImpl = this.f21163n;
        if (naviMapViewListenerImpl != null) {
            naviMapViewListenerImpl.setRouteClickedListener(iRouteClickedListener);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNMiniMapViewManager
    public void touchAble(boolean z10) {
        C4815i.m21698b().m21701a("MiniMapViewImpltouchAble");
        this.f21158i = z10;
    }

    /* JADX INFO: renamed from: a */
    private void m19024a(MapController mapController) {
        mapController.setNaviMapViewListener(this.f21163n);
        mapController.setMapClickEnable(true);
    }

    /* JADX INFO: renamed from: a */
    public void m19032a() {
        C5387a c5387a = this.f21151b;
        if (c5387a == null) {
            return;
        }
        c5387a.m25889c(true);
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21162m, false);
        C7418c.m39119a().mo39124a(this.f21162m, new C7420e(2, 0), this.f21156g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19025a(boolean z10) {
        C7504b c7504bM25887c;
        int iM40164a;
        C5387a c5387a = this.f21151b;
        if (c5387a == null || (c7504bM25887c = c5387a.m25887c()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        boolean vehicleInfo = BNRouteGuider.getInstance().getVehicleInfo(bundle);
        double d10 = bundle.getDouble("vehicle_stPosX");
        double d11 = bundle.getDouble("vehicle_stPosY");
        if (z10) {
            if (vehicleInfo && d10 != 0.0d && d11 != 0.0d) {
                Bundle bundleM38260b = C7286r.m38260b(d10, d11);
                c7504bM25887c.f36059d = bundleM38260b.getDouble("MCx_D");
                c7504bM25887c.f36060e = bundleM38260b.getDouble("MCy_D");
            } else {
                GeoPoint geoPointM38715a = C7366h.m38715a();
                if (geoPointM38715a == null || (!geoPointM38715a.isValid() && C7365g.m38703j().m38711f())) {
                    geoPointM38715a = C7365g.m38703j().m38708c();
                }
                if (geoPointM38715a != null) {
                    Bundle bundleM38260b2 = C7286r.m38260b(((double) geoPointM38715a.getLongitudeE6()) / 100000.0d, ((double) geoPointM38715a.getLatitudeE6()) / 100000.0d);
                    c7504bM25887c.f36059d = bundleM38260b2.getDouble("MCx_D");
                    c7504bM25887c.f36060e = bundleM38260b2.getDouble("MCy_D");
                }
            }
        }
        c7504bM25887c.f36056a = -1.0f;
        if (z10) {
            iM40164a = ViewOnKeyListenerC7547l.b.eAnimationArc.m40164a();
        } else {
            iM40164a = ViewOnKeyListenerC7547l.b.eAnimationAll.m40164a();
        }
        this.f21151b.m25878a(c7504bM25887c, 500, iM40164a, true);
    }

    /* JADX INFO: renamed from: b */
    public void m19033b() {
        C5387a c5387a = this.f21151b;
        if (c5387a != null) {
            c5387a.m25875a(1, true);
        }
    }
}
