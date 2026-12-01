package com.baidu.platform.comapi.map;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.OverlayUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4077a;
import com.baidu.mapsdkplatform.comapi.map.C4083b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.MapBound;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_rcsp.constant.Command;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MapSurfaceView extends SurfaceHolderCallback2C7675t implements View.OnKeyListener, MapViewInterface, MapRenderModeChangeListener, InterfaceC7676u {

    /* JADX INFO: renamed from: b */
    private static int f36908b;

    /* JADX INFO: renamed from: c */
    private static final ExecutorService f36909c = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: A */
    protected C4083b f36910A;

    /* JADX INFO: renamed from: B */
    private float f36911B;

    /* JADX INFO: renamed from: C */
    private float f36912C;

    /* JADX INFO: renamed from: D */
    private boolean f36913D;

    /* JADX INFO: renamed from: E */
    private int f36914E;

    /* JADX INFO: renamed from: F */
    private int f36915F;

    /* JADX INFO: renamed from: G */
    private int f36916G;

    /* JADX INFO: renamed from: d */
    private volatile boolean f36917d;

    /* JADX INFO: renamed from: e */
    private volatile boolean f36918e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f36919f;

    /* JADX INFO: renamed from: g */
    private volatile boolean f36920g;

    /* JADX INFO: renamed from: h */
    private boolean f36921h;

    /* JADX INFO: renamed from: i */
    private boolean f36922i;

    /* JADX INFO: renamed from: j */
    protected MapController f36923j;

    /* JADX INFO: renamed from: k */
    protected C7671p f36924k;

    /* JADX INFO: renamed from: l */
    protected C7663h f36925l;

    /* JADX INFO: renamed from: m */
    protected C7665j f36926m;

    /* JADX INFO: renamed from: n */
    private LocationOverlay f36927n;

    /* JADX INFO: renamed from: o */
    protected volatile boolean f36928o;

    /* JADX INFO: renamed from: p */
    private boolean f36929p;

    /* JADX INFO: renamed from: q */
    private List<BmLayer> f36930q;

    /* JADX INFO: renamed from: r */
    private List<Overlay> f36931r;

    /* JADX INFO: renamed from: s */
    private int f36932s;

    /* JADX INFO: renamed from: t */
    private int f36933t;

    /* JADX INFO: renamed from: u */
    private HashSet<InterfaceC7668m> f36934u;

    /* JADX INFO: renamed from: v */
    protected boolean f36935v;

    /* JADX INFO: renamed from: w */
    protected C7679x f36936w;

    /* JADX INFO: renamed from: x */
    protected GestureDetector f36937x;

    /* JADX INFO: renamed from: y */
    protected InterfaceC7669n f36938y;

    /* JADX INFO: renamed from: z */
    private boolean f36939z;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapSurfaceView$a */
    public class RunnableC7629a implements Runnable {
        public RunnableC7629a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            MapController mapController = MapSurfaceView.this.f36923j;
            if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
                return;
            }
            baseMap.ShowSatelliteMap(MapSurfaceView.this.f36918e);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapSurfaceView$b */
    public class RunnableC7630b implements Runnable {
        public RunnableC7630b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            MapController mapController = MapSurfaceView.this.f36923j;
            if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
                return;
            }
            baseMap.ShowTrafficMap(MapSurfaceView.this.f36917d);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapSurfaceView$c */
    public class RunnableC7631c implements Runnable {
        public RunnableC7631c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            MapController mapController = MapSurfaceView.this.f36923j;
            if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
                return;
            }
            baseMap.ShowTrafficMap(MapSurfaceView.this.f36917d);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapSurfaceView$d */
    public class RunnableC7632d implements Runnable {
        public RunnableC7632d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            MapController mapController = MapSurfaceView.this.f36923j;
            if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
                return;
            }
            baseMap.ShowStreetRoadMap(MapSurfaceView.this.f36919f);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapSurfaceView$e */
    public class RunnableC7633e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f36944a;

        public RunnableC7633e(boolean z10) {
            this.f36944a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            MapController mapController = MapSurfaceView.this.f36923j;
            if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
                return;
            }
            baseMap.ShowBaseIndoorMap(this.f36944a);
        }
    }

    public MapSurfaceView(Context context) {
        super(context);
        this.f36917d = false;
        this.f36918e = false;
        this.f36919f = false;
        this.f36920g = true;
        this.f36921h = true;
        this.f36922i = true;
        this.f36923j = null;
        this.f36924k = null;
        this.f36925l = null;
        this.f36928o = false;
        this.f36929p = true;
        this.f36930q = new ArrayList();
        this.f36931r = new ArrayList();
        this.f36932s = 0;
        this.f36933t = 0;
        this.f36934u = new HashSet<>();
        this.f36935v = true;
        this.f36939z = true;
        this.f36913D = false;
        this.f36914E = 0;
        this.f36915F = 0;
        this.f36916G = 0;
        f36908b++;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    /* JADX INFO: renamed from: a */
    public void mo40768a(Context context, C7674s.a aVar, boolean z10) {
        super.mo40768a(context, aVar, z10);
        setBackgroundColor(Color.rgb(244, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, 240));
        setPixelFormatTransparent(false);
        this.f36936w = new C7679x();
        this.f36937x = new GestureDetector(context, this.f36936w);
        C7665j c7665j = new C7665j((WeakReference<MapSurfaceView>) new WeakReference(this), this);
        this.f36926m = c7665j;
        setRenderer(c7665j);
        setRenderMode(1);
        this.f36936w.m40926a(new C7635g(this, null));
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("BasicMap surfaceView initView");
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addBmLayer(BmLayer bmLayer) {
        return addBmLayerBelow(0L, bmLayer);
    }

    public synchronized boolean addBmLayerBelow(long j10, BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f36923j;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                synchronized (this) {
                    if (this.f36930q.contains(bmLayer)) {
                        return false;
                    }
                    this.f36930q.add(bmLayer);
                    return baseMap.addBmLayerBelow(j10, bmLayer.getNativeInstance(), 1, 0);
                }
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean addOverlay(Overlay overlay) {
        if (overlay != null) {
            try {
                MapController mapController = this.f36923j;
                if (mapController != null) {
                    AppBaseMap baseMap = mapController.getBaseMap();
                    if (baseMap == null) {
                        return false;
                    }
                    if (overlay instanceof InnerOverlay) {
                        InnerOverlay innerOverlay = (InnerOverlay) overlay;
                        if (innerOverlay.mBaseMap == null) {
                            innerOverlay.mBaseMap = getController().getBaseMap();
                        }
                        if (!innerOverlay.addedToMapView()) {
                            return false;
                        }
                        synchronized (this) {
                            this.f36931r.add(overlay);
                            this.f36924k.m40916a((InnerOverlay) overlay);
                        }
                        return true;
                    }
                    if (!(overlay instanceof ItemizedOverlay)) {
                        return false;
                    }
                    ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
                    long jAddLayer = baseMap.AddLayer(itemizedOverlay.getUpdateType(), 0, "item");
                    overlay.mLayerID = jAddLayer;
                    if (jAddLayer == 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.f36931r.add(overlay);
                        itemizedOverlay.m40735c();
                        baseMap.SetLayersClickable(overlay.mLayerID, true);
                        baseMap.ShowLayers(overlay.mLayerID, true);
                        baseMap.UpdateLayers(overlay.mLayerID);
                    }
                    return true;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return false;
    }

    public void addSimpleOnGestureListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        this.f36936w.m40926a(simpleOnGestureListener);
    }

    public void addStateListener(InterfaceC7668m interfaceC7668m) {
        if (interfaceC7668m != null) {
            this.f36934u.add(interfaceC7668m);
        }
    }

    public void animateTo(MapStatus mapStatus, int i10) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.setMapStatusWithAnimation(mapStatus, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40769b() {
        MapController mapController = this.f36923j;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        m40767a();
    }

    public void beginLocationLayerAnimation() {
        LocationOverlay locationOverlay = this.f36927n;
        if (locationOverlay != null) {
            locationOverlay.beginLocationLayerAnimation();
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public /* bridge */ /* synthetic */ Bitmap captureImageFromSurface(int i10, int i11, int i12, int i13, Object obj, Bitmap.Config config) {
        return super.captureImageFromSurface(i10, i11, i12, i13, obj, config);
    }

    public void clearDefaultLocationLayerData(Bundle bundle) {
        this.f36927n.clearLocationLayerData(bundle);
    }

    public void doCaptureMapView(CaptureMapViewListener captureMapViewListener, Rect rect, Bitmap.Config config) {
        if (rect != null) {
            int i10 = rect.left;
            int i11 = this.f36933t;
            int i12 = rect.bottom;
            int i13 = i11 < i12 ? 0 : i11 - i12;
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (i10 < 0 || i13 < 0 || iWidth <= 0 || iHeight <= 0) {
                return;
            }
            if (iWidth > this.f36932s) {
                iWidth = Math.abs(rect.width()) - (rect.right - this.f36932s);
            }
            int i14 = iWidth;
            if (iHeight > this.f36933t) {
                iHeight = Math.abs(rect.height()) - (rect.bottom - this.f36933t);
            }
            int i15 = iHeight;
            if (i10 > SysOSUtil.getScreenSizeX() || i13 > SysOSUtil.getScreenSizeY()) {
                return;
            }
            this.f36926m.m40902a(captureMapViewListener, i10, i13, i14, i15, config);
            requestRender();
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean enable3D() {
        return true;
    }

    public void forceSetTraffic(boolean z10) {
        if (this.f36923j != null) {
            this.f36917d = z10;
        }
        f36909c.submit(new RunnableC7630b());
    }

    public C4083b getBaseMap() {
        return this.f36910A;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<BmLayer> getBmlayers() {
        return this.f36930q;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapController getController() {
        return this.f36923j;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getCurrentMapStatus() {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            return mapController.getCurrentMapStatus();
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getCurrentZoomLevel() {
        MapController mapController = this.f36923j;
        return mapController != null ? mapController.getCurrentZoomLevel() : LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public /* bridge */ /* synthetic */ int getDebugFlags() {
        return super.getDebugFlags();
    }

    public LocationOverlay getDefaultLocationLay() {
        return this.f36927n;
    }

    public int getFPS() {
        return this.f37207a.getFPS();
    }

    public float getFZoomToBoundF(MapBound mapBound, MapBound mapBound2) {
        if (this.f36923j == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("left", mapBound.leftBottomPt.getIntX());
        bundle.putInt("bottom", mapBound.leftBottomPt.getIntY());
        bundle.putInt("right", mapBound.rightTopPt.getIntX());
        bundle.putInt("top", mapBound.rightTopPt.getIntY());
        Bundle bundle2 = new Bundle();
        bundle2.putInt("left", mapBound2.leftBottomPt.getIntX());
        bundle2.putInt("bottom", mapBound2.leftBottomPt.getIntY());
        bundle2.putInt("right", mapBound2.rightTopPt.getIntX());
        bundle2.putInt("top", mapBound2.rightTopPt.getIntY());
        return this.f36923j.GetFZoomToBoundF(bundle, bundle2);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.GeoBound getGeoRound() {
        MapController mapController = this.f36923j;
        if (mapController == null) {
            return null;
        }
        return mapController.getMapStatus().geoRound;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getLatitudeSpan() {
        MapStatus mapStatus = getMapStatus();
        C7663h c7663h = (C7663h) getProjection();
        MapStatus.WinRound winRound = mapStatus.winRound;
        GeoPoint geoPointFromPixels = c7663h.fromPixels(winRound.left, winRound.top);
        MapStatus.WinRound winRound2 = mapStatus.winRound;
        return (int) Math.abs(geoPointFromPixels.getLatitude() - c7663h.fromPixels(winRound2.right - 1, winRound2.bottom - 1).getLatitude());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getLongitudeSpan() {
        MapStatus mapStatus = getMapStatus();
        C7663h c7663h = (C7663h) getProjection();
        MapStatus.WinRound winRound = mapStatus.winRound;
        GeoPoint geoPointFromPixels = c7663h.fromPixels(winRound.left, winRound.top);
        MapStatus.WinRound winRound2 = mapStatus.winRound;
        return (int) Math.abs(c7663h.fromPixels(winRound2.right - 1, winRound2.bottom - 1).getLongitude() - geoPointFromPixels.getLongitude());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public GeoPoint getMapCenter() {
        MapController mapController = this.f36923j;
        if (mapController == null) {
            return null;
        }
        MapStatus mapStatus = mapController.getMapStatus();
        return new GeoPoint(mapStatus.centerPtY, mapStatus.centerPtX);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getMapRotation() {
        MapController mapController = this.f36923j;
        if (mapController == null) {
            return 0;
        }
        return mapController.getMapStatus().rotation;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getMapStatus() {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            return mapController.getMapStatus();
        }
        return null;
    }

    public MapViewListener getMapViewListener() {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            return mapController.getMapViewListener();
        }
        return null;
    }

    public OnLongPressListener getOnLongPressListener() {
        return this.f36936w.m40925a();
    }

    public synchronized Overlay getOverlay(int i10) {
        if (i10 == 21) {
            return null;
        }
        for (Overlay overlay : this.f36931r) {
            if (overlay.mType == i10) {
                return overlay;
            }
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<Overlay> getOverlays() {
        return this.f36931r;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public double getOverlooking() {
        MapController mapController = this.f36923j;
        if (mapController == null) {
            return 0.0d;
        }
        return mapController.getMapStatus().overlooking;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public Projection getProjection() {
        return this.f36925l;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public /* bridge */ /* synthetic */ InterfaceSurfaceHolderCallback2C7673r getRenderControl() {
        return super.getRenderControl();
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public /* bridge */ /* synthetic */ int getRenderMode() {
        return super.getRenderMode();
    }

    public ExecutorService getSingleThreadPool() {
        return f36909c;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public /* bridge */ /* synthetic */ C7674s.a getViewType() {
        return super.getViewType();
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.WinRound getWinRound() {
        MapController mapController = this.f36923j;
        if (mapController == null) {
            return null;
        }
        return mapController.getMapStatus().winRound;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomLevel() {
        MapController mapController = this.f36923j;
        return mapController != null ? mapController.getZoomLevel() : LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound, int i10, int i11) {
        if (this.f36923j == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("left", mapBound.leftBottomPt.getIntX());
        bundle.putInt("bottom", mapBound.leftBottomPt.getIntY());
        bundle.putInt("right", mapBound.rightTopPt.getIntX());
        bundle.putInt("top", mapBound.rightTopPt.getIntY());
        return this.f36923j.getZoomToBound(bundle, i10, i11);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound, int i10, int i11) {
        if (this.f36923j == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("left", mapBound.leftBottomPt.getIntX());
        bundle.putInt("bottom", mapBound.leftBottomPt.getIntY());
        bundle.putInt("right", mapBound.rightTopPt.getIntX());
        bundle.putInt("top", mapBound.rightTopPt.getIntY());
        return this.f36923j.getZoomToBoundF(bundle);
    }

    public double getZoomUnitsInMeter() {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            return mapController.getZoomUnitsInMeter();
        }
        return 0.0d;
    }

    public boolean inRangeOfView(float f10, float f11) {
        float f12 = 0;
        return f10 >= f12 && f10 <= ((float) this.f36932s) && f11 >= f12 && f11 <= ((float) this.f36933t);
    }

    public synchronized boolean insertOverlay(Overlay overlay, int i10) {
        MapController mapController;
        try {
            if ((overlay instanceof InnerOverlay) && (mapController = this.f36923j) != null) {
                InnerOverlay innerOverlay = (InnerOverlay) overlay;
                if (innerOverlay.mBaseMap == null) {
                    innerOverlay.mBaseMap = mapController.getBaseMap();
                }
                this.f36931r.add(overlay);
                this.f36924k.m40916a(innerOverlay);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isBaseIndoorMap() {
        return this.f36920g;
    }

    public boolean isPredictTraffic() {
        return this.f36914E > 0 || this.f36915F > 0 || this.f36916G > 0;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isSatellite() {
        return this.f36918e;
    }

    public boolean isSetBackgroundDraw() {
        MapController mapController = this.f36923j;
        if (mapController == null) {
            return false;
        }
        return mapController.isSetBackgroundDraw();
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isStreetRoad() {
        return this.f36919f;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isTraffic() {
        return this.f36917d;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t, android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
    }

    public void onBackground(boolean z10) {
        if (z10 || !this.f36922i) {
            MapController mapController = this.f36923j;
            if (mapController != null && mapController.getBaseMap() != null) {
                this.f36923j.getBaseMap().OnBackground();
            }
            this.f36922i = true;
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        super.onDetachedFromWindow();
    }

    public void onForeground(boolean z10) {
        if (z10 || this.f36922i) {
            MapController mapController = this.f36923j;
            if (mapController != null && mapController.getBaseMap() != null) {
                this.f36923j.getBaseMap().OnForeground();
            }
            this.f36922i = false;
            if (this.f37207a.getViewType() == C7674s.a.VULKAN) {
                C7665j c7665j = this.f36926m;
                if (c7665j != null) {
                    c7665j.m40908c();
                }
                super.onResume();
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (this != view || keyEvent.getAction() != 0) {
            return false;
        }
        switch (i10) {
            case 19:
                this.f36923j.scrollBy(0, -50);
                return true;
            case 20:
                this.f36923j.scrollBy(0, 50);
                return true;
            case 21:
                this.f36923j.scrollBy(-50, 0);
                return true;
            case 22:
                this.f36923j.scrollBy(50, 0);
                return true;
            default:
                return false;
        }
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onMapRenderModeChange(int i10) {
        InterfaceC7669n interfaceC7669n;
        if (i10 == 1) {
            requestRender();
            return;
        }
        if (i10 == 0) {
            if (getRenderMode() != 0) {
                setRenderMode(0);
            }
        } else {
            if (i10 != 2 || (interfaceC7669n = this.f36938y) == null) {
                return;
            }
            interfaceC7669n.m40913a();
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public void onPause() {
        if (this.f36921h) {
            return;
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("BasicMap onPause");
        }
        C7665j c7665j = this.f36926m;
        if (c7665j != null) {
            c7665j.m40907b();
        }
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.onPause();
        }
        Iterator<InterfaceC7668m> it = this.f36934u.iterator();
        while (it.hasNext()) {
            it.next().m40912b(this);
        }
        super.onPause();
        this.f36921h = true;
    }

    public void onRecycle() {
        MapController mapController = this.f36923j;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        this.f36923j.getBaseMap().ResetImageRes();
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onRequestRender() {
        requestRender();
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public void onResume() {
        if (this.f36921h) {
            if (OpenLogUtil.isMapLogEnable()) {
                C4077a.m17512a().m17515a("BasicMap onResume isInited = " + this.f36928o);
            }
            if (this.f36928o) {
                C7665j c7665j = this.f36926m;
                if (c7665j != null) {
                    c7665j.m40908c();
                }
                MapController mapController = this.f36923j;
                if (mapController != null) {
                    mapController.onResume();
                }
                Iterator<InterfaceC7668m> it = this.f36934u.iterator();
                while (it.hasNext()) {
                    it.next().m40911a(this);
                }
                setRenderMode(1);
                super.onResume();
                this.f36921h = false;
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f36911B = i10;
        this.f36912C = i11;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    @Override // android.view.View, com.baidu.platform.comapi.map.MapViewInterface
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C4083b c4083b;
        List<InterfaceC7677v> list;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f36913D = false;
        } else if (action == 2) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if ((x10 < LlmConfig.TEMPERATURE_MIN || x10 > this.f36911B || y10 < LlmConfig.TEMPERATURE_MIN || y10 > this.f36912C) && !this.f36913D && (c4083b = this.f36910A) != null && (list = c4083b.f20417v) != null) {
                for (InterfaceC7677v interfaceC7677v : list) {
                    if (interfaceC7677v != null) {
                        interfaceC7677v.mo16706a(this.f36910A.m17707y());
                        this.f36913D = true;
                    }
                }
            }
        }
        MapStatus mapStatus = getMapStatus();
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int x11 = (int) motionEvent.getX(i10);
            int y11 = (int) motionEvent.getY(i10);
            if (mapStatus != null) {
                MapStatus.WinRound winRound = mapStatus.winRound;
                if (x11 < winRound.left || x11 > winRound.right || y11 < winRound.top || y11 > winRound.bottom) {
                    if (motionEvent.getAction() != 262 && motionEvent.getAction() != 6) {
                        return false;
                    }
                }
            } else if (motionEvent.getAction() != 262) {
                continue;
            }
        }
        try {
            GestureDetector gestureDetector = this.f36937x;
            if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            MapController mapController = this.f36923j;
            if (mapController == null || !mapController.handleTouchEvent(motionEvent)) {
                return super.onTouchEvent(motionEvent);
            }
            return true;
        } catch (Exception unused) {
            return super.onTouchEvent(motionEvent);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public /* bridge */ /* synthetic */ void queueEvent(Runnable runnable) {
        super.queueEvent(runnable);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void refresh(Overlay overlay) {
        if (overlay == null || this.f36923j == null) {
            return;
        }
        if (overlay instanceof ItemizedOverlay) {
            ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
            if (itemizedOverlay.m40734b()) {
                int size = itemizedOverlay.getAllItem().size();
                MapController mapController = this.f36923j;
                if (size <= 0) {
                    mapController.getBaseMap().ClearLayer(overlay.mLayerID);
                    this.f36923j.getBaseMap().ShowLayers(overlay.mLayerID, false);
                    this.f36923j.getBaseMap().UpdateLayers(overlay.mLayerID);
                } else {
                    mapController.getBaseMap().ShowLayers(overlay.mLayerID, true);
                    this.f36923j.getBaseMap().UpdateLayers(overlay.mLayerID);
                }
                itemizedOverlay.m40733b(false);
            }
        }
        MapController mapController2 = this.f36923j;
        if (mapController2 == null || mapController2.getBaseMap() == null) {
            return;
        }
        this.f36923j.getBaseMap().UpdateLayers(overlay.mLayerID);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean removeBmLayer(BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f36923j;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                baseMap.removeBmLayer(bmLayer.getNativeInstance());
                synchronized (this) {
                    this.f36930q.remove(bmLayer);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean removeOverlay(Overlay overlay) {
        if (overlay != null) {
            MapController mapController = this.f36923j;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                baseMap.ClearLayer(overlay.mLayerID);
                baseMap.ShowLayers(overlay.mLayerID, false);
                baseMap.UpdateLayers(overlay.mLayerID);
                baseMap.RemoveLayer(overlay.mLayerID);
                synchronized (this) {
                    try {
                        if (overlay instanceof ItemizedOverlay) {
                            this.f36931r.remove(overlay);
                        } else if (overlay instanceof InnerOverlay) {
                            this.f36931r.remove(overlay);
                            this.f36924k.m40917a(overlay);
                        }
                        overlay.mLayerID = 0L;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void removeSimpleOnGestureListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        this.f36936w.m40929b(simpleOnGestureListener);
    }

    public void removeStateListener(InterfaceC7668m interfaceC7668m) {
        if (interfaceC7668m != null) {
            this.f36934u.remove(interfaceC7668m);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public /* bridge */ /* synthetic */ void requestRender() {
        super.requestRender();
    }

    public void saveScreenToLocal(String str, Rect rect) {
        C4083b c4083b = this.f36910A;
        if (c4083b == null || c4083b.m17671i() == null) {
            return;
        }
        String string = null;
        if (rect == null) {
            this.f36910A.m17671i().SaveScreenToLocal(str, null);
            return;
        }
        int i10 = rect.left;
        int i11 = this.f36933t;
        int i12 = rect.bottom;
        int i13 = i11 < i12 ? 0 : i11 - i12;
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (i10 < 0 || i13 < 0 || iWidth <= 0 || iHeight <= 0) {
            return;
        }
        if (iWidth > this.f36932s) {
            iWidth = Math.abs(rect.width()) - (rect.right - this.f36932s);
        }
        if (iHeight > this.f36933t) {
            iHeight = Math.abs(rect.height()) - (rect.bottom - this.f36933t);
        }
        if (i10 > SysOSUtil.getScreenSizeX() || i13 > SysOSUtil.getScreenSizeY()) {
            this.f36910A.m17671i().SaveScreenToLocal(str, null);
            return;
        }
        if (iWidth != 0 && iHeight != 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", i10);
                jSONObject.put("y", i13);
                jSONObject.put("width", iWidth);
                jSONObject.put("height", iHeight);
                string = jSONObject.toString();
            } catch (Exception unused) {
            }
        }
        this.f36910A.m17671i().SaveScreenToLocal(str, string);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setBaseIndoorMap(boolean z10) {
        if (this.f36923j != null) {
            this.f36920g = z10;
        }
        f36909c.submit(new RunnableC7633e(z10));
    }

    public void setBaseMap(C4083b c4083b) {
        this.f36910A = c4083b;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public /* bridge */ /* synthetic */ void setDebugFlags(int i10) {
        super.setDebugFlags(i10);
    }

    public void setDefaultLocationLayerData(List<OverlayLocationData> list) {
        this.f36927n.setLocationLayerData(list);
    }

    public void setFPS(int i10) {
        this.f37207a.setFPS(i10);
    }

    public void setFirstFrameListener(InterfaceC7659d interfaceC7659d) {
        C7665j c7665j = this.f36926m;
        if (c7665j != null) {
            c7665j.m40904a(interfaceC7659d);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setGeoRound(MapStatus.GeoBound geoBound) {
    }

    public void setGestureDetector(GestureDetector gestureDetector) {
        this.f36937x = gestureDetector;
    }

    public boolean setItsPreTime(int i10, int i11, int i12) {
        AppBaseMap baseMap;
        if (this.f36914E == i10 && this.f36915F == i11 && this.f36916G == i12) {
            return true;
        }
        MapController mapController = this.f36923j;
        if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        this.f36914E = i10;
        this.f36915F = i11;
        this.f36916G = i12;
        return baseMap.SetItsPreTime(i10, i11, i12);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapCenter(GeoPoint geoPoint) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.centerPtX = geoPoint.getLongitude();
            mapStatus.centerPtY = geoPoint.getLatitude();
            this.f36923j.setMapStatus(mapStatus);
        }
    }

    public void setMapController(MapController mapController) {
        if (this.f36923j != null) {
            return;
        }
        this.f36923j = mapController;
        this.f36926m.m40905a(mapController.getBaseMap());
        this.f36926m.m40906a(true);
        C7671p c7671p = new C7671p(this.f36923j.getBaseMap());
        this.f36924k = c7671p;
        this.f36923j.setOverlayMapCallBack(c7671p);
        this.f36923j.setMapViewInterface(this);
        m40769b();
        this.f36923j.setMapRenderModeChangeListener(this);
        this.f36928o = true;
        this.f36925l = new C7663h(this.f36923j);
        this.f36936w.m40927a(this.f36923j);
    }

    public void setMapRenderStableListener(InterfaceC7669n interfaceC7669n) {
        this.f36938y = interfaceC7669n;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapStatus(MapStatus mapStatus) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapTo2D(boolean z10) {
    }

    public void setOnLongPressListener(OnLongPressListener onLongPressListener) {
        this.f36936w.m40928a(onLongPressListener);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setOverlooking(int i10) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.overlooking = i10;
            this.f36923j.setMapStatus(mapStatus);
        }
    }

    public void setPixelFormatTransparent(boolean z10) {
        if (z10) {
            getHolder().setFormat(-3);
        } else {
            getHolder().setFormat(-1);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public /* bridge */ /* synthetic */ void setRenderMode(int i10) {
        super.setRenderMode(i10);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    public /* bridge */ /* synthetic */ void setRenderer(SurfaceRenderer surfaceRenderer) {
        super.setRenderer(surfaceRenderer);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setRotation(int i10) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.rotation = i10;
            this.f36923j.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setSatellite(boolean z10) {
        if (this.f36923j != null) {
            this.f36918e = z10;
        }
        f36909c.submit(new RunnableC7629a());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setStreetRoad(boolean z10) {
        if (this.f36923j != null) {
            this.f36919f = z10;
        }
        f36909c.submit(new RunnableC7632d());
    }

    public void setSupBackgroundDraw(boolean z10) {
        MapController mapController = this.f36923j;
        if (mapController == null) {
            return;
        }
        mapController.setSupBackgroundDraw(z10);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setTraffic(boolean z10) {
        if (this.f36917d == z10) {
            return;
        }
        if (this.f36923j != null) {
            this.f36917d = z10;
        }
        f36909c.submit(new RunnableC7631c());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setWinRound(MapStatus.WinRound winRound) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.winRound = winRound;
            this.f36923j.setMapStatus(mapStatus);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012 A[PHI: r0
      0x0012: PHI (r0v6 float) = (r0v2 float), (r0v4 float) binds: [B:6:0x0010, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(float f10) {
        if (this.f36923j == null) {
            return;
        }
        getController().getFocusedBaseIndoorMapInfo();
        float f11 = 4.0f;
        if (f10 < 4.0f) {
            f10 = f11;
        } else {
            f11 = 22;
            if (f10 > f11) {
                f10 = f11;
            }
        }
        MapStatus mapStatus = getMapStatus();
        if (mapStatus != null) {
            mapStatus.level = f10;
            animateTo(mapStatus, 300);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        C7665j c7665j = this.f36926m;
        if (c7665j != null) {
            c7665j.f37188v = i11;
            c7665j.f37189w = i12;
            c7665j.f37190x = 0;
        }
        this.f36932s = i11;
        this.f36933t = i12;
        super.surfaceChanged(surfaceHolder, i10, i11, i12);
        if (this.f36923j != null) {
            MapStatus mapStatus = getMapStatus();
            if (mapStatus != null) {
                MapStatus.WinRound winRound = mapStatus.winRound;
                winRound.left = 0;
                winRound.top = 0;
                winRound.bottom = i12;
                winRound.right = i11;
                if (this.f36929p) {
                    this.f36929p = false;
                    this.f36923j.setMapStatusWithAnimation(mapStatus, 4, 0);
                } else {
                    this.f36923j.setMapStatus(mapStatus, false);
                }
                if (this.f36923j.getMapViewSurfaceListener() != null) {
                    this.f36923j.getMapViewSurfaceListener().onSurfaceChanged(i11, i12);
                }
            }
            MapStatus mapStatus2 = getMapStatus();
            MapStatus.WinRound winRound2 = mapStatus2.winRound;
            int iAbs = Math.abs(winRound2.right - winRound2.left);
            MapStatus.WinRound winRound3 = mapStatus2.winRound;
            int iAbs2 = Math.abs(winRound3.bottom - winRound3.top);
            if (OpenLogUtil.isMapLogEnable()) {
                C4077a.m17512a().m17515a("MapSurfaceView winRoundWidth = " + iAbs + ";winRoundHeight = " + iAbs2 + ";mWidth = " + this.f36932s + ";mHeight = " + this.f36933t);
            }
            if (iAbs > 0 && iAbs2 > 0) {
                this.f36932s = iAbs;
                this.f36933t = iAbs2;
            }
            this.f36923j.setScreenSize(this.f36932s, this.f36933t);
            if (this.f36923j.isNaviMode() && this.f36923j.getNaviMapViewListener() != null) {
                this.f36923j.getNaviMapViewListener().resizeScreen(i11, i12);
            }
        }
        C4083b c4083b = this.f36910A;
        if (c4083b != null) {
            c4083b.m17645b(this.f36932s, this.f36933t);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        super.surfaceCreated(surfaceHolder);
        if (surfaceHolder == null || surfaceHolder.getSurface().isValid()) {
            return;
        }
        surfaceDestroyed(surfaceHolder);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        super.surfaceDestroyed(surfaceHolder);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t, android.view.SurfaceHolder.Callback2
    @Deprecated
    public /* bridge */ /* synthetic */ void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        super.surfaceRedrawNeeded(surfaceHolder);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t, android.view.SurfaceHolder.Callback2
    @TargetApi(26)
    public /* bridge */ /* synthetic */ void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        super.surfaceRedrawNeededAsync(surfaceHolder, runnable);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean switchOverlay(Overlay overlay, Overlay overlay2) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || overlay2 == null || (mapController = this.f36923j) == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        return baseMap.SwitchLayer(overlay.mLayerID, overlay2.mLayerID);
    }

    public void unInit() {
        C4083b c4083b = this.f36910A;
        if (c4083b != null) {
            List<InterfaceC7677v> list = c4083b.f20417v;
            if (list != null) {
                for (InterfaceC7677v interfaceC7677v : list) {
                    if (interfaceC7677v != null) {
                        interfaceC7677v.mo16704a();
                    }
                }
            }
            this.f36910A.m17669h();
            this.f36910A = null;
        }
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.unInit();
        }
        this.f36923j = null;
        C7671p c7671p = this.f36924k;
        if (c7671p != null) {
            c7671p.m40915a();
        }
        this.f36924k = null;
        this.f36925l = null;
        this.f36926m = null;
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("BasicMap surfaceView unInit");
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapSurfaceView$g */
    public class C7635g extends GestureDetector.SimpleOnGestureListener {
        private C7635g() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            GeoPoint geoPointFromPixels;
            BmDrawItem bmDrawItemM40475a;
            List<InterfaceC7677v> list;
            super.onLongPress(motionEvent);
            MapController mapController = MapSurfaceView.this.f36923j;
            if (mapController == null || mapController.getBaseMap() == null) {
                return;
            }
            MapController mapController2 = MapSurfaceView.this.f36923j;
            if (mapController2.mIsMapLoadFinish) {
                String strGetNearlyObjID = mapController2.getBaseMap().GetNearlyObjID(-1L, (int) motionEvent.getX(), (int) motionEvent.getY(), MapSurfaceView.this.f36923j.nearlyRadius);
                if (strGetNearlyObjID != null && !strGetNearlyObjID.equals("")) {
                    MapSurfaceView mapSurfaceView = MapSurfaceView.this;
                    if (mapSurfaceView.f36923j.mListeners != null) {
                        geoPointFromPixels = mapSurfaceView.getProjection() != null ? MapSurfaceView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                        for (InterfaceC7677v interfaceC7677v : MapSurfaceView.this.f36923j.mListeners) {
                            if (interfaceC7677v != null) {
                                if (interfaceC7677v.mo16715a(strGetNearlyObjID)) {
                                    MapSurfaceView.this.f36923j.mHasMapObjDraging = true;
                                } else if (geoPointFromPixels != null) {
                                    interfaceC7677v.mo16726d(geoPointFromPixels);
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                if (OverlayUtil.isOverlayUpgrade() && MapSurfaceView.this.f36930q != null && !MapSurfaceView.this.f36930q.isEmpty() && (bmDrawItemM40475a = ((BmLayer) MapSurfaceView.this.f36930q.get(0)).m40475a((int) motionEvent.getX(), (int) motionEvent.getY(), MapSurfaceView.this.f36923j.nearlyRadius)) != null && (list = MapSurfaceView.this.f36923j.mListeners) != null) {
                    for (InterfaceC7677v interfaceC7677v2 : list) {
                        if (interfaceC7677v2 != null && interfaceC7677v2.mo16714a(bmDrawItemM40475a)) {
                            MapSurfaceView.this.f36923j.mHasBmDrawItemDraging = true;
                        }
                    }
                }
                MapSurfaceView mapSurfaceView2 = MapSurfaceView.this;
                if (mapSurfaceView2.f36923j.mListeners != null) {
                    geoPointFromPixels = mapSurfaceView2.getProjection() != null ? MapSurfaceView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                    if (geoPointFromPixels == null) {
                        return;
                    }
                    for (InterfaceC7677v interfaceC7677v3 : MapSurfaceView.this.f36923j.mListeners) {
                        if (interfaceC7677v3 != null) {
                            interfaceC7677v3.mo16726d(geoPointFromPixels);
                        }
                    }
                }
            }
        }

        public /* synthetic */ C7635g(MapSurfaceView mapSurfaceView, RunnableC7629a runnableC7629a) {
            this();
        }
    }

    public void animateTo(MapStatus mapStatus, int i10, int i11) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.setMapStatusWithAnimation(mapStatus, i10, i11);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapSurfaceView$f */
    public class C7634f implements C7660e.g {

        /* JADX INFO: renamed from: a */
        private int f36946a;

        private C7634f() {
            this.f36946a = 12440;
        }

        /* JADX INFO: renamed from: a */
        private String m40770a(int i10) {
            switch (i10) {
                case 12288:
                    return "EGL_SUCCESS";
                case 12289:
                    return "EGL_NOT_INITIALIZED";
                case 12290:
                    return "EGL_BAD_ACCESS";
                case 12291:
                    return "EGL_BAD_ALLOC";
                case 12292:
                    return "EGL_BAD_ATTRIBUTE";
                case 12293:
                    return "EGL_BAD_CONFIG";
                case 12294:
                    return "EGL_BAD_CONTEXT";
                case ErrorCode.SUB_ERR_SEND_TIMEOUT /* 12295 */:
                    return "EGL_BAD_CURRENT_SURFACE";
                case ErrorCode.SUB_ERR_RESPONSE_BAD_STATUS /* 12296 */:
                    return "EGL_BAD_DISPLAY";
                case 12297:
                    return "EGL_BAD_MATCH";
                case ErrorCode.SUB_ERR_RESPONSE_BAD_RESULT /* 12298 */:
                    return "EGL_BAD_NATIVE_PIXMAP";
                case ErrorCode.SUB_ERR_WAITING_COMMAND_TIMEOUT /* 12299 */:
                    return "EGL_BAD_NATIVE_WINDOW";
                case 12300:
                    return "EGL_BAD_PARAMETER";
                case 12301:
                    return "EGL_BAD_SURFACE";
                case 12302:
                    return "EGL_CONTEXT_LOST";
                default:
                    return m40771b(i10);
            }
        }

        /* JADX INFO: renamed from: b */
        private String m40771b(int i10) {
            return "0x" + Integer.toHexString(i10);
        }

        @Override // com.baidu.platform.comapi.map.C7660e.g
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{this.f36946a, 2, 12344});
        }

        @Override // com.baidu.platform.comapi.map.C7660e.g
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (eGLContext != null && eGLDisplay != null) {
                EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
                if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                    Log.e("MapContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
                    m40773b("eglDestroyContex", egl10.eglGetError());
                }
            }
            MapSurfaceView.this.onRecycle();
        }

        public /* synthetic */ C7634f(MapSurfaceView mapSurfaceView, RunnableC7629a runnableC7629a) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public void m40773b(String str, int i10) {
            throw new RuntimeException(m40772a(str, i10));
        }

        /* JADX INFO: renamed from: a */
        public String m40772a(String str, int i10) {
            return str + " failed: " + m40770a(i10);
        }
    }

    public void onBackground() {
        onBackground(false);
    }

    public synchronized Overlay getOverlay(Class<?> cls) {
        for (Overlay overlay : this.f36931r) {
            if (overlay.getClass() == cls) {
                return overlay;
            }
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(int i10) {
        setZoomLevel(i10);
    }

    public void onForeground() {
        onForeground(false);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addBmLayerBelow(Overlay overlay, BmLayer bmLayer) {
        if (overlay != null) {
            return addBmLayerBelow(overlay.mLayerID, bmLayer);
        }
        return addBmLayerBelow(0L, bmLayer);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound) {
        com.baidu.platform.comapi.util.SysOSUtil sysOSUtil = com.baidu.platform.comapi.util.SysOSUtil.getInstance();
        return getZoomToBound(mapBound, sysOSUtil.getScreenWidth(), sysOSUtil.getScreenHeight());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound) {
        com.baidu.platform.comapi.util.SysOSUtil sysOSUtil = com.baidu.platform.comapi.util.SysOSUtil.getInstance();
        return getZoomToBoundF(mapBound, sysOSUtil.getScreenWidth(), sysOSUtil.getScreenHeight());
    }

    public MapSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f36917d = false;
        this.f36918e = false;
        this.f36919f = false;
        this.f36920g = true;
        this.f36921h = true;
        this.f36922i = true;
        this.f36923j = null;
        this.f36924k = null;
        this.f36925l = null;
        this.f36928o = false;
        this.f36929p = true;
        this.f36930q = new ArrayList();
        this.f36931r = new ArrayList();
        this.f36932s = 0;
        this.f36933t = 0;
        this.f36934u = new HashSet<>();
        this.f36935v = true;
        this.f36939z = true;
        this.f36913D = false;
        this.f36914E = 0;
        this.f36915F = 0;
        this.f36916G = 0;
        f36908b++;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C7675t
    /* JADX INFO: renamed from: a */
    public InterfaceSurfaceHolderCallback2C7673r mo40766a(C7674s.a aVar, boolean z10, Context context) {
        InterfaceSurfaceHolderCallback2C7673r interfaceSurfaceHolderCallback2C7673rMo40766a = super.mo40766a(aVar, z10, context);
        if (interfaceSurfaceHolderCallback2C7673rMo40766a instanceof C7660e) {
            C7660e c7660e = (C7660e) interfaceSurfaceHolderCallback2C7673rMo40766a;
            if (this.f36939z) {
                c7660e.m40850a(new C7634f(this, null));
            }
        }
        return interfaceSurfaceHolderCallback2C7673rMo40766a;
    }

    /* JADX INFO: renamed from: a */
    public void m40767a() {
        MapController mapController = this.f36923j;
        if (mapController == null || mapController.getBaseMap() == null || this.f36924k == null) {
            return;
        }
        this.f36931r.clear();
        this.f36924k.m40915a();
    }

    public MapSurfaceView(Context context, C7674s.a aVar) {
        super(context, aVar);
        this.f36917d = false;
        this.f36918e = false;
        this.f36919f = false;
        this.f36920g = true;
        this.f36921h = true;
        this.f36922i = true;
        this.f36923j = null;
        this.f36924k = null;
        this.f36925l = null;
        this.f36928o = false;
        this.f36929p = true;
        this.f36930q = new ArrayList();
        this.f36931r = new ArrayList();
        this.f36932s = 0;
        this.f36933t = 0;
        this.f36934u = new HashSet<>();
        this.f36935v = true;
        this.f36939z = true;
        this.f36913D = false;
        this.f36914E = 0;
        this.f36915F = 0;
        this.f36916G = 0;
        f36908b++;
    }

    public void doCaptureMapView(CaptureMapViewListener captureMapViewListener, int i10, int i11, Bitmap.Config config) {
        this.f36926m.m40903a(captureMapViewListener, i10, i11, config);
    }

    public void doCaptureMapView(CaptureMapViewListener captureMapViewListener, int i10, int i11) {
        this.f36926m.m40901a(captureMapViewListener, i10, i11);
    }

    public MapSurfaceView(Context context, C7674s.a aVar, boolean z10) {
        super(context, aVar, z10);
        this.f36917d = false;
        this.f36918e = false;
        this.f36919f = false;
        this.f36920g = true;
        this.f36921h = true;
        this.f36922i = true;
        this.f36923j = null;
        this.f36924k = null;
        this.f36925l = null;
        this.f36928o = false;
        this.f36929p = true;
        this.f36930q = new ArrayList();
        this.f36931r = new ArrayList();
        this.f36932s = 0;
        this.f36933t = 0;
        this.f36934u = new HashSet<>();
        this.f36935v = true;
        this.f36939z = true;
        this.f36913D = false;
        this.f36914E = 0;
        this.f36915F = 0;
        this.f36916G = 0;
        f36908b++;
    }

    public MapSurfaceView(Context context, boolean z10) {
        super(context, z10);
        this.f36917d = false;
        this.f36918e = false;
        this.f36919f = false;
        this.f36920g = true;
        this.f36921h = true;
        this.f36922i = true;
        this.f36923j = null;
        this.f36924k = null;
        this.f36925l = null;
        this.f36928o = false;
        this.f36929p = true;
        this.f36930q = new ArrayList();
        this.f36931r = new ArrayList();
        this.f36932s = 0;
        this.f36933t = 0;
        this.f36934u = new HashSet<>();
        this.f36935v = true;
        this.f36939z = true;
        this.f36913D = false;
        this.f36914E = 0;
        this.f36915F = 0;
        this.f36916G = 0;
        f36908b++;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void saveScreenToLocal(String str) {
        MapController mapController = this.f36923j;
        if (mapController != null) {
            mapController.saveScreenToLocal(str);
        }
    }
}
