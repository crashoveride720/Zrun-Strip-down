package com.baidu.platform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4077a;
import com.baidu.mapsdkplatform.comapi.map.C4083b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.MapBound;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes3.dex */
public class MapTextureView extends GLTextureView implements MapRenderModeChangeListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, MapViewInterface, InterfaceC7676u {

    /* JADX INFO: renamed from: A */
    private boolean f36949A;

    /* JADX INFO: renamed from: B */
    private InterfaceC7639d f36950B;

    /* JADX INFO: renamed from: C */
    private float f36951C;

    /* JADX INFO: renamed from: D */
    private float f36952D;

    /* JADX INFO: renamed from: E */
    private boolean f36953E;

    /* JADX INFO: renamed from: o */
    protected C4083b f36954o;

    /* JADX INFO: renamed from: p */
    protected MapController f36955p;

    /* JADX INFO: renamed from: q */
    protected C7671p f36956q;

    /* JADX INFO: renamed from: r */
    protected C7663h f36957r;

    /* JADX INFO: renamed from: s */
    protected C7665j f36958s;

    /* JADX INFO: renamed from: t */
    int f36959t;

    /* JADX INFO: renamed from: u */
    int f36960u;

    /* JADX INFO: renamed from: v */
    private List<BmLayer> f36961v;

    /* JADX INFO: renamed from: w */
    protected List<Overlay> f36962w;

    /* JADX INFO: renamed from: x */
    protected InterfaceC7669n f36963x;

    /* JADX INFO: renamed from: y */
    protected C7679x f36964y;

    /* JADX INFO: renamed from: z */
    protected GestureDetector f36965z;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapTextureView$c */
    public class C7638c extends GestureDetector.SimpleOnGestureListener {
        private C7638c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            GeoPoint geoPointFromPixels;
            super.onLongPress(motionEvent);
            MapController mapController = MapTextureView.this.f36955p;
            if (mapController == null || mapController.getBaseMap() == null) {
                return;
            }
            MapController mapController2 = MapTextureView.this.f36955p;
            if (mapController2.mIsMapLoadFinish) {
                String strGetNearlyObjID = mapController2.getBaseMap().GetNearlyObjID(-1L, (int) motionEvent.getX(), (int) motionEvent.getY(), MapTextureView.this.f36955p.nearlyRadius);
                if (strGetNearlyObjID == null || strGetNearlyObjID.equals("")) {
                    MapTextureView mapTextureView = MapTextureView.this;
                    if (mapTextureView.f36955p.mListeners != null) {
                        geoPointFromPixels = mapTextureView.getProjection() != null ? MapTextureView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                        if (geoPointFromPixels == null) {
                            return;
                        }
                        for (InterfaceC7677v interfaceC7677v : MapTextureView.this.f36955p.mListeners) {
                            if (interfaceC7677v != null) {
                                interfaceC7677v.mo16726d(geoPointFromPixels);
                            }
                        }
                        return;
                    }
                    return;
                }
                MapTextureView mapTextureView2 = MapTextureView.this;
                if (mapTextureView2.f36955p.mListeners != null) {
                    geoPointFromPixels = mapTextureView2.getProjection() != null ? MapTextureView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                    for (InterfaceC7677v interfaceC7677v2 : MapTextureView.this.f36955p.mListeners) {
                        if (interfaceC7677v2 != null) {
                            if (interfaceC7677v2.mo16715a(strGetNearlyObjID)) {
                                MapTextureView.this.f36955p.mHasMapObjDraging = true;
                            } else if (geoPointFromPixels != null) {
                                interfaceC7677v2.mo16726d(geoPointFromPixels);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapTextureView$d */
    public interface InterfaceC7639d {
        /* JADX INFO: renamed from: a */
        void m40782a(int i10);
    }

    public MapTextureView(Context context) {
        super(context);
        this.f36955p = null;
        this.f36956q = null;
        this.f36957r = null;
        this.f36958s = null;
        this.f36961v = new ArrayList();
        this.f36962w = new ArrayList();
        this.f36949A = true;
        this.f36953E = false;
        m40774a(context);
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m40775a(long j10, BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f36955p;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                synchronized (this) {
                    if (this.f36961v.contains(bmLayer)) {
                        return false;
                    }
                    this.f36961v.add(bmLayer);
                    return baseMap.addBmLayerBelow(j10, bmLayer.getNativeInstance(), 1, 0);
                }
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addBmLayer(BmLayer bmLayer) {
        return m40775a(0L, bmLayer);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addBmLayerBelow(Overlay overlay, BmLayer bmLayer) {
        return overlay != null ? m40775a(overlay.mLayerID, bmLayer) : m40775a(0L, bmLayer);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addOverlay(Overlay overlay) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || (mapController = this.f36955p) == null || (baseMap = mapController.getBaseMap()) == null) {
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
            this.f36962w.add(overlay);
            this.f36956q.m40916a(innerOverlay);
            return true;
        }
        if (overlay instanceof ItemizedOverlay) {
            ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
            long jAddLayer = baseMap.AddLayer(itemizedOverlay.getUpdateType(), 0, "item");
            overlay.mLayerID = jAddLayer;
            if (jAddLayer == 0) {
                return false;
            }
            this.f36962w.add(overlay);
            itemizedOverlay.m40735c();
            baseMap.SetLayersClickable(overlay.mLayerID, true);
            baseMap.ShowLayers(overlay.mLayerID, true);
            baseMap.UpdateLayers(overlay.mLayerID);
            return true;
        }
        return false;
    }

    public void animateTo(MapStatus mapStatus, int i10) {
        MapController mapController = this.f36955p;
        if (mapController != null) {
            mapController.setMapStatusWithAnimation(mapStatus, i10);
        }
    }

    public void attachBaseMapController(MapController mapController) {
        C7665j c7665j = new C7665j(this, this);
        this.f36958s = c7665j;
        this.f36955p = mapController;
        c7665j.m40905a(mapController.getBaseMap());
        setEGLContextFactory(new C7637b());
        setRenderer(this.f36958s);
        setRenderMode(0);
        this.f36958s.m40906a(true);
        setPreserveEGLContextOnPause(true);
        C7671p c7671p = new C7671p(this.f36955p.getBaseMap());
        this.f36956q = c7671p;
        this.f36955p.setOverlayMapCallBack(c7671p);
        this.f36955p.setMapViewInterface(this);
        m40777e();
        this.f36955p.setMapRenderModeChangeListener(this);
        this.f36957r = new C7663h(this.f36955p);
        this.f36964y.m40927a(this.f36955p);
    }

    /* JADX INFO: renamed from: d */
    public void m40776d() {
        MapController mapController = this.f36955p;
        if (mapController == null || mapController.getBaseMap() == null || this.f36956q == null) {
            return;
        }
        this.f36962w.clear();
        this.f36956q.m40915a();
    }

    public void destroyForMultiViews() {
        MapController mapController = this.f36955p;
        if (mapController != null) {
            mapController.unInitForMultiTextureView();
            this.f36955p = null;
        }
        C7671p c7671p = this.f36956q;
        if (c7671p != null) {
            c7671p.m40915a();
            this.f36956q = null;
        }
        this.f36957r = null;
    }

    public void doCaptureMapView(CaptureMapViewListener captureMapViewListener, Rect rect, Bitmap.Config config) {
        if (rect != null) {
            int i10 = rect.left;
            int i11 = this.f36960u;
            int i12 = rect.bottom;
            int i13 = i11 < i12 ? 0 : i11 - i12;
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (i10 < 0 || i13 < 0 || iWidth <= 0 || iHeight <= 0) {
                return;
            }
            if (iWidth > this.f36959t) {
                iWidth = Math.abs(rect.width()) - (rect.right - this.f36959t);
            }
            int i14 = iWidth;
            if (iHeight > this.f36960u) {
                iHeight = Math.abs(rect.height()) - (rect.bottom - this.f36960u);
            }
            int i15 = iHeight;
            if (i10 > SysOSUtil.getScreenSizeX() || i13 > SysOSUtil.getScreenSizeY()) {
                return;
            }
            this.f36958s.m40902a(captureMapViewListener, i10, i13, i14, i15, config);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m40777e() {
        MapController mapController = this.f36955p;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        m40776d();
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean enable3D() {
        return false;
    }

    public C4083b getBaseMap() {
        return this.f36954o;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<BmLayer> getBmlayers() {
        return this.f36961v;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapController getController() {
        return this.f36955p;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getCurrentMapStatus() {
        MapController mapController = this.f36955p;
        if (mapController != null) {
            return mapController.getCurrentMapStatus();
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getCurrentZoomLevel() {
        MapController mapController = this.f36955p;
        return mapController != null ? mapController.getCurrentZoomLevel() : LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.GeoBound getGeoRound() {
        MapController mapController = this.f36955p;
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
        MapController mapController = this.f36955p;
        if (mapController == null) {
            return null;
        }
        MapStatus mapStatus = mapController.getMapStatus();
        return new GeoPoint(mapStatus.centerPtY, mapStatus.centerPtX);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getMapRotation() {
        MapController mapController = this.f36955p;
        if (mapController == null) {
            return 0;
        }
        return mapController.getMapStatus().rotation;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getMapStatus() {
        MapController mapController = this.f36955p;
        if (mapController != null) {
            return mapController.getMapStatus();
        }
        return null;
    }

    public synchronized Overlay getOverlay(Class<?> cls) {
        for (Overlay overlay : this.f36962w) {
            if (overlay.getClass() == cls) {
                return overlay;
            }
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<Overlay> getOverlays() {
        return this.f36962w;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public double getOverlooking() {
        MapController mapController = this.f36955p;
        if (mapController == null) {
            return 0.0d;
        }
        return mapController.getMapStatus().overlooking;
    }

    public Overlay getPopupOverlay() {
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public Projection getProjection() {
        return this.f36957r;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.WinRound getWinRound() {
        MapController mapController = this.f36955p;
        if (mapController == null) {
            return null;
        }
        return mapController.getMapStatus().winRound;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomLevel() {
        MapController mapController = this.f36955p;
        return mapController != null ? mapController.getZoomLevel() : LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound, int i10, int i11) {
        if (this.f36955p == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("left", mapBound.leftBottomPt.getIntX());
        bundle.putInt("bottom", mapBound.leftBottomPt.getIntY());
        bundle.putInt("right", mapBound.rightTopPt.getIntX());
        bundle.putInt("top", mapBound.rightTopPt.getIntY());
        return this.f36955p.getZoomToBound(bundle, i10, i11);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound, int i10, int i11) {
        if (this.f36955p == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("left", mapBound.leftBottomPt.getIntX());
        bundle.putInt("bottom", mapBound.leftBottomPt.getIntY());
        bundle.putInt("right", mapBound.rightTopPt.getIntX());
        bundle.putInt("top", mapBound.rightTopPt.getIntY());
        return this.f36955p.getZoomToBoundF(bundle);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isBaseIndoorMap() {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isSatellite() {
        return false;
    }

    public boolean isSetBackgroundDraw() {
        MapController mapController = this.f36955p;
        if (mapController == null) {
            return false;
        }
        return mapController.isSetBackgroundDraw();
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isStreetRoad() {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isTraffic() {
        return false;
    }

    public void listenMapRenderMessage(InterfaceC7639d interfaceC7639d) {
        this.f36950B = interfaceC7639d;
    }

    public void onBackground(boolean z10) {
        if (z10 || !this.f36949A) {
            MapController mapController = this.f36955p;
            if (mapController != null && mapController.getBaseMap() != null) {
                this.f36955p.getBaseMap().OnBackground();
            }
            this.f36949A = true;
        }
    }

    public void onDestroy() {
        C4083b c4083b = this.f36954o;
        if (c4083b != null) {
            List<InterfaceC7677v> list = c4083b.f20417v;
            if (list != null) {
                for (InterfaceC7677v interfaceC7677v : list) {
                    if (interfaceC7677v != null) {
                        interfaceC7677v.mo16704a();
                    }
                }
            }
            this.f36954o.m17669h();
            this.f36954o = null;
        }
        this.f36955p.unInit();
        this.f36955p = null;
        this.f36956q.m40915a();
        this.f36956q = null;
        this.f36957r = null;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        return false;
    }

    public void onForeground(boolean z10) {
        if (z10 || this.f36949A) {
            MapController mapController = this.f36955p;
            if (mapController != null && mapController.getBaseMap() != null) {
                this.f36955p.getBaseMap().OnForeground();
            }
            this.f36949A = false;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        GeoPoint geoPointFromPixels;
        MapController mapController = this.f36955p;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        MapController mapController2 = this.f36955p;
        if (mapController2.mIsMapLoadFinish) {
            String strGetNearlyObjID = mapController2.getBaseMap().GetNearlyObjID(-1L, (int) motionEvent.getX(), (int) motionEvent.getY(), this.f36955p.nearlyRadius);
            if (strGetNearlyObjID == null || strGetNearlyObjID.equals("")) {
                if (this.f36955p.mListeners != null) {
                    geoPointFromPixels = getProjection() != null ? getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                    if (geoPointFromPixels == null) {
                        return;
                    }
                    for (InterfaceC7677v interfaceC7677v : this.f36955p.mListeners) {
                        if (interfaceC7677v != null) {
                            interfaceC7677v.mo16726d(geoPointFromPixels);
                        }
                    }
                    return;
                }
                return;
            }
            if (this.f36955p.mListeners != null) {
                geoPointFromPixels = getProjection() != null ? getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                for (InterfaceC7677v interfaceC7677v2 : this.f36955p.mListeners) {
                    if (interfaceC7677v2 != null) {
                        if (interfaceC7677v2.mo16715a(strGetNearlyObjID)) {
                            this.f36955p.mHasMapObjDraging = true;
                        } else if (geoPointFromPixels != null) {
                            interfaceC7677v2.mo16726d(geoPointFromPixels);
                        }
                    }
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onMapRenderModeChange(int i10) {
        InterfaceC7669n interfaceC7669n;
        InterfaceC7639d interfaceC7639d = this.f36950B;
        if (interfaceC7639d != null) {
            interfaceC7639d.m40782a(i10);
        }
        if (i10 == 1) {
            requestRender();
            return;
        }
        if (i10 == 0) {
            if (getRenderMode() != 0) {
                setRenderMode(0);
            }
        } else {
            if (i10 != 2 || (interfaceC7669n = this.f36963x) == null) {
                return;
            }
            interfaceC7669n.m40913a();
        }
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void onPause() {
        MapController mapController = this.f36955p;
        if (mapController != null && mapController.getBaseMap() != null) {
            this.f36955p.getBaseMap().OnPause();
        }
        super.onPause();
    }

    public void onRecycle() {
        MapController mapController = this.f36955p;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        this.f36955p.getBaseMap().ResetImageRes();
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onRequestRender() {
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void onResume() {
        MapController mapController = this.f36955p;
        if (mapController != null && mapController.getBaseMap() != null) {
            this.f36955p.getBaseMap().OnResume();
        }
        super.onResume();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f36951C = i10;
        this.f36952D = i11;
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        super.onSurfaceTextureAvailable(surfaceTexture, i10, i11);
        this.f36959t = i10;
        this.f36960u = i11;
        MapController mapController = this.f36955p;
        if (mapController != null) {
            if (mapController.getMapViewSurfaceListener() != null) {
                this.f36955p.getMapViewSurfaceListener().onSurfaceChanged(i10, i11);
            }
            MapStatus mapStatus = getMapStatus();
            MapStatus.WinRound winRound = mapStatus.winRound;
            this.f36959t = Math.abs(winRound.right - winRound.left);
            MapStatus.WinRound winRound2 = mapStatus.winRound;
            this.f36960u = Math.abs(winRound2.bottom - winRound2.top);
        }
        C4083b c4083b = this.f36954o;
        if (c4083b != null) {
            c4083b.m17645b(this.f36959t, this.f36960u);
        }
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        super.onSurfaceTextureDestroyed(surfaceTexture);
        return true;
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        super.onSurfaceTextureSizeChanged(surfaceTexture, i10, i11);
        this.f36959t = i10;
        this.f36960u = i11;
        C7665j c7665j = this.f36958s;
        c7665j.f37188v = i10;
        c7665j.f37189w = i11;
        c7665j.f37190x = 0;
        if (this.f36955p != null) {
            MapStatus mapStatus = getMapStatus();
            MapStatus.WinRound winRound = mapStatus.winRound;
            winRound.left = 0;
            winRound.top = 0;
            winRound.bottom = i11;
            winRound.right = i10;
            this.f36955p.setMapStatusWithAnimation(mapStatus, 4, 0);
            if (this.f36955p.getMapViewSurfaceListener() != null) {
                this.f36955p.getMapViewSurfaceListener().onSurfaceChanged(i10, i11);
            }
            MapStatus mapStatus2 = getMapStatus();
            MapStatus.WinRound winRound2 = mapStatus2.winRound;
            int iAbs = Math.abs(winRound2.right - winRound2.left);
            MapStatus.WinRound winRound3 = mapStatus2.winRound;
            int iAbs2 = Math.abs(winRound3.bottom - winRound3.top);
            if (OpenLogUtil.isMapLogEnable()) {
                C4077a.m17512a().m17515a("MapTextureView winRoundWidth = " + iAbs + ";winRoundHeight = " + iAbs2 + ";mWidth = " + this.f36959t + ";mHeight = " + this.f36960u);
            }
            if (iAbs > 0 && iAbs2 > 0) {
                this.f36959t = iAbs;
                this.f36960u = iAbs2;
            }
            this.f36955p.setScreenSize(this.f36959t, this.f36960u);
        }
        C4083b c4083b = this.f36954o;
        if (c4083b != null) {
            c4083b.m17645b(this.f36959t, this.f36960u);
        }
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        super.onSurfaceTextureUpdated(surfaceTexture);
    }

    @Override // android.view.View, com.baidu.platform.comapi.map.MapViewInterface
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C4083b c4083b;
        List<InterfaceC7677v> list;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f36953E = false;
        } else if (action == 2) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if ((x10 < LlmConfig.TEMPERATURE_MIN || x10 > this.f36951C || y10 < LlmConfig.TEMPERATURE_MIN || y10 > this.f36952D) && !this.f36953E && (c4083b = this.f36954o) != null && (list = c4083b.f20417v) != null) {
                for (InterfaceC7677v interfaceC7677v : list) {
                    if (interfaceC7677v != null) {
                        interfaceC7677v.mo16706a(this.f36954o.m17707y());
                        this.f36953E = true;
                    }
                }
            }
        }
        MapStatus mapStatus = getMapStatus();
        if (mapStatus == null) {
            return false;
        }
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int x11 = (int) motionEvent.getX(i10);
            int y11 = (int) motionEvent.getY(i10);
            MapStatus.WinRound winRound = mapStatus.winRound;
            if (x11 < winRound.left || x11 > winRound.right || y11 < winRound.top || y11 > winRound.bottom) {
                return false;
            }
        }
        try {
            GestureDetector gestureDetector = this.f36965z;
            if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            MapController mapController = this.f36955p;
            if (mapController == null || !mapController.handleTouchEvent(motionEvent)) {
                return super.onTouchEvent(motionEvent);
            }
            return true;
        } catch (Exception unused) {
            return super.onTouchEvent(motionEvent);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void refresh(Overlay overlay) {
        if (overlay == null || this.f36955p == null) {
            return;
        }
        if (overlay instanceof ItemizedOverlay) {
            ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
            if (itemizedOverlay.m40734b()) {
                int size = itemizedOverlay.getAllItem().size();
                MapController mapController = this.f36955p;
                if (size <= 0) {
                    mapController.getBaseMap().ClearLayer(overlay.mLayerID);
                    this.f36955p.getBaseMap().ShowLayers(overlay.mLayerID, false);
                    this.f36955p.getBaseMap().UpdateLayers(overlay.mLayerID);
                } else {
                    mapController.getBaseMap().ShowLayers(overlay.mLayerID, true);
                    this.f36955p.getBaseMap().UpdateLayers(overlay.mLayerID);
                }
                itemizedOverlay.m40733b(false);
            }
        }
        MapController mapController2 = this.f36955p;
        if (mapController2 == null || mapController2.getBaseMap() == null) {
            return;
        }
        this.f36955p.getBaseMap().UpdateLayers(overlay.mLayerID);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean removeBmLayer(BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f36955p;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                baseMap.removeBmLayer(bmLayer.getNativeInstance());
                synchronized (this) {
                    this.f36961v.remove(bmLayer);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean removeOverlay(Overlay overlay) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || (mapController = this.f36955p) == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        baseMap.ClearLayer(overlay.mLayerID);
        baseMap.ShowLayers(overlay.mLayerID, false);
        baseMap.UpdateLayers(overlay.mLayerID);
        baseMap.RemoveLayer(overlay.mLayerID);
        if (overlay instanceof ItemizedOverlay) {
            this.f36962w.remove(overlay);
        } else if (overlay instanceof InnerOverlay) {
            this.f36962w.remove(overlay);
            this.f36956q.m40917a(overlay);
        }
        overlay.mLayerID = 0L;
        return true;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void saveScreenToLocal(String str) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setBaseIndoorMap(boolean z10) {
    }

    public void setBaseMap(C4083b c4083b) {
        this.f36954o = c4083b;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setGeoRound(MapStatus.GeoBound geoBound) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapCenter(GeoPoint geoPoint) {
        MapController mapController = this.f36955p;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.centerPtX = geoPoint.getLongitude();
            mapStatus.centerPtY = geoPoint.getLatitude();
            this.f36955p.setMapStatus(mapStatus);
        }
    }

    public void setMapRenderStableListener(InterfaceC7669n interfaceC7669n) {
        this.f36963x = interfaceC7669n;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapStatus(MapStatus mapStatus) {
        MapController mapController = this.f36955p;
        if (mapController != null) {
            mapController.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapTo2D(boolean z10) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setOverlooking(int i10) {
        MapController mapController = this.f36955p;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.overlooking = i10;
            this.f36955p.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setRotation(int i10) {
        MapController mapController = this.f36955p;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.rotation = i10;
            this.f36955p.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setSatellite(boolean z10) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setStreetRoad(boolean z10) {
    }

    public void setSupBackgroundDraw(boolean z10) {
        MapController mapController = this.f36955p;
        if (mapController == null) {
            return;
        }
        mapController.setSupBackgroundDraw(z10);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setTraffic(boolean z10) {
        AppBaseMap baseMap;
        MapController mapController = this.f36955p;
        if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
            return;
        }
        baseMap.ShowTrafficMap(z10);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setWinRound(MapStatus.WinRound winRound) {
        MapController mapController = this.f36955p;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.winRound = winRound;
            this.f36955p.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(float f10) {
        if (this.f36955p == null) {
            return;
        }
        getController().getFocusedBaseIndoorMapInfo();
        if (f10 < 4.0f) {
            f10 = 4.0f;
        } else if (f10 > 22) {
            f10 = 22.0f;
        }
        MapStatus mapStatus = getMapStatus();
        if (mapStatus != null) {
            mapStatus.level = f10;
            animateTo(mapStatus, 300);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean switchOverlay(Overlay overlay, Overlay overlay2) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || overlay2 == null || (mapController = this.f36955p) == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        return baseMap.SwitchLayer(overlay.mLayerID, overlay2.mLayerID);
    }

    public void unListenMapRenderMessage() {
        this.f36950B = null;
    }

    public boolean addBmLayerBelow(long j10, BmLayer bmLayer) {
        return m40775a(j10, bmLayer);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapTextureView$b */
    public class C7637b implements GLSurfaceView.EGLContextFactory {

        /* JADX INFO: renamed from: a */
        private int f36966a;

        private C7637b() {
            this.f36966a = 12440;
        }

        /* JADX INFO: renamed from: a */
        private String m40778a(int i10) {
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
                    return m40779b(i10);
            }
        }

        /* JADX INFO: renamed from: b */
        private String m40779b(int i10) {
            return "0x" + Integer.toHexString(i10);
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{this.f36966a, 2, 12344});
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (eGLContext == null || eGLDisplay == null) {
                return;
            }
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                m40781b("eglDestroyContex", egl10.eglGetError());
            }
            MapTextureView.this.onRecycle();
        }

        /* JADX INFO: renamed from: b */
        public void m40781b(String str, int i10) {
            throw new RuntimeException(m40780a(str, i10));
        }

        /* JADX INFO: renamed from: a */
        public String m40780a(String str, int i10) {
            return str + " failed: " + m40778a(i10);
        }
    }

    public void onBackground() {
        onBackground(false);
    }

    public void onForeground() {
        onForeground(false);
    }

    public synchronized Overlay getOverlay(int i10) {
        for (Overlay overlay : this.f36962w) {
            if (overlay.mType == i10) {
                return overlay;
            }
        }
        return null;
    }

    public MapTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f36955p = null;
        this.f36956q = null;
        this.f36957r = null;
        this.f36958s = null;
        this.f36961v = new ArrayList();
        this.f36962w = new ArrayList();
        this.f36949A = true;
        this.f36953E = false;
        m40774a(context);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(int i10) {
        setZoomLevel(i10);
    }

    public MapTextureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f36955p = null;
        this.f36956q = null;
        this.f36957r = null;
        this.f36958s = null;
        this.f36961v = new ArrayList();
        this.f36962w = new ArrayList();
        this.f36949A = true;
        this.f36953E = false;
        m40774a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m40774a(Context context) {
        setEGLContextClientVersion(3);
        this.f36964y = new C7679x();
        this.f36965z = new GestureDetector(context, this.f36964y);
        this.f36964y.m40926a(new C7638c());
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("BasicMap surfaceView initView");
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound) {
        return getZoomToBound(mapBound, this.f36959t, this.f36960u);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound) {
        return getZoomToBoundF(mapBound, this.f36959t, this.f36960u);
    }

    public void doCaptureMapView(CaptureMapViewListener captureMapViewListener, int i10, int i11, Bitmap.Config config) {
        this.f36958s.m40903a(captureMapViewListener, i10, i11, config);
    }
}
