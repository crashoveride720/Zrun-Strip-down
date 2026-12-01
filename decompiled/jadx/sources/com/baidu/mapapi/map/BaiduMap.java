package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.mapapi.NetworkUpdate2MapListener;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.bmsdk.p080ui.BaseUI;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.map.track.TraceOverlay;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.commonutils.C4077a;
import com.baidu.mapsdkplatform.comapi.map.C4083b;
import com.baidu.mapsdkplatform.comapi.map.C4098q;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.mapsdkplatform.comapi.map.EnumC4099r;
import com.baidu.mapsdkplatform.comapi.map.InterfaceC4089h;
import com.baidu.mapsdkplatform.comapi.map.InterfaceC4104w;
import com.baidu.mapsdkplatform.comapi.map.p086z.C4109c;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmArc;
import com.baidu.platform.comapi.bmsdk.BmBaseLine;
import com.baidu.platform.comapi.bmsdk.BmCircle;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGround;
import com.baidu.platform.comapi.bmsdk.BmIconMarker;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.BmMultiPoint;
import com.baidu.platform.comapi.bmsdk.BmPolygon;
import com.baidu.platform.comapi.bmsdk.BmPrism;
import com.baidu.platform.comapi.bmsdk.BmTextMarker;
import com.baidu.platform.comapi.bmsdk.InterfaceC7592c;
import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.CaptureMapViewListener;
import com.baidu.platform.comapi.map.InterfaceC7677v;
import com.baidu.platform.comapi.map.InterfaceC7678w;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.OverlayLocationData;
import com.baidu.platform.comapi.p174c.C7600b;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduMap {
    public static final int MAP_TYPE_NONE = 3;
    public static final int MAP_TYPE_NORMAL = 1;
    public static final int MAP_TYPE_SATELLITE = 2;
    public static final float REAL_MAX_ZOOM_LEVEL = 22.0f;
    public static final float REAL_MIN_ZOOM_LEVEL = 4.0f;

    /* JADX INFO: renamed from: a */
    private static final String f18194a = "BaiduMap";

    /* JADX INFO: renamed from: b */
    private static volatile boolean f18195b = false;

    /* JADX INFO: renamed from: c */
    private static volatile boolean f18196c = false;
    public static int mapStatusReason = 256;

    /* JADX INFO: renamed from: A */
    private OnMapLongClickListener f18197A;

    /* JADX INFO: renamed from: K */
    private OnMarkerDragListener f18207K;

    /* JADX INFO: renamed from: L */
    private OnMyLocationClickListener f18208L;

    /* JADX INFO: renamed from: M */
    private SnapshotReadyCallback f18209M;

    /* JADX INFO: renamed from: N */
    private Building3DListener f18210N;

    /* JADX INFO: renamed from: O */
    private CopyOnWriteArrayList<Building> f18211O;

    /* JADX INFO: renamed from: P */
    private OnMapDrawFrameCallback f18212P;

    /* JADX INFO: renamed from: Q */
    private OnBaseIndoorMapListener f18213Q;

    /* JADX INFO: renamed from: R */
    private OnMapRenderValidDataListener f18214R;

    /* JADX INFO: renamed from: S */
    private OnHeatMapDrawFrameCallBack f18215S;

    /* JADX INFO: renamed from: T */
    private OnSynchronizationListener f18216T;

    /* JADX INFO: renamed from: U */
    NetworkUpdate2MapListener f18217U;

    /* JADX INFO: renamed from: V */
    private TileOverlay f18218V;

    /* JADX INFO: renamed from: W */
    private HeatMap f18219W;

    /* JADX INFO: renamed from: X */
    private HexagonMap f18220X;

    /* JADX INFO: renamed from: b0 */
    private Map<String, InfoWindow> f18224b0;

    /* JADX INFO: renamed from: c0 */
    private Map<InfoWindow, Marker> f18225c0;

    /* JADX INFO: renamed from: d */
    private Projection f18226d;

    /* JADX INFO: renamed from: d0 */
    private Marker f18227d0;

    /* JADX INFO: renamed from: e */
    private UiSettings f18228e;

    /* JADX INFO: renamed from: e0 */
    private MyLocationData f18229e0;

    /* JADX INFO: renamed from: f */
    private MapSurfaceView f18230f;

    /* JADX INFO: renamed from: f0 */
    private MyLocationConfiguration f18231f0;

    /* JADX INFO: renamed from: g */
    private MapTextureView f18232g;

    /* JADX INFO: renamed from: g0 */
    private OnLocationModeChangeListener f18233g0;

    /* JADX INFO: renamed from: h */
    private C4083b f18234h;

    /* JADX INFO: renamed from: h0 */
    MapView f18235h0;

    /* JADX INFO: renamed from: i */
    private BmLayer f18236i;

    /* JADX INFO: renamed from: i0 */
    TextureMapView f18237i0;

    /* JADX INFO: renamed from: j */
    private List<Overlay> f18238j;

    /* JADX INFO: renamed from: j0 */
    WearMapView f18239j0;

    /* JADX INFO: renamed from: k */
    private List<Marker> f18240k;

    /* JADX INFO: renamed from: k0 */
    EnumC4099r f18241k0;

    /* JADX INFO: renamed from: l */
    private List<Marker> f18242l;

    /* JADX INFO: renamed from: l0 */
    private boolean f18243l0;

    /* JADX INFO: renamed from: m */
    private List<InfoWindow> f18244m;

    /* JADX INFO: renamed from: m0 */
    private boolean f18245m0;

    /* JADX INFO: renamed from: n */
    private Overlay.InterfaceC3813a f18246n;

    /* JADX INFO: renamed from: n0 */
    private boolean f18247n0;

    /* JADX INFO: renamed from: o */
    private BaseUI.onBaseUIListener f18248o;

    /* JADX INFO: renamed from: o0 */
    private boolean f18249o0;

    /* JADX INFO: renamed from: p */
    private HexagonMap.InterfaceC3803b f18250p;

    /* JADX INFO: renamed from: p0 */
    private Point f18251p0;

    /* JADX INFO: renamed from: q */
    private InfoWindow.InterfaceC3804a f18252q;

    /* JADX INFO: renamed from: r */
    private InfoWindowAdapter f18254r;

    /* JADX INFO: renamed from: s */
    private OnMapStatusChangeListener f18256s;

    /* JADX INFO: renamed from: s0 */
    private C4109c f18257s0;

    /* JADX INFO: renamed from: t */
    private OnMapTouchListener f18258t;

    /* JADX INFO: renamed from: u */
    private onMapGestureListener f18260u;

    /* JADX INFO: renamed from: v */
    private OnMapClickListener f18261v;

    /* JADX INFO: renamed from: w */
    private OnMapLoadedCallback f18262w;

    /* JADX INFO: renamed from: x */
    private OnMapTileLoadedCallback f18263x;

    /* JADX INFO: renamed from: y */
    private OnMapRenderCallback f18264y;

    /* JADX INFO: renamed from: z */
    private OnMapDoubleClickListener f18265z;

    /* JADX INFO: renamed from: B */
    private CopyOnWriteArrayList<OnMarkerClickListener> f18198B = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: C */
    private CopyOnWriteArrayList<OnMarkerWithBaseUIClickListener> f18199C = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: D */
    private CopyOnWriteArrayList<OnPolylineClickListener> f18200D = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: E */
    private CopyOnWriteArrayList<OnMultiPointClickListener> f18201E = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: F */
    private CopyOnWriteArrayList<OnCircleClickListener> f18202F = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: G */
    private CopyOnWriteArrayList<OnPolygonClickListener> f18203G = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: H */
    private CopyOnWriteArrayList<OnGroundOverlayClickListener> f18204H = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: I */
    private CopyOnWriteArrayList<OnTextClickListener> f18205I = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: J */
    private CopyOnWriteArrayList<OnArcClickListener> f18206J = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: Y */
    private Lock f18221Y = new ReentrantLock();

    /* JADX INFO: renamed from: Z */
    private Lock f18222Z = new ReentrantLock();

    /* JADX INFO: renamed from: a0 */
    private Lock f18223a0 = new ReentrantLock();

    /* JADX INFO: renamed from: q0 */
    private volatile boolean f18253q0 = false;

    /* JADX INFO: renamed from: r0 */
    private boolean f18255r0 = false;

    /* JADX INFO: renamed from: t0 */
    private boolean f18259t0 = false;

    public interface OnArcClickListener {
        boolean onArcClick(Arc arc);
    }

    public interface OnBaseIndoorMapListener {
        void onBaseIndoorMapMode(boolean z10, MapBaseIndoorMapInfo mapBaseIndoorMapInfo);
    }

    public interface OnCircleClickListener {
        boolean onCircleClick(Circle circle);
    }

    public interface OnGroundOverlayClickListener {
        boolean onGroundOverlayClick(GroundOverlay groundOverlay);
    }

    public interface OnHeatMapDrawFrameCallBack {
        void frameIndex(int i10);
    }

    public interface OnLocationModeChangeListener {
        void onLocationModeChange(MyLocationConfiguration.LocationMode locationMode);
    }

    public interface OnMapClickListener {
        void onMapClick(LatLng latLng);

        void onMapPoiClick(MapPoi mapPoi);
    }

    public interface OnMapDoubleClickListener {
        void onMapDoubleClick(LatLng latLng);
    }

    public interface OnMapDrawFrameCallback {
        void onMapDrawFrame(MapStatus mapStatus);

        @Deprecated
        void onMapDrawFrame(GL10 gl10, MapStatus mapStatus);
    }

    public interface OnMapLoadedCallback {
        void onMapLoaded();
    }

    public interface OnMapLongClickListener {
        void onMapLongClick(LatLng latLng);
    }

    public interface OnMapRenderCallback {
        void onMapRenderFinished();
    }

    public interface OnMapRenderValidDataListener {
        void onMapRenderValidData(boolean z10, int i10, String str);
    }

    public interface OnMapStatusChangeListener {
        public static final int REASON_API_ANIMATION = 2;
        public static final int REASON_DEVELOPER_ANIMATION = 3;
        public static final int REASON_GESTURE = 1;

        void onMapStatusChange(MapStatus mapStatus);

        void onMapStatusChangeFinish(MapStatus mapStatus);

        void onMapStatusChangeStart(MapStatus mapStatus);

        void onMapStatusChangeStart(MapStatus mapStatus, int i10);
    }

    public interface OnMapTileLoadedCallback {
        void onFirstMapTileLoaded();
    }

    public interface OnMapTouchListener {
        void onTouch(MotionEvent motionEvent);
    }

    public interface OnMarkerClickListener {
        boolean onMarkerClick(Marker marker);
    }

    public interface OnMarkerDragListener {
        void onMarkerDrag(Marker marker);

        void onMarkerDragEnd(Marker marker);

        void onMarkerDragStart(Marker marker);
    }

    public interface OnMarkerWithBaseUIClickListener {
        void onMarkerClick(Marker marker);

        void onMarkerClick(Marker marker, BaseUI baseUI);
    }

    public interface OnMultiPointClickListener {
        boolean onMultiPointClick(MultiPoint multiPoint, MultiPointItem multiPointItem);
    }

    public interface OnMyLocationClickListener {
        boolean onMyLocationClick();
    }

    public interface OnPolygonClickListener {
        boolean onPolygonClick(Polygon polygon);
    }

    public interface OnPolylineClickListener {
        boolean onPolylineClick(Polyline polyline);
    }

    public interface OnSynchronizationListener {
        void onMapStatusChangeReason(int i10);
    }

    public interface OnTextClickListener {
        boolean onTextClick(Text text);
    }

    public interface SnapshotReadyCallback {
        void onSnapshotReady(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$a */
    public class C3783a implements BaseUI.onBaseUIListener {
        public C3783a() {
        }

        @Override // com.baidu.mapapi.map.bmsdk.ui.BaseUI.onBaseUIListener
        public void onBaseUIRemove(BaseUI baseUI) {
            if (BaiduMap.this.f18236i != null) {
                BaiduMap.this.f18236i.m40484b();
            }
        }

        @Override // com.baidu.mapapi.map.bmsdk.ui.BaseUI.onBaseUIListener
        public void onBaseUIUpdate(BaseUI baseUI) {
            if (BaiduMap.this.f18236i != null) {
                BaiduMap.this.f18236i.m40484b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$b */
    public class C3784b implements CaptureMapViewListener {
        public C3784b() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.f18209M.onSnapshotReady(bitmap);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$c */
    public class C3785c implements CaptureMapViewListener {
        public C3785c() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.f18209M.onSnapshotReady(bitmap);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$d */
    public class C3786d implements CaptureMapViewListener {
        public C3786d() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.f18209M.onSnapshotReady(bitmap);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$e */
    public class C3787e implements CaptureMapViewListener {
        public C3787e() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.f18209M.onSnapshotReady(bitmap);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$f */
    public class RunnableC3788f implements Runnable {
        public RunnableC3788f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = C3789g.f18273b[BaiduMap.this.f18241k0.ordinal()];
            if (i10 == 1) {
                if (BaiduMap.this.f18232g != null) {
                    BaiduMap.this.f18232g.requestRender();
                }
            } else if (i10 == 2 && BaiduMap.this.f18230f != null) {
                BaiduMap.this.f18230f.requestRender();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$g */
    public static /* synthetic */ class C3789g {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f18272a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f18273b;

        static {
            int[] iArr = new int[EnumC4099r.values().length];
            f18273b = iArr;
            try {
                iArr[EnumC4099r.TextureView.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18273b[EnumC4099r.GLSurfaceView.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[MyLocationConfiguration.LocationMode.values().length];
            f18272a = iArr2;
            try {
                iArr2[MyLocationConfiguration.LocationMode.COMPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18272a[MyLocationConfiguration.LocationMode.FOLLOWING.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18272a[MyLocationConfiguration.LocationMode.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$h */
    public class C3790h implements NetworkUpdate2MapListener {
        public C3790h() {
        }

        @Override // com.baidu.mapapi.NetworkUpdate2MapListener
        public void networkUpdate() {
            if (BaiduMap.this.f18234h == null || !BaiduMap.this.f18234h.m17594L()) {
                return;
            }
            BaiduMap.this.f18234h.m17607Z();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$j */
    public class C3792j implements Overlay.InterfaceC3813a {
        public C3792j() {
        }

        @Override // com.baidu.mapapi.map.Overlay.InterfaceC3813a
        /* JADX INFO: renamed from: a */
        public void mo16697a(Overlay overlay) {
            if (BaiduMap.this.f18253q0) {
                return;
            }
            if (overlay != null && BaiduMap.this.f18238j.contains(overlay)) {
                Bundle bundleMo16858a = overlay.mo16858a();
                if (BaiduMap.this.f18234h != null) {
                    BaiduMap.this.f18234h.m17672i(bundleMo16858a);
                }
                BaiduMap.this.f18238j.remove(overlay);
            }
            if (overlay != null && BaiduMap.this.f18242l.contains(overlay)) {
                BaiduMap.this.f18242l.remove(overlay);
            }
            if (overlay != null && BaiduMap.this.f18211O.contains(overlay)) {
                BaiduMap.this.f18211O.remove(overlay);
            }
            if (overlay == null || !BaiduMap.this.f18240k.contains(overlay)) {
                return;
            }
            Marker marker = (Marker) overlay;
            if (marker.f18641G != null) {
                BaiduMap.this.f18240k.remove(marker);
                if (BaiduMap.this.f18240k.size() != 0 || BaiduMap.this.f18234h == null) {
                    return;
                }
                BaiduMap.this.f18234h.m17695s(false);
            }
        }

        @Override // com.baidu.mapapi.map.Overlay.InterfaceC3813a
        /* JADX INFO: renamed from: b */
        public boolean mo16698b(Overlay overlay) {
            return (BaiduMap.this.f18238j == null || BaiduMap.this.f18238j.contains(overlay)) ? false : true;
        }

        @Override // com.baidu.mapapi.map.Overlay.InterfaceC3813a
        /* JADX INFO: renamed from: c */
        public void mo16699c(Overlay overlay) {
            boolean z10;
            if (BaiduMap.this.f18253q0) {
                return;
            }
            if (overlay != null && BaiduMap.this.f18238j.contains(overlay)) {
                if (overlay instanceof Marker) {
                    Marker marker = (Marker) overlay;
                    BitmapDescriptor bitmapDescriptor = marker.f18660h;
                    ArrayList<BitmapDescriptor> arrayList = marker.f18641G;
                    z10 = true;
                    if (bitmapDescriptor != null) {
                        if (arrayList != null && arrayList.size() > 1) {
                            Bundle bundle = new Bundle();
                            if (BaiduMap.this.f18234h != null && !BaiduMap.this.f18253q0) {
                                marker.remove();
                                marker.f18641G.clear();
                                BaiduMap.this.f18234h.m17658d(overlay.mo16601a(bundle));
                                BaiduMap.this.f18238j.add(overlay);
                            }
                        }
                    } else if (arrayList != null && arrayList.size() != 0) {
                        if (BaiduMap.this.f18240k.contains(marker)) {
                            BaiduMap.this.f18240k.remove(marker);
                        }
                        BaiduMap.this.f18240k.add(marker);
                        if (BaiduMap.this.f18234h != null) {
                            BaiduMap.this.f18234h.m17695s(true);
                        }
                    }
                    z10 = false;
                } else {
                    z10 = false;
                }
                if (BaiduMap.this.f18234h != null && !z10 && !BaiduMap.this.f18253q0) {
                    if (!OverlayUtil.isOverlayUpgrade()) {
                        BaiduMap.this.f18234h.m17681l(overlay.mo16601a(new Bundle()));
                    } else if (overlay instanceof Polyline) {
                        BaiduMap.this.m16666c(overlay);
                    } else {
                        BaiduMap.this.f18234h.m17681l(overlay.mo16601a(new Bundle()));
                    }
                }
            }
            if (BaiduMap.this.f18242l.contains(overlay)) {
                BaiduMap.this.f18242l.remove(overlay);
            }
            if (BaiduMap.this.f18211O.contains(overlay)) {
                BaiduMap.this.f18211O.remove(overlay);
            }
            if (overlay instanceof Marker) {
                BaiduMap.this.f18242l.add((Marker) overlay);
            }
            if (overlay instanceof Building) {
                BaiduMap.this.f18211O.add((Building) overlay);
            }
        }

        @Override // com.baidu.mapapi.map.Overlay.InterfaceC3813a
        /* JADX INFO: renamed from: d */
        public LatLngBounds mo16700d(Overlay overlay) {
            if (BaiduMap.this.f18234h == null || overlay == null) {
                return null;
            }
            Bundle bundle = new Bundle();
            overlay.mo16601a(bundle);
            return BaiduMap.this.f18234h.m17663f(bundle);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$k */
    public class C3793k implements InfoWindow.InterfaceC3804a {
        public C3793k() {
        }

        @Override // com.baidu.mapapi.map.InfoWindow.InterfaceC3804a
        /* JADX INFO: renamed from: a */
        public void mo16701a(InfoWindow infoWindow) {
            BaiduMap.this.hideInfoWindow(infoWindow);
        }

        @Override // com.baidu.mapapi.map.InfoWindow.InterfaceC3804a
        /* JADX INFO: renamed from: b */
        public void mo16702b(InfoWindow infoWindow) {
            BaiduMap.this.m16661b(infoWindow);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$l */
    public class C3794l implements InterfaceC7678w {
        public C3794l() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7678w
        /* JADX INFO: renamed from: a */
        public void mo16703a(int i10) {
            for (int i11 = 0; i11 < BaiduMap.this.f18211O.size(); i11++) {
                if (((Building) BaiduMap.this.f18211O.get(i11)).getBuildingId() == i10) {
                    BaiduMap.this.f18210N.onBuildingFloorAnimationStop((Building) BaiduMap.this.f18211O.get(i11));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$n */
    public class C3796n implements InterfaceC4089h {
        public C3796n() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.InterfaceC4089h
        /* JADX INFO: renamed from: a */
        public Bundle mo16731a(int i10, int i11) {
            BaiduMap.this.f18221Y.lock();
            try {
                HeatMap heatMap = BaiduMap.this.f18219W;
                BaiduMap baiduMap = BaiduMap.this;
                if (heatMap == null) {
                    baiduMap.f18221Y.unlock();
                    return null;
                }
                if (baiduMap.f18215S != null) {
                    BaiduMap.this.f18215S.frameIndex(i10);
                }
                HeatMapData data = BaiduMap.this.f18219W.getData(i10, i11);
                if (data == null) {
                    BaiduMap.this.f18221Y.unlock();
                    return null;
                }
                Bundle bundle = data.toBundle();
                BaiduMap.this.f18221Y.unlock();
                return bundle;
            } catch (Throwable th2) {
                BaiduMap.this.f18221Y.unlock();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$o */
    public class C3797o implements InterfaceC4104w {
        public C3797o() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.InterfaceC4104w
        /* JADX INFO: renamed from: a */
        public Bundle mo16732a(int i10, int i11, int i12, Context context) {
            BaiduMap.this.f18223a0.lock();
            try {
                if (BaiduMap.this.f18218V != null) {
                    Tile tileM16909a = BaiduMap.this.f18218V.m16909a(i10, i11, i12);
                    StringBuilder sb2 = new StringBuilder("mapLayerDataReq tile t == null = ");
                    sb2.append(tileM16909a == null);
                    Log.e("SDKTileLayer", sb2.toString());
                    if (tileM16909a != null) {
                        return tileM16909a.toBundle();
                    }
                }
                return null;
            } finally {
                BaiduMap.this.f18223a0.unlock();
            }
        }
    }

    public interface onMapGestureListener {
        boolean onMapDoubleTouch(Point point, MapStatus mapStatus);

        boolean onMapFling(MotionEvent motionEvent, float f10, float f11, MapStatus mapStatus);

        boolean onMapKneading(Point point, Point point2, MapStatus mapStatus);

        boolean onMapOverLooking(Point point, Point point2, MapStatus mapStatus);

        boolean onMapScroll(Point point, Point point2, MapStatus mapStatus);

        void onMapStatusChangeFinish(MapStatus mapStatus);

        boolean onMapTwoClick(Point point, Point point2, MapStatus mapStatus);
    }

    public BaiduMap(Context context, MapTextureView mapTextureView, C4098q c4098q) {
        this.f18232g = mapTextureView;
        C4083b c4083b = new C4083b(context, mapTextureView, c4098q, (String) null, 0);
        this.f18234h = c4083b;
        mapTextureView.setBaseMap(c4083b);
        this.f18241k0 = EnumC4099r.TextureView;
        m16660b();
    }

    /* JADX INFO: renamed from: a */
    private final void m16656a(MyLocationData myLocationData, MyLocationConfiguration myLocationConfiguration) {
        float f10;
        if (myLocationData == null || myLocationConfiguration == null || !isMyLocationEnabled()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        LatLng latLng = new LatLng(myLocationData.latitude, myLocationData.longitude);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        try {
            jSONObject.put("type", 0);
            jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
            jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
            jSONObject2.put("radius", CoordUtil.getMCDistanceByOneLatLngAndRadius(latLng, (int) myLocationData.accuracy));
            float f11 = myLocationData.direction;
            if (myLocationConfiguration.enableDirection) {
                f10 = f11 % 360.0f;
                if (f10 > 180.0f) {
                    f10 -= 360.0f;
                } else if (f10 < -180.0f) {
                    f10 += 360.0f;
                }
            } else {
                f10 = -1001.0f;
            }
            jSONObject2.put("direction", f10);
            jSONObject2.put("iconarrownor", "NormalLocArrow");
            jSONObject2.put("iconarrownorid", 776);
            jSONObject2.put("iconarrowfocid", 777);
            jSONObject2.put("iconarrowfoc", "FocusLocArrow");
            jSONObject2.put("lineid", myLocationConfiguration.accuracyCircleStrokeColor);
            jSONObject2.put("areaid", myLocationConfiguration.accuracyCircleFillColor);
            jSONObject2.put("width", myLocationConfiguration.width);
            jSONArray.put(jSONObject2);
            if (myLocationConfiguration.locationMode == MyLocationConfiguration.LocationMode.COMPASS) {
                jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
                jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
                jSONObject3.put("radius", 0);
                jSONObject3.put("direction", 0);
                jSONObject3.put("iconarrownor", "direction_wheel");
                jSONObject3.put("iconarrowfoc", "direction_wheel");
                jSONObject3.put("iconarrownorid", 339);
                jSONObject3.put("iconarrowfocid", 339);
                jSONArray.put(jSONObject3);
            }
            jSONObject.put("data", jSONArray);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17634a(jSONObject.toString(), (Bundle) null);
        }
        int i10 = C3789g.f18272a[myLocationConfiguration.locationMode.ordinal()];
        if (i10 == 1) {
            animateMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().rotate(myLocationData.direction).overlook(-45.0f).target(new LatLng(myLocationData.latitude, myLocationData.longitude)).targetScreen(getMapStatus().targetScreen).zoom(getMapStatus().zoom).build()));
        } else {
            if (i10 != 2) {
                return;
            }
            animateMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().target(new LatLng(myLocationData.latitude, myLocationData.longitude)).zoom(getMapStatus().zoom).rotate(getMapStatus().rotate).overlook(getMapStatus().overlook).targetScreen(getMapStatus().targetScreen).build()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX INFO: renamed from: b */
    public void m16661b(InfoWindow infoWindow) {
        boolean z10;
        MapView mapView;
        if (infoWindow == null || this.f18253q0) {
            return;
        }
        Set<InfoWindow> setKeySet = this.f18225c0.keySet();
        if (setKeySet.isEmpty() || !setKeySet.contains(infoWindow)) {
            showInfoWindow(infoWindow, false);
            return;
        }
        View view = infoWindow.f18514c;
        if (view == null || !infoWindow.f18525n) {
            z10 = true;
        } else {
            view.destroyDrawingCache();
            MapViewLayoutParams mapViewLayoutParamsBuild = new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(infoWindow.f18515d).yOffset(infoWindow.f18521j).build();
            int i10 = C3789g.f18273b[this.f18241k0.ordinal()];
            if (i10 == 1) {
                TextureMapView textureMapView = this.f18237i0;
                if (textureMapView != null) {
                    textureMapView.addView(view, mapViewLayoutParamsBuild);
                    view.setLayoutParams(mapViewLayoutParamsBuild);
                }
            } else if (i10 == 2 && (mapView = this.f18235h0) != null) {
                mapView.addView(view, mapViewLayoutParamsBuild);
            }
            if (infoWindow.f18524m) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        BitmapDescriptor bitmapDescriptorM16644a = m16644a(infoWindow);
        Marker marker = this.f18225c0.get(infoWindow);
        if (marker != null) {
            Bundle bundle = new Bundle();
            if (infoWindow.f18513b != null) {
                marker.type = EnumC4085d.popup;
                marker.f18660h = bitmapDescriptorM16644a;
                if (infoWindow.f18514c != null) {
                    bundle.putInt("draw_with_view", 1);
                } else {
                    bundle.putInt("draw_with_view", 0);
                }
            }
            marker.f18659g = infoWindow.f18515d;
            marker.f18672t = infoWindow.f18521j;
            marker.mo16601a(bundle);
            if (this.f18234h == null || !z10 || this.f18253q0) {
                return;
            }
            if (OverlayUtil.isOverlayUpgrade()) {
                m16647a(marker);
            } else {
                this.f18234h.m17681l(bundle);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m16665c() {
        if (OverlayUtil.isOverlayUpgrade()) {
            if (this.f18236i != null) {
                return;
            }
            EnumC4099r enumC4099r = this.f18241k0;
            EnumC4099r enumC4099r2 = EnumC4099r.GLSurfaceView;
            if (enumC4099r == enumC4099r2 && this.f18230f == null) {
                return;
            }
            EnumC4099r enumC4099r3 = EnumC4099r.TextureView;
            if (enumC4099r == enumC4099r3 && this.f18232g == null) {
                return;
            }
            if (this.f18234h != null) {
                BmLayer bmLayer = new BmLayer(true);
                this.f18236i = bmLayer;
                bmLayer.setLayerTag("DefaultBmLayer");
                EnumC4099r enumC4099r4 = this.f18241k0;
                if (enumC4099r4 == enumC4099r2) {
                    this.f18230f.addBmLayer(this.f18236i);
                } else if (enumC4099r4 == enumC4099r3) {
                    this.f18232g.addBmLayer(this.f18236i);
                }
                this.f18234h.m17631a(this.f18236i);
                this.f18236i.m40477a(new C3798p());
                this.f18248o = new C3783a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m16669e() {
        if (getMapLanguage() != MapLanguage.ENGLISH) {
            C4083b c4083b = this.f18234h;
            if (c4083b == null || c4083b.m17702v()) {
                return;
            }
            this.f18234h.m17694r(false);
            return;
        }
        Context cachedContext = JNIInitializer.getCachedContext();
        if (cachedContext == null || this.f18234h == null) {
            return;
        }
        this.f18234h.m17635a(cachedContext.getFilesDir().getAbsolutePath() + "/cfg/a/mode_1/englishmap.sty", "");
        AppBaseMap appBaseMapM17671i = this.f18234h.m17671i();
        if (appBaseMapM17671i == null) {
            return;
        }
        appBaseMapM17671i.setCustomStyleEnable(true);
    }

    public void addHeatMap(HeatMap heatMap) {
        if (heatMap == null || this.f18234h == null) {
            return;
        }
        this.f18221Y.lock();
        try {
            HeatMap heatMap2 = this.f18219W;
            if (heatMap == heatMap2) {
                return;
            }
            if (heatMap2 != null) {
                heatMap2.m16769a();
                this.f18219W.m16770c();
                this.f18219W.f18435C = null;
                this.f18234h.m17660e();
            }
            this.f18219W = heatMap;
            heatMap.f18435C = this;
            Bundle bundle = heatMap.toBundle();
            this.f18234h.m17686n(true);
            this.f18234h.m17667g(bundle);
            HashMap map = new HashMap();
            HeatMap heatMap3 = this.f18219W;
            if (heatMap3 != null) {
                map.put("H", Integer.valueOf(heatMap3.getMaxHigh()));
                map.put("I", Integer.valueOf(this.f18219W.isInitAnimation() ? 1 : 0));
                map.put("F", Integer.valueOf(this.f18219W.isFrameAnimation() ? 1 : 0));
            }
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "H", "0", map);
        } finally {
            this.f18221Y.unlock();
        }
    }

    public void addHexagonMap(HexagonMap hexagonMap) {
        if (hexagonMap == null || this.f18234h == null) {
            return;
        }
        this.f18222Z.lock();
        if (this.f18220X != null) {
            this.f18234h.m17664f();
        }
        this.f18220X = hexagonMap;
        hexagonMap.hexagonMapLayerListener = this.f18250p;
        Bundle bundle = hexagonMap.toBundle();
        this.f18234h.m17688o(true);
        this.f18234h.m17647b(bundle);
        this.f18222Z.unlock();
    }

    public final Overlay addOverlay(OverlayOptions overlayOptions) {
        if (overlayOptions != null && !this.f18253q0) {
            if (OverlayUtil.isOverlayUpgrade()) {
                m16665c();
            }
            Overlay overlay = overlayOptions.getOverlay();
            if (overlay != null) {
                overlay.listener = this.f18246n;
                if (OverlayUtil.isOverlayUpgrade() && !(overlay instanceof Dot)) {
                    m16647a(overlay);
                    if (overlay instanceof Marker) {
                        Marker marker = (Marker) overlay;
                        marker.f18651Q = this.f18252q;
                        InfoWindowAdapter infoWindowAdapter = this.f18254r;
                        if (infoWindowAdapter != null) {
                            marker.f18658X = infoWindowAdapter;
                        }
                        ArrayList<BitmapDescriptor> arrayList = marker.f18641G;
                        if (arrayList != null && arrayList.size() != 0) {
                            this.f18240k.add(marker);
                            C4083b c4083b = this.f18234h;
                            if (c4083b != null) {
                                c4083b.m17695s(true);
                            }
                        }
                        this.f18242l.add(marker);
                        InfoWindow infoWindow = marker.f18650P;
                        if (infoWindow != null) {
                            showInfoWindow(infoWindow, false);
                        }
                    }
                    if (overlay instanceof Building) {
                        this.f18211O.add((Building) overlay);
                    }
                    return overlay;
                }
                if (overlay instanceof Marker) {
                    Marker marker2 = (Marker) overlay;
                    marker2.f18651Q = this.f18252q;
                    ArrayList<BitmapDescriptor> arrayList2 = marker2.f18641G;
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        this.f18240k.add(marker2);
                        C4083b c4083b2 = this.f18234h;
                        if (c4083b2 != null) {
                            c4083b2.m17695s(true);
                        }
                    }
                    this.f18242l.add(marker2);
                    InfoWindow infoWindow2 = marker2.f18650P;
                    if (infoWindow2 != null) {
                        showInfoWindow(infoWindow2, false);
                    }
                } else if (overlay instanceof Building) {
                    this.f18211O.add((Building) overlay);
                }
                Bundle bundle = new Bundle();
                overlay.mo16601a(bundle);
                if (this.f18234h != null && !this.f18253q0) {
                    this.f18234h.m17658d(bundle);
                }
                this.f18238j.add(overlay);
                return overlay;
            }
        }
        return null;
    }

    public final List<Overlay> addOverlays(List<OverlayOptions> list) {
        if (list == null || this.f18253q0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        if (OverlayUtil.isOverlayUpgrade()) {
            m16665c();
            for (int i10 = 0; i10 < size; i10++) {
                OverlayOptions overlayOptions = list.get(i10);
                if (overlayOptions != null) {
                    Overlay overlay = overlayOptions.getOverlay();
                    overlay.listener = this.f18246n;
                    if (!(overlay instanceof Dot)) {
                        if (overlay instanceof Marker) {
                            Marker marker = (Marker) overlay;
                            marker.f18651Q = this.f18252q;
                            InfoWindowAdapter infoWindowAdapter = this.f18254r;
                            if (infoWindowAdapter != null) {
                                marker.f18658X = infoWindowAdapter;
                            }
                            ArrayList<BitmapDescriptor> arrayList2 = marker.f18641G;
                            if (arrayList2 != null && arrayList2.size() != 0) {
                                this.f18240k.add(marker);
                                C4083b c4083b = this.f18234h;
                                if (c4083b != null) {
                                    c4083b.m17695s(true);
                                }
                            }
                            this.f18242l.add(marker);
                            InfoWindow infoWindow = marker.f18650P;
                            if (infoWindow != null) {
                                showInfoWindow(infoWindow, false);
                            }
                        }
                        if (overlay instanceof Building) {
                            this.f18211O.add((Building) overlay);
                        }
                        this.f18238j.add(overlay);
                        arrayList.add(overlay);
                        overlay.setBmLayer(this.f18236i);
                        BmDrawItem drawItem = overlay.toDrawItem();
                        this.f18236i.m40481a(drawItem, drawItem.m40448b());
                    }
                }
            }
            this.f18236i.m40484b();
            return arrayList;
        }
        Bundle[] bundleArr = new Bundle[size];
        for (int i11 = 0; i11 < size; i11++) {
            OverlayOptions overlayOptions2 = list.get(i11);
            if (overlayOptions2 != null) {
                Overlay overlay2 = overlayOptions2.getOverlay();
                overlay2.listener = this.f18246n;
                if (overlay2 instanceof Marker) {
                    Marker marker2 = (Marker) overlay2;
                    marker2.f18651Q = this.f18252q;
                    InfoWindowAdapter infoWindowAdapter2 = this.f18254r;
                    if (infoWindowAdapter2 != null) {
                        marker2.f18658X = infoWindowAdapter2;
                    }
                    ArrayList<BitmapDescriptor> arrayList3 = marker2.f18641G;
                    if (arrayList3 != null && arrayList3.size() != 0) {
                        this.f18240k.add(marker2);
                        C4083b c4083b2 = this.f18234h;
                        if (c4083b2 != null) {
                            c4083b2.m17695s(true);
                        }
                    }
                    this.f18242l.add(marker2);
                    InfoWindow infoWindow2 = marker2.f18650P;
                    if (infoWindow2 != null) {
                        showInfoWindow(infoWindow2, false);
                    }
                }
                if (overlay2 instanceof Building) {
                    this.f18211O.add((Building) overlay2);
                }
                this.f18238j.add(overlay2);
                arrayList.add(overlay2);
                Bundle bundle = new Bundle();
                C4083b c4083b3 = this.f18234h;
                if (c4083b3 != null) {
                    c4083b3.m17653c(bundle);
                    this.f18234h.m17618a(bundle);
                }
                overlay2.mo16601a(bundle);
                bundleArr[i11] = bundle;
            }
        }
        C4083b c4083b4 = this.f18234h;
        if (c4083b4 != null) {
            c4083b4.m17638a(bundleArr);
        }
        return arrayList;
    }

    public TileOverlay addTileLayer(TileOverlayOptions tileOverlayOptions) {
        if (tileOverlayOptions == null) {
            return null;
        }
        TileOverlay tileOverlay = this.f18218V;
        if (tileOverlay != null) {
            tileOverlay.m16911c();
            this.f18218V.f19058c = null;
        }
        HashMap map = new HashMap();
        map.put("T", Integer.valueOf(tileOverlayOptions.datasource));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "T", "0", map);
        C4083b c4083b = this.f18234h;
        if (c4083b == null || !c4083b.m17662e(tileOverlayOptions.m16913a())) {
            return null;
        }
        TileOverlay tileOverlayM16914a = tileOverlayOptions.m16914a(this);
        this.f18218V = tileOverlayM16914a;
        return tileOverlayM16914a;
    }

    public final TraceOverlay addTraceOverlay(TraceOptions traceOptions, TraceAnimationListener traceAnimationListener) {
        if (traceOptions == null) {
            return null;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "TO", "0", null);
        C4109c c4109c = this.f18257s0;
        if (c4109c == null || c4109c.m17823d()) {
            EnumC4099r enumC4099r = this.f18241k0;
            if (enumC4099r == EnumC4099r.GLSurfaceView) {
                this.f18257s0 = new C4109c(this.f18230f);
            } else {
                if (enumC4099r != EnumC4099r.TextureView) {
                    return null;
                }
                this.f18257s0 = new C4109c(this.f18232g);
            }
            this.f18257s0.m17822c();
            this.f18234h.m17630a(this.f18257s0.m17821b());
        }
        this.f18257s0.m17820a(traceAnimationListener);
        return this.f18257s0.m17818a(traceOptions);
    }

    public final void animateMapStatus(MapStatusUpdate mapStatusUpdate, int i10) {
        if (mapStatusUpdate == null || i10 < 0) {
            return;
        }
        C4100s c4100sM16650a = m16650a(mapStatusUpdate);
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        mapStatusReason |= 256;
        if (this.f18249o0) {
            c4083b.m17628a(c4100sM16650a, i10);
        } else {
            c4083b.m17627a(c4100sM16650a);
        }
    }

    public void changeLocationLayerOrder(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17637a(z10);
    }

    public void cleanCache(int i10) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17613a(i10);
    }

    public final void clear() {
        if (this.f18253q0) {
            return;
        }
        BmLayer bmLayer = this.f18236i;
        if (bmLayer != null) {
            bmLayer.m40478a();
            this.f18236i.m40484b();
            Iterator<Overlay> it = this.f18238j.iterator();
            while (it.hasNext()) {
                BmDrawItem bmDrawItem = it.next().mDrawItem;
                if ((bmDrawItem instanceof BmIconMarker) && ((BmIconMarker) bmDrawItem).m40472d() != null) {
                    try {
                        ((BmIconMarker) bmDrawItem).m40472d().close();
                    } catch (Exception unused) {
                        Log.e("BmBitmapResource", "BmBitmapResource close failied");
                    }
                }
                try {
                    bmDrawItem.close();
                } catch (Exception unused2) {
                    Log.e("DrawItem", "DrawItem close failied");
                }
            }
        }
        this.f18238j.clear();
        this.f18240k.clear();
        this.f18242l.clear();
        this.f18211O.clear();
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17695s(false);
            this.f18234h.m17656d();
        }
        hideInfoWindow();
    }

    public void closeParticleEffectByType(ParticleEffectType particleEffectType) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17622a(particleEffectType);
        }
    }

    public boolean customParticleEffectByType(ParticleEffectType particleEffectType, ParticleOptions particleOptions) {
        if (this.f18234h == null) {
            return false;
        }
        if (particleEffectType == ParticleEffectType.Fireworks || particleEffectType == ParticleEffectType.Flower) {
            m16657a(particleEffectType);
        }
        Bundle bundle = new Bundle();
        if (particleOptions != null) {
            if (particleOptions.getParticleImgs() != null) {
                int size = particleOptions.getParticleImgs().size();
                bundle.putInt("total", size);
                for (int i10 = 0; i10 < size; i10++) {
                    if (particleOptions.getParticleImgs().get(i10) != null) {
                        bundle.putBundle(String.format("texture_%d", Integer.valueOf(i10)), particleOptions.getParticleImgs().get(i10).m16739a());
                    }
                }
            }
            if (particleOptions.getParticlePos() != null) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(particleOptions.getParticlePos());
                bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
                bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            }
        }
        return this.f18234h.m17641a(particleEffectType, bundle);
    }

    /* JADX INFO: renamed from: d */
    public void m16694d() {
        this.f18253q0 = true;
        C4109c c4109c = this.f18257s0;
        if (c4109c != null) {
            c4109c.m17824e();
            this.f18257s0 = null;
        }
        NetworkUtil.unregisterNetworkCallback();
        hideInfoWindow();
    }

    public List<InfoWindow> getAllInfoWindows() {
        return this.f18244m;
    }

    public final Point getCompassPosition() {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            return m16643a(c4083b.m17680l());
        }
        return null;
    }

    public boolean getCustomTrafficColorEnable() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return false;
        }
        return c4083b.m17684m();
    }

    public MapBaseIndoorMapInfo getFocusedBaseIndoorMapInfo() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return null;
        }
        return c4083b.m17687o();
    }

    public final int getFontSizeLevel() {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            return c4083b.m17689p();
        }
        return 1;
    }

    public MapSurfaceView getGLMapView() {
        return this.f18230f;
    }

    public OnHeatMapDrawFrameCallBack getHeatMapDrawFrameCallBack() {
        return this.f18215S;
    }

    public boolean getIsSDKLayerBelowBmLayer() {
        return this.f18255r0;
    }

    @Deprecated
    public final MyLocationConfiguration getLocationConfigeration() {
        return getLocationConfiguration();
    }

    public final MyLocationConfiguration getLocationConfiguration() {
        return this.f18231f0;
    }

    public final MyLocationData getLocationData() {
        return this.f18229e0;
    }

    public final String getMapApprovalNumber() {
        C4083b c4083b = this.f18234h;
        return c4083b == null ? "" : c4083b.m17697t();
    }

    public final String getMapCopyrightInfo() {
        C4083b c4083b = this.f18234h;
        return c4083b == null ? "" : c4083b.m17699u();
    }

    public MapLanguage getMapLanguage() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return MapLanguage.CHINESE;
        }
        return MapLanguage.values()[c4083b.m17703w()];
    }

    public final String getMapMappingQualificationInfo() {
        C4083b c4083b = this.f18234h;
        return c4083b == null ? "" : c4083b.m17705x();
    }

    public final MapStatus getMapStatus() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return null;
        }
        return MapStatus.m16800a(c4083b.m17707y());
    }

    public final LatLngBounds getMapStatusLimit() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return null;
        }
        return c4083b.m17709z();
    }

    public MapTextureView getMapTextureView() {
        return this.f18232g;
    }

    public final int getMapType() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return 1;
        }
        if (c4083b.m17594L()) {
            return this.f18234h.m17598P() ? 2 : 1;
        }
        return 3;
    }

    public List<Marker> getMarkersInBounds(LatLngBounds latLngBounds) {
        if (getMapStatus() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f18242l.size() == 0) {
            return null;
        }
        for (Marker marker : this.f18242l) {
            if (latLngBounds.contains(marker.getPosition())) {
                arrayList.add(marker);
            }
        }
        return arrayList;
    }

    public final float getMaxZoomLevel() {
        C4083b c4083b = this.f18234h;
        return c4083b == null ? LlmConfig.TEMPERATURE_MIN : c4083b.m17575A();
    }

    public final float getMinZoomLevel() {
        C4083b c4083b = this.f18234h;
        return c4083b == null ? LlmConfig.TEMPERATURE_MIN : c4083b.f20400e;
    }

    public LatLngBounds getOverlayLatLngBounds(OverlayOptions overlayOptions) {
        if (overlayOptions == null || this.f18234h == null) {
            return null;
        }
        Overlay overlay = overlayOptions.getOverlay();
        Bundle bundle = new Bundle();
        overlay.mo16601a(bundle);
        return this.f18234h.m17663f(bundle);
    }

    public boolean getPoiTagEnable(PoiTagType poiTagType) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            return c4083b.m17642a(poiTagType);
        }
        return false;
    }

    public final Projection getProjection() {
        return this.f18226d;
    }

    public float[] getProjectionMatrix() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return null;
        }
        return c4083b.m17578B();
    }

    public final UiSettings getUiSettings() {
        return this.f18228e;
    }

    public float[] getViewMatrix() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return null;
        }
        return c4083b.m17580C();
    }

    public float getZoomToBound(int i10, int i11, int i12, int i13, int i14, int i15) {
        C4083b c4083b = this.f18234h;
        return c4083b == null ? LlmConfig.TEMPERATURE_MIN : c4083b.m17608a(i10, i11, i12, i13, i14, i15);
    }

    @Deprecated
    public MapSurfaceView getmGLMapView() {
        return this.f18230f;
    }

    public void hideInfoWindow() {
        View view;
        MapView mapView;
        Collection<InfoWindow> collectionValues = this.f18224b0.values();
        if (!collectionValues.isEmpty()) {
            for (InfoWindow infoWindow : collectionValues) {
                if (infoWindow != null && (view = infoWindow.f18514c) != null) {
                    int i10 = C3789g.f18273b[this.f18241k0.ordinal()];
                    if (i10 == 1) {
                        TextureMapView textureMapView = this.f18237i0;
                        if (textureMapView != null) {
                            textureMapView.removeView(view);
                        }
                    } else if (i10 == 2 && (mapView = this.f18235h0) != null) {
                        mapView.removeView(view);
                    }
                }
            }
        }
        for (Overlay overlay : this.f18238j) {
            Set<String> setKeySet = this.f18224b0.keySet();
            String str = overlay.f18755a;
            if ((overlay instanceof Marker) && !setKeySet.isEmpty() && setKeySet.contains(str)) {
                overlay.remove();
            }
        }
        this.f18224b0.clear();
        this.f18225c0.clear();
        this.f18244m.clear();
    }

    public void hideSDKLayer() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17585F();
    }

    public final boolean isBaiduHeatMapEnabled() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return false;
        }
        return c4083b.m17591J();
    }

    public boolean isBaseIndoorMapMode() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return false;
        }
        return c4083b.m17593K();
    }

    public final boolean isBuildingsEnabled() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return false;
        }
        return c4083b.m17595M();
    }

    public final boolean isMyLocationEnabled() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return false;
        }
        return c4083b.m17696s();
    }

    public final boolean isShowMapPoi() {
        return this.f18243l0;
    }

    public final boolean isSupportBaiduHeatMap() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return false;
        }
        return c4083b.m17676j();
    }

    public final boolean isTrafficEnabled() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return false;
        }
        return c4083b.m17600R();
    }

    public final void mapRefresh() {
        MapTaskManager.postToMainThread(new RunnableC3788f(), 300L);
    }

    public final void removeMarkerClickListener(OnMarkerClickListener onMarkerClickListener) {
        if (this.f18198B.contains(onMarkerClickListener)) {
            this.f18198B.remove(onMarkerClickListener);
        }
    }

    public final void removeMarkerWithBaseUIClickListener(OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener) {
        if (this.f18199C.contains(onMarkerWithBaseUIClickListener)) {
            this.f18199C.remove(onMarkerWithBaseUIClickListener);
        }
    }

    public void removeOverLays(List<Overlay> list) {
        int i10;
        C4083b c4083b;
        if (list == null || this.f18253q0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i11 = size / UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
        for (int i12 = 0; i12 < i11 + 1; i12++) {
            for (int i13 = 0; i13 < 400 && (i10 = (i12 * UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE) + i13) < size; i13++) {
                if (this.f18253q0) {
                    return;
                }
                Overlay overlay = list.get(i10);
                if (overlay != null) {
                    if (OverlayUtil.isOverlayUpgrade()) {
                        m16662b(overlay);
                    } else {
                        Bundle bundleMo16858a = overlay.mo16858a();
                        C4083b c4083b2 = this.f18234h;
                        if (c4083b2 != null) {
                            c4083b2.m17653c(bundleMo16858a);
                        }
                        arrayList.add(bundleMo16858a);
                    }
                    List<Marker> list2 = this.f18242l;
                    if (list2 != null && list2.contains(overlay)) {
                        this.f18242l.remove(overlay);
                    }
                    CopyOnWriteArrayList<Building> copyOnWriteArrayList = this.f18211O;
                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.contains(overlay)) {
                        this.f18211O.remove(overlay);
                    }
                    if (this.f18240k.contains(overlay)) {
                        Marker marker = (Marker) overlay;
                        if (marker.f18641G != null) {
                            this.f18240k.remove(marker);
                            if (this.f18240k.size() == 0 && (c4083b = this.f18234h) != null) {
                                c4083b.m17695s(false);
                            }
                        }
                    }
                }
            }
            if (this.f18234h != null && !arrayList.isEmpty()) {
                int size2 = arrayList.size();
                Bundle[] bundleArr = new Bundle[size2];
                for (int i14 = 0; i14 < size2; i14++) {
                    bundleArr[i14] = (Bundle) arrayList.get(i14);
                }
                this.f18234h.m17649b(bundleArr);
            }
        }
        this.f18238j.removeAll(list);
    }

    public final void setBaiduHeatMapEnabled(boolean z10) {
        if (this.f18234h != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "H", "0", null);
            this.f18234h.m17659d(z10);
        }
    }

    public final void setBuildingsEnabled(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17648b(z10);
        }
    }

    public void setCompassEnable(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17654c(z10);
    }

    public void setCompassIcon(Bitmap bitmap) {
        if (bitmap == null) {
            C16412h0.m82600a("BDMapSDKException: compass's icon can not be null");
            return;
        }
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17617a(bitmap);
    }

    public void setCompassPosition(Point point) {
        if (this.f18234h == null) {
            return;
        }
        if (this.f18234h.m17639a(new Point(point.x, point.y))) {
            this.f18251p0 = point;
        }
    }

    @Deprecated
    public boolean setCustomTrafficColor(String str, String str2, String str3, String str4) {
        if (this.f18234h == null) {
            return false;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4)) {
                return true;
            }
            this.f18234h.m17615a(Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), false);
            return true;
        }
        if (str.matches("^#[0-9a-fA-F]{8}$") && str2.matches("^#[0-9a-fA-F]{8}$") && str3.matches("^#[0-9a-fA-F]{8}$") && str4.matches("^#[0-9a-fA-F]{8}$")) {
            this.f18234h.m17615a(Color.parseColor(str), Color.parseColor(str2), Color.parseColor(str3), Color.parseColor(str4), true);
            return true;
        }
        Log.e(f18194a, "the string of the input customTrafficColor is error");
        return false;
    }

    public void setCustomTrafficColorEnable(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17668g(z10);
    }

    public void setDEMEnable(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17670h(z10);
        }
    }

    public final void setFontSizeLevel(int i10) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17652c(i10);
        }
    }

    public void setHeatMapFrameAnimationIndex(int i10) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17657d(i10);
    }

    public final void setIndoorEnable(boolean z10) {
        if (this.f18234h != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3", null);
            this.f18247n0 = z10;
            this.f18234h.m17582D(z10);
        }
        OnBaseIndoorMapListener onBaseIndoorMapListener = this.f18213Q;
        if (onBaseIndoorMapListener == null || z10) {
            return;
        }
        onBaseIndoorMapListener.onBaseIndoorMapMode(false, null);
    }

    public final void setInfoWindowAdapter(InfoWindowAdapter infoWindowAdapter) {
        this.f18254r = infoWindowAdapter;
    }

    public void setLayerClickable(MapLayer mapLayer, boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17620a(mapLayer, z10);
    }

    public void setMapBackgroundColor(int i10) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17644b(i10);
    }

    public void setMapBackgroundImage(BitmapDescriptor bitmapDescriptor) {
        if (this.f18234h == null) {
            return;
        }
        if (bitmapDescriptor == null) {
            Bundle bundle = new Bundle();
            bundle.putInt("reset", 1);
            this.f18234h.m17674j(bundle);
        } else {
            if (bitmapDescriptor.getBitmap().getByteCount() > 10240000) {
                return;
            }
            Bundle bundleM16739a = bitmapDescriptor.m16739a();
            bundleM16739a.putInt("reset", 0);
            this.f18234h.m17674j(bundleM16739a);
        }
    }

    public final void setMapLanguage(MapLanguage mapLanguage, boolean z10) {
        TextureMapView textureMapView;
        MapTextureView mapTextureView;
        MapView mapView;
        MapSurfaceView mapSurfaceView;
        MapLanguage mapLanguage2 = MapLanguage.ENGLISH;
        if (mapLanguage == mapLanguage2 && !PermissionUtils.getInstance().isEnglishMapAuthorized()) {
            Log.e("baidumapsdk", " No advanced permission to set English map");
            if (C7600b.m40629c().m40632b() == mapLanguage2) {
                this.f18234h.m17616a(mapLanguage2.ordinal(), true);
                setMapLanguage(MapLanguage.CHINESE, true);
                C7600b.m40629c().m40630a();
                return;
            }
            return;
        }
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17616a(mapLanguage.ordinal(), z10);
            showOperatePoiLayer(mapLanguage != mapLanguage2);
            EnumC4099r enumC4099r = this.f18241k0;
            if (enumC4099r == EnumC4099r.GLSurfaceView && (mapView = this.f18235h0) != null && (mapSurfaceView = this.f18230f) != null) {
                mapView.updateScaleUI(mapSurfaceView.getZoomLevel());
            } else if (enumC4099r == EnumC4099r.TextureView && (textureMapView = this.f18237i0) != null && (mapTextureView = this.f18232g) != null) {
                textureMapView.updateScaleUI(mapTextureView.getZoomLevel());
            }
            C7600b.m40629c().m40631a(mapLanguage);
        }
        m16669e();
    }

    public final void setMapStatus(MapStatusUpdate mapStatusUpdate) {
        if (mapStatusUpdate == null) {
            return;
        }
        C4100s c4100sM16650a = m16650a(mapStatusUpdate);
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        mapStatusReason |= 256;
        c4083b.m17627a(c4100sM16650a);
        OnMapStatusChangeListener onMapStatusChangeListener = this.f18256s;
        if (onMapStatusChangeListener != null) {
            onMapStatusChangeListener.onMapStatusChange(getMapStatus());
        }
    }

    public final void setMapStatusLimits(LatLngBounds latLngBounds) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17625a(latLngBounds);
        setMapStatus(MapStatusUpdateFactory.newLatLngBounds(latLngBounds));
    }

    public final void setMapType(int i10) {
        if (this.f18234h == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("T", Integer.valueOf(i10));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "4", map);
        if (i10 == 1) {
            this.f18234h.m17706x(false);
            this.f18234h.m17589H(this.f18243l0);
            this.f18234h.m17584E(this.f18245m0);
            this.f18234h.m17661e(true);
            this.f18234h.m17582D(this.f18247n0);
        } else if (i10 == 2) {
            this.f18234h.m17706x(true);
            this.f18234h.m17589H(this.f18243l0);
            this.f18234h.m17584E(this.f18245m0);
            this.f18234h.m17661e(true);
        } else if (i10 == 3) {
            if (this.f18234h.m17602U()) {
                this.f18234h.m17589H(false);
            }
            if (this.f18234h.m17588G()) {
                this.f18234h.m17584E(false);
            }
            this.f18234h.m17661e(false);
            this.f18234h.m17582D(false);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("BasicMap setMapType type = " + i10);
        }
    }

    public final void setMaxAndMinZoomLevel(float f10, float f11) {
        C4083b c4083b;
        if (f10 <= 22.0f && f11 >= 4.0f && f10 >= f11 && (c4083b = this.f18234h) != null) {
            c4083b.m17612a(f10, f11);
        }
    }

    @Deprecated
    public final void setMyLocationConfigeration(MyLocationConfiguration myLocationConfiguration) {
        setMyLocationConfiguration(myLocationConfiguration);
    }

    public final void setMyLocationConfiguration(MyLocationConfiguration myLocationConfiguration) {
        OnLocationModeChangeListener onLocationModeChangeListener;
        this.f18231f0 = myLocationConfiguration;
        m16656a(this.f18229e0, myLocationConfiguration);
        m16655a(this.f18231f0);
        if (myLocationConfiguration == null || !isMyLocationEnabled() || (onLocationModeChangeListener = this.f18233g0) == null) {
            return;
        }
        onLocationModeChangeListener.onLocationModeChange(myLocationConfiguration.locationMode);
    }

    public final void setMyLocationData(MyLocationData myLocationData) {
        this.f18229e0 = myLocationData;
        if (this.f18231f0 == null) {
            this.f18231f0 = new MyLocationConfiguration(MyLocationConfiguration.LocationMode.NORMAL, false, null);
        }
        m16656a(myLocationData, this.f18231f0);
    }

    public final void setMyLocationEnabled(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17692q(z10);
        }
    }

    public final void setOn3DBuildingListener(Building3DListener building3DListener) {
        this.f18210N = building3DListener;
    }

    public final void setOnArcClickListener(OnArcClickListener onArcClickListener) {
        if (onArcClickListener != null) {
            this.f18206J.add(onArcClickListener);
        }
    }

    public final void setOnBaseIndoorMapListener(OnBaseIndoorMapListener onBaseIndoorMapListener) {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.2", null);
        this.f18213Q = onBaseIndoorMapListener;
    }

    public final void setOnCircleClickListener(OnCircleClickListener onCircleClickListener) {
        if (onCircleClickListener != null) {
            this.f18202F.add(onCircleClickListener);
        }
    }

    public final void setOnGroundOverlayClickListener(OnGroundOverlayClickListener onGroundOverlayClickListener) {
        if (onGroundOverlayClickListener != null) {
            this.f18204H.add(onGroundOverlayClickListener);
        }
    }

    public void setOnHeatMapDrawFrameCallBack(OnHeatMapDrawFrameCallBack onHeatMapDrawFrameCallBack) {
        this.f18215S = onHeatMapDrawFrameCallBack;
    }

    public final void setOnLocationModeChangeListener(OnLocationModeChangeListener onLocationModeChangeListener) {
        this.f18233g0 = onLocationModeChangeListener;
    }

    public final void setOnMapClickListener(OnMapClickListener onMapClickListener) {
        this.f18261v = onMapClickListener;
    }

    public final void setOnMapDoubleClickListener(OnMapDoubleClickListener onMapDoubleClickListener) {
        this.f18265z = onMapDoubleClickListener;
    }

    public final void setOnMapDrawFrameCallback(OnMapDrawFrameCallback onMapDrawFrameCallback) {
        this.f18212P = onMapDrawFrameCallback;
    }

    public final void setOnMapGestureListener(onMapGestureListener onmapgesturelistener) {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "GD", "0", null);
        this.f18260u = onmapgesturelistener;
    }

    public void setOnMapLoadedCallback(OnMapLoadedCallback onMapLoadedCallback) {
        this.f18262w = onMapLoadedCallback;
    }

    public final void setOnMapLongClickListener(OnMapLongClickListener onMapLongClickListener) {
        this.f18197A = onMapLongClickListener;
    }

    public void setOnMapRenderCallbadk(OnMapRenderCallback onMapRenderCallback) {
        this.f18264y = onMapRenderCallback;
    }

    public final void setOnMapRenderValidDataListener(OnMapRenderValidDataListener onMapRenderValidDataListener) {
        this.f18214R = onMapRenderValidDataListener;
    }

    public final void setOnMapStatusChangeListener(OnMapStatusChangeListener onMapStatusChangeListener) {
        this.f18256s = onMapStatusChangeListener;
    }

    public void setOnMapTileLoadedCallback(OnMapTileLoadedCallback onMapTileLoadedCallback) {
        this.f18263x = onMapTileLoadedCallback;
    }

    public final void setOnMapTouchListener(OnMapTouchListener onMapTouchListener) {
        this.f18258t = onMapTouchListener;
    }

    public final void setOnMarkerClickListener(OnMarkerClickListener onMarkerClickListener) {
        if (onMarkerClickListener == null || this.f18198B.contains(onMarkerClickListener)) {
            return;
        }
        this.f18198B.add(onMarkerClickListener);
    }

    public final void setOnMarkerDragListener(OnMarkerDragListener onMarkerDragListener) {
        this.f18207K = onMarkerDragListener;
    }

    public final void setOnMarkerWithBaseUIClickListener(OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener) {
        if (onMarkerWithBaseUIClickListener == null || this.f18199C.contains(onMarkerWithBaseUIClickListener)) {
            return;
        }
        this.f18199C.add(onMarkerWithBaseUIClickListener);
    }

    public final void setOnMultiPointClickListener(OnMultiPointClickListener onMultiPointClickListener) {
        if (onMultiPointClickListener != null) {
            this.f18201E.add(onMultiPointClickListener);
        }
    }

    public final void setOnMyLocationClickListener(OnMyLocationClickListener onMyLocationClickListener) {
        this.f18208L = onMyLocationClickListener;
    }

    public final void setOnPolygonClickListener(OnPolygonClickListener onPolygonClickListener) {
        if (onPolygonClickListener != null) {
            this.f18203G.add(onPolygonClickListener);
        }
    }

    public final void setOnPolylineClickListener(OnPolylineClickListener onPolylineClickListener) {
        if (onPolylineClickListener != null) {
            this.f18200D.add(onPolylineClickListener);
        }
    }

    public final void setOnSynchronizationListener(OnSynchronizationListener onSynchronizationListener) {
        this.f18216T = onSynchronizationListener;
    }

    public final void setOnTextClickListener(OnTextClickListener onTextClickListener) {
        if (onTextClickListener != null) {
            this.f18205I.add(onTextClickListener);
        }
    }

    public void setOverlayUnderPoi(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17698t(z10);
    }

    @Deprecated
    public final void setPadding(int i10, int i11, int i12, int i13) {
        setViewPadding(i10, i11, i12, i13);
    }

    public void setPixelFormatTransparent(boolean z10) {
        MapSurfaceView mapSurfaceView = this.f18230f;
        if (mapSurfaceView == null) {
            return;
        }
        if (z10) {
            mapSurfaceView.setPixelFormatTransparent(true);
        } else {
            mapSurfaceView.setPixelFormatTransparent(false);
        }
    }

    public void setPoiTagEnable(PoiTagType poiTagType, boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17623a(poiTagType, z10);
        }
    }

    public final void setTrafficEnabled(boolean z10) {
        if (this.f18234h != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "1", null);
            this.f18234h.m17710z(z10);
        }
    }

    public final void setViewPadding(int i10, int i11, int i12, int i13) {
        MapView mapView;
        if (i10 < 0 || i11 < 0 || i12 < 0 || i13 < 0 || this.f18234h == null) {
            return;
        }
        int i14 = C3789g.f18273b[this.f18241k0.ordinal()];
        if (i14 != 1) {
            if (i14 == 2 && (mapView = this.f18235h0) != null) {
                float width = ((mapView.getWidth() - i10) - i12) / this.f18235h0.getWidth();
                float height = ((this.f18235h0.getHeight() - i11) - i13) / this.f18235h0.getHeight();
                C4083b c4083b = this.f18234h;
                Point point = this.f18251p0;
                c4083b.m17639a(new Point((int) (i10 + (point.x * width)), (int) (i11 + (point.y * height))));
                this.f18235h0.setPadding(i10, i11, i12, i13);
                this.f18235h0.invalidate();
                return;
            }
            return;
        }
        TextureMapView textureMapView = this.f18237i0;
        if (textureMapView == null) {
            return;
        }
        float width2 = ((textureMapView.getWidth() - i10) - i12) / this.f18237i0.getWidth();
        float height2 = ((this.f18237i0.getHeight() - i11) - i13) / this.f18237i0.getHeight();
        C4083b c4083b2 = this.f18234h;
        Point point2 = this.f18251p0;
        c4083b2.m17639a(new Point((int) (i10 + (point2.x * width2)), (int) (i11 + (point2.y * height2))));
        this.f18237i0.setPadding(i10, i11, i12, i13);
        this.f18237i0.invalidate();
    }

    public void showInfoWindow(InfoWindow infoWindow, boolean z10) {
        boolean z11;
        MapView mapView;
        Set<InfoWindow> setKeySet = this.f18225c0.keySet();
        if (infoWindow == null || setKeySet.contains(infoWindow) || this.f18253q0) {
            return;
        }
        if (z10) {
            hideInfoWindow();
        }
        infoWindow.f18520i = this.f18252q;
        View view = infoWindow.f18514c;
        if (view == null || !infoWindow.f18525n) {
            z11 = true;
        } else {
            view.destroyDrawingCache();
            MapViewLayoutParams mapViewLayoutParamsBuild = new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(infoWindow.f18515d).yOffset(infoWindow.f18521j).build();
            int i10 = C3789g.f18273b[this.f18241k0.ordinal()];
            if (i10 == 1) {
                TextureMapView textureMapView = this.f18237i0;
                if (textureMapView != null) {
                    textureMapView.addView(view, mapViewLayoutParamsBuild);
                }
            } else if (i10 == 2 && (mapView = this.f18235h0) != null) {
                mapView.addView(view, mapViewLayoutParamsBuild);
            }
            z11 = false;
        }
        BitmapDescriptor bitmapDescriptorM16644a = m16644a(infoWindow);
        if (bitmapDescriptorM16644a == null) {
            return;
        }
        Overlay overlay = (!infoWindow.f18516e ? new MarkerOptions().perspective(false).icon(bitmapDescriptorM16644a).position(infoWindow.f18515d).zIndex(Integer.MAX_VALUE).yOffset(infoWindow.f18521j).infoWindow(infoWindow) : new MarkerOptions().perspective(false).icon(bitmapDescriptorM16644a).position(infoWindow.f18515d).fixedScreenPosition(new Point(infoWindow.f18517f, infoWindow.f18518g)).zIndex(Integer.MAX_VALUE).yOffset(infoWindow.f18521j).infoWindow(infoWindow)).getOverlay();
        overlay.listener = this.f18246n;
        if (!infoWindow.f18516e) {
            overlay.type = EnumC4085d.popup;
        }
        overlay.f18757c = 32767;
        Bundle bundle = new Bundle();
        overlay.mo16601a(bundle);
        if (infoWindow.f18514c != null) {
            bundle.putInt("draw_with_view", 1);
        } else {
            bundle.putInt("draw_with_view", 0);
        }
        Marker marker = (Marker) overlay;
        if (this.f18234h != null && z11 && !this.f18253q0) {
            if (OverlayUtil.isOverlayUpgrade()) {
                m16647a(marker);
            } else {
                this.f18234h.m17658d(bundle);
            }
            this.f18238j.add(overlay);
        }
        marker.f18651Q = this.f18252q;
        this.f18224b0.put(marker.f18755a, infoWindow);
        this.f18225c0.put(infoWindow, marker);
        this.f18244m.add(infoWindow);
    }

    public void showInfoWindows(List<InfoWindow> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<InfoWindow> it = list.iterator();
        while (it.hasNext()) {
            showInfoWindow(it.next(), false);
        }
    }

    public final void showMapIndoorPoi(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17584E(z10);
            this.f18245m0 = z10;
        }
    }

    public final void showMapPoi(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17589H(z10);
            this.f18243l0 = z10;
        }
    }

    public void showOperateLayer(boolean z10) {
        if (this.f18234h == null) {
            return;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        this.f18234h.m17586F(z10);
    }

    public void showOperatePoiLayer(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17587G(z10);
    }

    public boolean showParticleEffectByType(ParticleEffectType particleEffectType) {
        if (this.f18234h == null) {
            return false;
        }
        if (particleEffectType == ParticleEffectType.Fireworks || particleEffectType == ParticleEffectType.Flower) {
            m16657a(particleEffectType);
        }
        return this.f18234h.m17650b(particleEffectType);
    }

    public void showSDKLayer() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17604W();
    }

    public void showTrafficUGCMap(boolean z10) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17590I(z10);
        }
    }

    public final void snapshot(SnapshotReadyCallback snapshotReadyCallback) {
        MapSurfaceView mapSurfaceView;
        this.f18209M = snapshotReadyCallback;
        int i10 = C3789g.f18273b[this.f18241k0.ordinal()];
        if (i10 != 1) {
            if (i10 != 2 || (mapSurfaceView = this.f18230f) == null || mapSurfaceView.getController() == null) {
                return;
            }
            this.f18230f.doCaptureMapView(new C3785c(), new Rect(0, 0, this.f18230f.getController().getScreenWidth(), this.f18230f.getController().getScreenHeight()), Bitmap.Config.ARGB_8888);
            this.f18230f.requestRender();
            return;
        }
        MapTextureView mapTextureView = this.f18232g;
        if (mapTextureView == null || mapTextureView.getController() == null) {
            return;
        }
        this.f18232g.doCaptureMapView(new C3784b(), new Rect(0, 0, this.f18232g.getController().getScreenWidth(), this.f18232g.getController().getScreenHeight()), Bitmap.Config.ARGB_8888);
        this.f18232g.requestRender();
    }

    public final void snapshotScope(Rect rect, SnapshotReadyCallback snapshotReadyCallback) {
        MapSurfaceView mapSurfaceView;
        if (this.f18234h == null) {
            return;
        }
        this.f18209M = snapshotReadyCallback;
        int i10 = C3789g.f18273b[this.f18241k0.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 && (mapSurfaceView = this.f18230f) != null) {
                mapSurfaceView.doCaptureMapView(new C3787e(), rect, Bitmap.Config.ARGB_8888);
                this.f18230f.requestRender();
                return;
            }
            return;
        }
        MapTextureView mapTextureView = this.f18232g;
        if (mapTextureView != null) {
            mapTextureView.doCaptureMapView(new C3786d(), rect, Bitmap.Config.ARGB_8888);
            this.f18232g.requestRender();
        }
    }

    public void startHeatMapFrameAnimation() {
        if (this.f18234h == null) {
            return;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "H", "1", null);
        this.f18234h.m17605X();
    }

    public void stopHeatMapFrameAnimation() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return;
        }
        c4083b.m17606Y();
    }

    public MapBaseIndoorMapInfo.SwitchFloorError switchBaseIndoorMapFloor(String str, String str2) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError = MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_INFO_ERROR;
            map.put("S", switchFloorError.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
            return switchFloorError;
        }
        MapBaseIndoorMapInfo focusedBaseIndoorMapInfo = getFocusedBaseIndoorMapInfo();
        if (focusedBaseIndoorMapInfo == null) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError2 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR;
            map.put("S", switchFloorError2.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
            return switchFloorError2;
        }
        if (!str2.equals(focusedBaseIndoorMapInfo.f18535a)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError3 = MapBaseIndoorMapInfo.SwitchFloorError.FOCUSED_ID_ERROR;
            map.put("S", switchFloorError3.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
            return switchFloorError3;
        }
        ArrayList<String> floors = focusedBaseIndoorMapInfo.getFloors();
        if (floors == null || !floors.contains(str)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError4 = MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_OVERLFLOW;
            map.put("S", switchFloorError4.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
            return switchFloorError4;
        }
        C4083b c4083b = this.f18234h;
        if (c4083b == null || !c4083b.m17651b(str, str2)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError5 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR;
            map.put("S", switchFloorError5.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
            return switchFloorError5;
        }
        MapBaseIndoorMapInfo.SwitchFloorError switchFloorError6 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_OK;
        map.put("S", switchFloorError6.name());
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
        return switchFloorError6;
    }

    public void switchLayerOrder(MapLayer mapLayer, MapLayer mapLayer2) {
        if (this.f18234h == null) {
            return;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "5", null);
        if ((this.f18234h.m17640a(mapLayer, mapLayer2) && mapLayer == MapLayer.BM_LAYER_OVERLAY && mapLayer2 == MapLayer.MAP_LAYER_OVERLAY) || (mapLayer == MapLayer.MAP_LAYER_OVERLAY && mapLayer2 == MapLayer.BM_LAYER_OVERLAY)) {
            boolean z10 = !this.f18255r0;
            this.f18255r0 = z10;
            this.f18234h.m17704w(z10);
        }
    }

    public boolean switchOverlayLayerAndNavigationLayer(boolean z10) {
        if (this.f18234h == null) {
            return false;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "4", null);
        return this.f18234h.m17592J(z10);
    }

    public void updateBaseLayers() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null || !c4083b.m17594L()) {
            return;
        }
        this.f18234h.m17607Z();
    }

    public void updateHeatMap(HeatMap heatMap) {
        if (heatMap == null || this.f18234h == null) {
            return;
        }
        this.f18221Y.lock();
        try {
            this.f18219W = heatMap;
            heatMap.f18435C = this;
            this.f18234h.m17677k(heatMap.toBundle());
        } finally {
            this.f18221Y.unlock();
        }
    }

    public final void animateMapStatus(MapStatusUpdate mapStatusUpdate) {
        animateMapStatus(mapStatusUpdate, 300);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$m */
    public class C3795m implements InterfaceC7677v {

        /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$m$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InfoWindow f18280a;

            public a(InfoWindow infoWindow) {
                this.f18280a = infoWindow;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f18280a.f18514c.setLayoutParams(new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(this.f18280a.f18515d).yOffset(this.f18280a.f18521j).build());
            }
        }

        public C3795m() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16715a(String str) {
            JSONObject jSONObjectOptJSONObject;
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("dataset");
                if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && jSONObjectOptJSONObject.optInt("ty") == 90909) {
                    String strOptString = jSONObjectOptJSONObject.optString("marker_id");
                    Set setKeySet = BaiduMap.this.f18224b0.keySet();
                    if (setKeySet.isEmpty() || !setKeySet.contains(strOptString)) {
                        for (Overlay overlay : BaiduMap.this.f18238j) {
                            if ((overlay instanceof Marker) && overlay.f18755a.equals(strOptString)) {
                                Marker marker = (Marker) overlay;
                                if (!marker.f18667o) {
                                    break;
                                }
                                BaiduMap.this.f18227d0 = marker;
                                Point screenLocation = BaiduMap.this.f18226d.toScreenLocation(BaiduMap.this.f18227d0.f18659g);
                                BaiduMap.this.f18227d0.setPosition(BaiduMap.this.f18226d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                                if (BaiduMap.this.f18207K == null) {
                                    return true;
                                }
                                BaiduMap.this.f18207K.onMarkerDragStart(BaiduMap.this.f18227d0);
                                return true;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16719b(String str) {
            JSONObject jSONObjectOptJSONObject;
            String strOptString;
            InfoWindow.OnInfoWindowClickListener onInfoWindowClickListener;
            C4100s c4100sM17707y;
            try {
                JSONObject jSONObject = new JSONObject(str);
                GeoPoint geoPointM17611a = BaiduMap.this.f18234h.m17611a(jSONObject.optInt(DimenAttr.DIMEN_TYPE_PX), jSONObject.optInt("py"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
                int iOptInt = -1;
                if (jSONArrayOptJSONArray != null) {
                    jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                    if (jSONObjectOptJSONObject != null) {
                        iOptInt = jSONObjectOptJSONObject.optInt("ty");
                    }
                } else {
                    jSONObjectOptJSONObject = null;
                }
                if (iOptInt == 17) {
                    if (BaiduMap.this.f18261v != null) {
                        MapPoi mapPoi = new MapPoi();
                        mapPoi.m16799a(jSONObjectOptJSONObject);
                        BaiduMap.this.f18261v.onMapPoiClick(mapPoi);
                        return;
                    }
                    return;
                }
                if (iOptInt == 18) {
                    if (BaiduMap.this.f18208L != null) {
                        BaiduMap.this.f18208L.onMyLocationClick();
                        return;
                    } else {
                        mo16718b(geoPointM17611a);
                        return;
                    }
                }
                if (iOptInt == 19) {
                    if (BaiduMap.this.f18234h != null && (c4100sM17707y = BaiduMap.this.f18234h.m17707y()) != null) {
                        c4100sM17707y.f20498c = 0;
                        c4100sM17707y.f20497b = 0;
                        BaiduMap.mapStatusReason |= 16;
                        BaiduMap.this.f18234h.m17628a(c4100sM17707y, 300);
                        return;
                    }
                    return;
                }
                if (iOptInt == 6002) {
                    if (BaiduMap.this.f18261v != null) {
                        MapPoi mapPoi2 = new MapPoi();
                        mapPoi2.m16799a(jSONObjectOptJSONObject);
                        BaiduMap.this.f18261v.onMapPoiClick(mapPoi2);
                        return;
                    }
                    return;
                }
                if (iOptInt == 90909) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("marker_id") : "";
                    Set<String> setKeySet = BaiduMap.this.f18224b0.keySet();
                    if (setKeySet.isEmpty() || !setKeySet.contains(strOptString)) {
                        for (Overlay overlay : BaiduMap.this.f18238j) {
                            if ((overlay instanceof Marker) && overlay.f18755a.equals(strOptString)) {
                                if (!BaiduMap.this.f18198B.isEmpty()) {
                                    Iterator it = BaiduMap.this.f18198B.iterator();
                                    while (it.hasNext()) {
                                        ((OnMarkerClickListener) it.next()).onMarkerClick((Marker) overlay);
                                    }
                                    return;
                                }
                                mo16718b(geoPointM17611a);
                            }
                        }
                        return;
                    }
                    for (String str2 : setKeySet) {
                        if (str2 != null && str2.equals(strOptString)) {
                            InfoWindow infoWindow = (InfoWindow) BaiduMap.this.f18224b0.get(str2);
                            if (infoWindow == null || (onInfoWindowClickListener = infoWindow.f18519h) == null) {
                                mo16718b(geoPointM17611a);
                                return;
                            } else {
                                onInfoWindowClickListener.onInfoWindowClick();
                                return;
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90910) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("polyline_id") : "";
                    for (Overlay overlay2 : BaiduMap.this.f18238j) {
                        if ((overlay2 instanceof Polyline) && overlay2.f18755a.equals(strOptString)) {
                            if (BaiduMap.this.f18200D.isEmpty()) {
                                mo16718b(geoPointM17611a);
                            } else {
                                Iterator it2 = BaiduMap.this.f18200D.iterator();
                                while (it2.hasNext()) {
                                    ((OnPolylineClickListener) it2.next()).onPolylineClick((Polyline) overlay2);
                                }
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90911) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("multipoint_id") : "";
                    for (Overlay overlay3 : BaiduMap.this.f18238j) {
                        if ((overlay3 instanceof MultiPoint) && overlay3.f18755a.equals(strOptString)) {
                            if (BaiduMap.this.f18201E.isEmpty()) {
                                mo16718b(geoPointM17611a);
                            } else {
                                for (OnMultiPointClickListener onMultiPointClickListener : BaiduMap.this.f18201E) {
                                    MultiPoint multiPoint = (MultiPoint) overlay3;
                                    List<MultiPointItem> multiPointItems = multiPoint.getMultiPointItems();
                                    if (jSONObjectOptJSONObject != null) {
                                        int iOptInt2 = jSONObjectOptJSONObject.optInt("multipoint_index");
                                        if (multiPointItems != null && iOptInt2 >= 0 && multiPointItems.size() > iOptInt2) {
                                            onMultiPointClickListener.onMultiPointClick(multiPoint, multiPointItems.get(iOptInt2));
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90912) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay4 : BaiduMap.this.f18238j) {
                        if ((overlay4 instanceof Polygon) && overlay4.f18755a.equals(strOptString)) {
                            if (BaiduMap.this.f18203G.isEmpty()) {
                                mo16718b(geoPointM17611a);
                            } else {
                                for (OnPolygonClickListener onPolygonClickListener : BaiduMap.this.f18203G) {
                                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("hole_clicked_index")) {
                                        ((Polygon) overlay4).f18790w = jSONObjectOptJSONObject.optInt("hole_clicked_index");
                                    }
                                    onPolygonClickListener.onPolygonClick((Polygon) overlay4);
                                }
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90914) {
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("overlay_id");
                        for (Overlay overlay5 : BaiduMap.this.f18238j) {
                            if (!(overlay5 instanceof Circle) || !overlay5.f18755a.equals(strOptString2)) {
                                mo16718b(geoPointM17611a);
                            } else if (!BaiduMap.this.f18202F.isEmpty()) {
                                for (OnCircleClickListener onCircleClickListener : BaiduMap.this.f18202F) {
                                    if (jSONObjectOptJSONObject.has("hole_clicked_index")) {
                                        ((Circle) overlay5).f18338q = jSONObjectOptJSONObject.optInt("hole_clicked_index");
                                    }
                                    onCircleClickListener.onCircleClick((Circle) overlay5);
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                if (iOptInt == 90915) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay6 : BaiduMap.this.f18238j) {
                        if ((overlay6 instanceof GroundOverlay) && overlay6.f18755a.equals(strOptString)) {
                            if (BaiduMap.this.f18204H.isEmpty()) {
                                mo16718b(geoPointM17611a);
                            } else {
                                Iterator it3 = BaiduMap.this.f18204H.iterator();
                                while (it3.hasNext()) {
                                    ((OnGroundOverlayClickListener) it3.next()).onGroundOverlayClick((GroundOverlay) overlay6);
                                }
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90916) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay7 : BaiduMap.this.f18238j) {
                        if ((overlay7 instanceof Text) && overlay7.f18755a.equals(strOptString)) {
                            if (BaiduMap.this.f18205I.isEmpty()) {
                                mo16718b(geoPointM17611a);
                            } else {
                                Iterator it4 = BaiduMap.this.f18205I.iterator();
                                while (it4.hasNext()) {
                                    ((OnTextClickListener) it4.next()).onTextClick((Text) overlay7);
                                }
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90917) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay8 : BaiduMap.this.f18238j) {
                        if ((overlay8 instanceof Arc) && overlay8.f18755a.equals(strOptString)) {
                            if (BaiduMap.this.f18206J.isEmpty()) {
                                mo16718b(geoPointM17611a);
                            } else {
                                Iterator it5 = BaiduMap.this.f18206J.iterator();
                                while (it5.hasNext()) {
                                    ((OnArcClickListener) it5.next()).onArcClick((Arc) overlay8);
                                }
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90918) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay9 : BaiduMap.this.f18238j) {
                        if ((overlay9 instanceof Polyline) && overlay9.f18755a.equals(strOptString)) {
                            if (BaiduMap.this.f18200D.isEmpty()) {
                                mo16718b(geoPointM17611a);
                            } else {
                                Iterator it6 = BaiduMap.this.f18200D.iterator();
                                while (it6.hasNext()) {
                                    ((OnPolylineClickListener) it6.next()).onPolylineClick((Polyline) overlay9);
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public void mo16723c(GeoPoint geoPoint) {
            if (BaiduMap.this.f18227d0 == null || !BaiduMap.this.f18227d0.f18667o) {
                return;
            }
            Point screenLocation = BaiduMap.this.f18226d.toScreenLocation(CoordUtil.mc2ll(geoPoint));
            BaiduMap.this.f18227d0.setPosition(BaiduMap.this.f18226d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
            if (BaiduMap.this.f18207K == null || !BaiduMap.this.f18227d0.f18667o) {
                return;
            }
            BaiduMap.this.f18207K.onMarkerDrag(BaiduMap.this.f18227d0);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: d */
        public void mo16725d() {
            BaiduMap baiduMap = BaiduMap.this;
            baiduMap.f18226d = new Projection(baiduMap.f18234h);
            BaiduMap.this.f18249o0 = true;
            if (BaiduMap.this.f18262w != null) {
                BaiduMap.this.f18262w.onMapLoaded();
            }
            BaiduMap.this.m16669e();
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: e */
        public void mo16728e(GeoPoint geoPoint) {
            if (BaiduMap.this.f18227d0 == null || !BaiduMap.this.f18227d0.f18667o) {
                return;
            }
            Point screenLocation = BaiduMap.this.f18226d.toScreenLocation(CoordUtil.mc2ll(geoPoint));
            BaiduMap.this.f18227d0.setPosition(BaiduMap.this.f18226d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
            if (BaiduMap.this.f18207K != null && BaiduMap.this.f18227d0.f18667o) {
                BaiduMap.this.f18207K.onMarkerDragEnd(BaiduMap.this.f18227d0);
            }
            BaiduMap.this.f18227d0 = null;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: f */
        public void mo16729f(GeoPoint geoPoint) {
            if (BaiduMap.this.f18227d0 == null || !BaiduMap.this.f18227d0.f18667o) {
                return;
            }
            Point screenLocation = BaiduMap.this.f18226d.toScreenLocation(CoordUtil.mc2ll(geoPoint));
            BaiduMap.this.f18227d0.setPosition(BaiduMap.this.f18226d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
            if (BaiduMap.this.f18207K != null && BaiduMap.this.f18227d0.f18667o) {
                BaiduMap.this.f18207K.onMarkerDragEnd(BaiduMap.this.f18227d0);
            }
            BaiduMap.this.f18227d0 = null;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: g */
        public void mo16730g(GeoPoint geoPoint) {
            if (BaiduMap.this.f18227d0 == null || !BaiduMap.this.f18227d0.f18667o) {
                return;
            }
            Point screenLocation = BaiduMap.this.f18226d.toScreenLocation(CoordUtil.mc2ll(geoPoint));
            BaiduMap.this.f18227d0.setPosition(BaiduMap.this.f18226d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
            if (BaiduMap.this.f18207K == null || !BaiduMap.this.f18227d0.f18667o) {
                return;
            }
            BaiduMap.this.f18207K.onMarkerDrag(BaiduMap.this.f18227d0);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        public void onFirstMapTileLoaded() {
            if (BaiduMap.this.f18263x != null) {
                BaiduMap.this.f18263x.onFirstMapTileLoaded();
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: d */
        public void mo16726d(GeoPoint geoPoint) {
            if (BaiduMap.this.f18197A != null) {
                BaiduMap.this.f18197A.onMapLongClick(CoordUtil.mc2ll(geoPoint));
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: d */
        public boolean mo16727d(Point point, Point point2, C4100s c4100s) {
            MapStatus mapStatusM16800a = MapStatus.m16800a(c4100s);
            if (BaiduMap.this.f18260u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f18260u.onMapKneading(point, point2, mapStatusM16800a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public void mo16722c(C4100s c4100s) {
            int i10;
            int i11 = BaiduMap.mapStatusReason;
            if ((i11 & 256) == 256) {
                i10 = 3;
            } else {
                i10 = (i11 & 16) == 16 ? 2 : 1;
            }
            if (BaiduMap.this.f18256s != null) {
                MapStatus mapStatusM16800a = MapStatus.m16800a(c4100s);
                BaiduMap.this.f18256s.onMapStatusChangeStart(mapStatusM16800a);
                BaiduMap.this.f18256s.onMapStatusChangeStart(mapStatusM16800a, i10);
            }
            if (BaiduMap.this.f18216T != null) {
                BaiduMap.this.f18216T.onMapStatusChangeReason(i10);
            }
            BaiduMap.mapStatusReason = 0;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public boolean mo16724c(Point point, Point point2, C4100s c4100s) {
            MapStatus mapStatusM16800a = MapStatus.m16800a(c4100s);
            if (BaiduMap.this.f18260u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f18260u.onMapScroll(point, point2, mapStatusM16800a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public void mo16721c() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16705a(MotionEvent motionEvent) {
            if (BaiduMap.this.f18258t != null) {
                BaiduMap.this.f18258t.onTouch(motionEvent);
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16711a(Point point, Point point2, C4100s c4100s) {
            MapStatus mapStatusM16800a = MapStatus.m16800a(c4100s);
            if (BaiduMap.this.f18260u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f18260u.onMapTwoClick(point, point2, mapStatusM16800a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16713a(MotionEvent motionEvent, float f10, float f11, C4100s c4100s) {
            MapStatus mapStatusM16800a = MapStatus.m16800a(c4100s);
            if (BaiduMap.this.f18260u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f18260u.onMapFling(motionEvent, f10, f11, mapStatusM16800a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16712a(Point point, C4100s c4100s) {
            MapStatus mapStatusM16800a = MapStatus.m16800a(c4100s);
            if (BaiduMap.this.f18260u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f18260u.onMapDoubleTouch(point, mapStatusM16800a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16707a(GeoPoint geoPoint) {
            if (BaiduMap.this.f18265z != null) {
                LatLng latLngMc2ll = CoordUtil.mc2ll(geoPoint);
                BaiduMap.mapStatusReason |= 1;
                BaiduMap.this.f18265z.onMapDoubleClick(latLngMc2ll);
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16714a(BmDrawItem bmDrawItem) {
            if (bmDrawItem == null) {
                return false;
            }
            Boolean bool = Boolean.FALSE;
            for (Overlay overlay : BaiduMap.this.f18238j) {
                if ((overlay instanceof Marker) && overlay.getName().equals(bmDrawItem.getName())) {
                    Marker marker = (Marker) overlay;
                    if (!marker.f18667o) {
                        break;
                    }
                    BaiduMap.this.f18227d0 = marker;
                    BaiduMap.this.f18227d0.setAnimateType(0);
                    Point screenLocation = BaiduMap.this.f18226d.toScreenLocation(BaiduMap.this.f18227d0.f18659g);
                    BaiduMap.this.f18227d0.setPosition(BaiduMap.this.f18226d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                    if (BaiduMap.this.f18207K != null) {
                        BaiduMap.this.f18207K.onMarkerDragStart(BaiduMap.this.f18227d0);
                    }
                    bool = Boolean.TRUE;
                    break;
                }
            }
            return bool.booleanValue();
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16706a(C4100s c4100s) {
            MapStatus mapStatusM16800a = MapStatus.m16800a(c4100s);
            if (BaiduMap.this.f18256s != null) {
                BaiduMap.this.f18256s.onMapStatusChangeFinish(mapStatusM16800a);
            }
            if (BaiduMap.this.f18260u != null) {
                BaiduMap.this.f18260u.onMapStatusChangeFinish(mapStatusM16800a);
            }
            BaiduMap.mapStatusReason = 0;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16708a(GL10 gl10, C4100s c4100s) {
            View view;
            if (BaiduMap.this.f18224b0 != null && !BaiduMap.this.f18224b0.values().isEmpty()) {
                for (InfoWindow infoWindow : BaiduMap.this.f18224b0.values()) {
                    if (infoWindow != null && (view = infoWindow.f18514c) != null) {
                        view.post(new a(infoWindow));
                    }
                }
            }
            if (BaiduMap.this.f18212P != null) {
                BaiduMap.this.f18212P.onMapDrawFrame(MapStatus.m16800a(c4100s));
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16709a(boolean z10) {
            if (BaiduMap.this.f18213Q != null) {
                BaiduMap baiduMap = BaiduMap.this;
                if (z10) {
                    BaiduMap.this.f18213Q.onBaseIndoorMapMode(z10, baiduMap.getFocusedBaseIndoorMapInfo());
                    BaiduMap.this.f18259t0 = true;
                } else if (baiduMap.f18259t0) {
                    BaiduMap.this.f18213Q.onBaseIndoorMapMode(z10, null);
                    BaiduMap.this.f18259t0 = false;
                }
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16704a() {
            if (BaiduMap.this.f18234h != null) {
                BaiduMap.this.f18234h.m17695s(false);
            }
            BaiduMap.this.f18221Y.lock();
            try {
                if (BaiduMap.this.f18219W != null) {
                    BaiduMap baiduMap = BaiduMap.this;
                    baiduMap.m16691a(baiduMap.f18219W);
                }
            } finally {
                BaiduMap.this.f18221Y.unlock();
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16710a(boolean z10, int i10) {
            if (BaiduMap.this.f18214R != null) {
                BaiduMap.this.f18214R.onMapRenderValidData(z10, i10, BaiduMap.this.m16651a(i10));
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public boolean mo16720b(Point point, Point point2, C4100s c4100s) {
            MapStatus mapStatusM16800a = MapStatus.m16800a(c4100s);
            if (BaiduMap.this.f18260u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f18260u.onMapOverLooking(point, point2, mapStatusM16800a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16718b(GeoPoint geoPoint) {
            if (BaiduMap.this.f18261v != null) {
                BaiduMap.this.f18261v.onMapClick(CoordUtil.mc2ll(geoPoint));
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16716b() {
            if (BaiduMap.this.f18264y != null) {
                BaiduMap.this.f18264y.onMapRenderFinished();
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16717b(C4100s c4100s) {
            if (BaiduMap.this.f18256s != null) {
                BaiduMap.this.f18256s.onMapStatusChange(MapStatus.m16800a(c4100s));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$i */
    public class C3791i implements HexagonMap.InterfaceC3803b {
        public C3791i() {
        }

        @Override // com.baidu.mapapi.map.HexagonMap.InterfaceC3803b
        /* JADX INFO: renamed from: a */
        public void mo16695a(HexagonMap hexagonMap) {
            if (BaiduMap.this.f18234h == null || hexagonMap == null) {
                return;
            }
            BaiduMap.this.f18222Z.lock();
            if (BaiduMap.this.f18220X != null && hexagonMap == BaiduMap.this.f18220X) {
                BaiduMap.this.f18234h.m17664f();
                BaiduMap.this.f18220X = null;
                BaiduMap.this.f18234h.m17686n(false);
            }
            BaiduMap.this.f18222Z.unlock();
        }

        @Override // com.baidu.mapapi.map.HexagonMap.InterfaceC3803b
        /* JADX INFO: renamed from: a */
        public void mo16696a(HexagonMap hexagonMap, boolean z10) {
            if (BaiduMap.this.f18234h == null || hexagonMap == null) {
                return;
            }
            BaiduMap.this.f18222Z.lock();
            BaiduMap.this.f18234h.m17688o(z10);
            BaiduMap.this.f18222Z.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m16666c(Overlay overlay) {
        BmLayer bmLayer;
        BmDrawItem bmDrawItemM40476a;
        if (overlay == null || this.f18253q0 || (bmLayer = this.f18236i) == null || (bmDrawItemM40476a = bmLayer.m40476a(overlay.getName())) == null) {
            return;
        }
        this.f18236i.m40480a(bmDrawItemM40476a);
        BmDrawItem drawItem = overlay.toDrawItem();
        this.f18236i.m40481a(drawItem, drawItem.m40448b());
        this.f18236i.m40484b();
    }

    public BaiduMap(Context context, MapSurfaceView mapSurfaceView, C4098q c4098q) {
        this.f18230f = mapSurfaceView;
        C4083b c4083b = new C4083b(context, mapSurfaceView, c4098q, (String) null, 0);
        this.f18234h = c4083b;
        mapSurfaceView.setBaseMap(c4083b);
        this.f18241k0 = EnumC4099r.GLSurfaceView;
        m16660b();
    }

    public final void setMapLanguage(MapLanguage mapLanguage) {
        setMapLanguage(mapLanguage, C7600b.m40629c().m40632b() != mapLanguage);
    }

    public void hideInfoWindow(InfoWindow infoWindow) {
        MapView mapView;
        Set<InfoWindow> setKeySet = this.f18225c0.keySet();
        if (infoWindow == null || setKeySet.isEmpty() || !setKeySet.contains(infoWindow)) {
            return;
        }
        View view = infoWindow.f18514c;
        if (view != null) {
            int i10 = C3789g.f18273b[this.f18241k0.ordinal()];
            if (i10 == 1) {
                TextureMapView textureMapView = this.f18237i0;
                if (textureMapView != null) {
                    textureMapView.removeView(view);
                }
            } else if (i10 == 2 && (mapView = this.f18235h0) != null) {
                mapView.removeView(view);
            }
        }
        Marker marker = this.f18225c0.get(infoWindow);
        if (marker != null) {
            marker.remove();
            this.f18224b0.remove(marker.f18755a);
        }
        this.f18225c0.remove(infoWindow);
        this.f18244m.remove(infoWindow);
    }

    public void setCustomTrafficColor(int i10, int i11, int i12, int i13) {
        C4083b c4083b = this.f18234h;
        if (c4083b != null) {
            c4083b.m17614a(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m16660b() {
        this.f18253q0 = false;
        this.f18238j = new CopyOnWriteArrayList();
        this.f18240k = new CopyOnWriteArrayList();
        this.f18242l = new CopyOnWriteArrayList();
        this.f18211O = new CopyOnWriteArrayList<>();
        this.f18224b0 = new ConcurrentHashMap();
        this.f18225c0 = new ConcurrentHashMap();
        this.f18244m = new CopyOnWriteArrayList();
        this.f18251p0 = new Point((int) (SysOSUtil.getDensity() * 40.0f), (int) (SysOSUtil.getDensity() * 40.0f));
        C3790h c3790h = new C3790h();
        this.f18217U = c3790h;
        NetworkUtil.setNetworkUpdate2MapListener(c3790h);
        this.f18228e = new UiSettings(this.f18234h);
        this.f18250p = new C3791i();
        this.f18246n = new C3792j();
        this.f18252q = new C3793k();
        this.f18234h.m17633a(new C3794l());
        this.f18234h.m17632a(new C3795m());
        this.f18234h.m17626a(new C3796n());
        this.f18234h.m17629a(new C3797o());
        this.f18243l0 = this.f18234h.m17602U();
        this.f18245m0 = this.f18234h.m17588G();
    }

    /* JADX INFO: renamed from: b */
    private void m16662b(Overlay overlay) {
        BmLayer bmLayer;
        BmDrawItem bmDrawItem;
        if (overlay == null || this.f18253q0 || (bmLayer = this.f18236i) == null || (bmDrawItem = overlay.mDrawItem) == null) {
            return;
        }
        bmLayer.m40480a(bmDrawItem);
        this.f18236i.m40484b();
        if ((bmDrawItem instanceof BmIconMarker) && ((BmIconMarker) bmDrawItem).m40472d() != null) {
            try {
                ((BmIconMarker) bmDrawItem).m40472d().close();
            } catch (Exception unused) {
                Log.e("BmBitmapResource", "BmBitmapResource close failied");
            }
        }
        try {
            bmDrawItem.close();
        } catch (Exception unused2) {
            Log.e("DrawItem", "DrawItem close failied");
        }
    }

    public void showInfoWindow(InfoWindow infoWindow) {
        showInfoWindow(infoWindow, true);
    }

    /* JADX INFO: renamed from: a */
    private Overlay m16647a(Overlay overlay) {
        if (overlay == null || this.f18253q0 || this.f18236i == null || this.f18234h == null) {
            return null;
        }
        this.f18238j.add(overlay);
        overlay.setBmLayer(this.f18236i);
        BmDrawItem drawItem = overlay.toDrawItem();
        this.f18236i.m40481a(drawItem, drawItem.m40448b());
        this.f18236i.m40484b();
        return overlay;
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMap$p */
    public class C3798p implements InterfaceC7592c {
        public C3798p() {
        }

        @Override // com.baidu.platform.comapi.bmsdk.InterfaceC7592c
        /* JADX INFO: renamed from: a */
        public void mo16733a(BmDrawItem bmDrawItem) {
            InfoWindow.OnInfoWindowClickListener onInfoWindowClickListener;
            if (bmDrawItem instanceof BmArc) {
                BmArc bmArc = (BmArc) bmDrawItem;
                Iterator it = BaiduMap.this.f18206J.iterator();
                while (it.hasNext()) {
                    ((OnArcClickListener) it.next()).onArcClick(bmArc.m40377c());
                }
                return;
            }
            if (bmDrawItem instanceof BmBaseLine) {
                BmBaseLine bmBaseLine = (BmBaseLine) bmDrawItem;
                Iterator it2 = BaiduMap.this.f18200D.iterator();
                while (it2.hasNext()) {
                    ((OnPolylineClickListener) it2.next()).onPolylineClick(bmBaseLine.m40383c());
                }
                return;
            }
            if (bmDrawItem instanceof BmCircle) {
                BmCircle bmCircle = (BmCircle) bmDrawItem;
                bmCircle.m40435e().f18338q = (int) bmCircle.m40441a();
                Iterator it3 = BaiduMap.this.f18202F.iterator();
                while (it3.hasNext()) {
                    ((OnCircleClickListener) it3.next()).onCircleClick(bmCircle.m40435e());
                }
                return;
            }
            if (bmDrawItem instanceof BmPolygon) {
                BmPolygon bmPolygon = (BmPolygon) bmDrawItem;
                bmPolygon.m40505d().f18790w = (int) bmPolygon.m40441a();
                Iterator it4 = BaiduMap.this.f18203G.iterator();
                while (it4.hasNext()) {
                    ((OnPolygonClickListener) it4.next()).onPolygonClick(bmPolygon.m40505d());
                }
                return;
            }
            if (bmDrawItem instanceof BmIconMarker) {
                BmIconMarker bmIconMarker = (BmIconMarker) bmDrawItem;
                String name = bmIconMarker.getName();
                Set<String> setKeySet = BaiduMap.this.f18224b0.keySet();
                if (setKeySet.isEmpty() || !setKeySet.contains(name)) {
                    Iterator it5 = BaiduMap.this.f18198B.iterator();
                    while (it5.hasNext()) {
                        ((OnMarkerClickListener) it5.next()).onMarkerClick(bmIconMarker.m40473e());
                    }
                    Iterator it6 = BaiduMap.this.f18199C.iterator();
                    while (it6.hasNext()) {
                        ((OnMarkerWithBaseUIClickListener) it6.next()).onMarkerClick(bmIconMarker.m40473e());
                    }
                    return;
                }
                for (String str : setKeySet) {
                    if (str != null && str.equals(name)) {
                        InfoWindow infoWindow = (InfoWindow) BaiduMap.this.f18224b0.get(str);
                        if (infoWindow == null || (onInfoWindowClickListener = infoWindow.f18519h) == null) {
                            return;
                        }
                        onInfoWindowClickListener.onInfoWindowClick();
                        return;
                    }
                }
                return;
            }
            if (bmDrawItem instanceof BmTextMarker) {
                BmTextMarker bmTextMarker = (BmTextMarker) bmDrawItem;
                Iterator it7 = BaiduMap.this.f18205I.iterator();
                while (it7.hasNext()) {
                    ((OnTextClickListener) it7.next()).onTextClick(bmTextMarker.m40534d());
                }
                return;
            }
            if (bmDrawItem instanceof BmGround) {
                BmGround bmGround = (BmGround) bmDrawItem;
                Iterator it8 = BaiduMap.this.f18204H.iterator();
                while (it8.hasNext()) {
                    ((OnGroundOverlayClickListener) it8.next()).onGroundOverlayClick(bmGround.m40468c());
                }
                return;
            }
            if (!(bmDrawItem instanceof BmPrism) && (bmDrawItem instanceof BmMultiPoint)) {
                BmMultiPoint bmMultiPoint = (BmMultiPoint) bmDrawItem;
                int iM40495d = bmMultiPoint.m40495d();
                MultiPoint multiPointM40496e = bmMultiPoint.m40496e();
                if (multiPointM40496e == null) {
                    return;
                }
                Iterator it9 = BaiduMap.this.f18201E.iterator();
                while (it9.hasNext()) {
                    ((OnMultiPointClickListener) it9.next()).onMultiPointClick(bmMultiPoint.m40496e(), multiPointM40496e.getMultiPointItem(iM40495d));
                }
            }
        }

        @Override // com.baidu.platform.comapi.bmsdk.InterfaceC7592c
        /* JADX INFO: renamed from: a */
        public void mo16734a(BmDrawItem bmDrawItem, BmBaseUI bmBaseUI) {
            if (bmDrawItem instanceof BmIconMarker) {
                BmIconMarker bmIconMarker = (BmIconMarker) bmDrawItem;
                for (OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener : BaiduMap.this.f18199C) {
                    if (bmIconMarker.m40473e() != null && bmBaseUI != null && bmBaseUI.m40575a() != null) {
                        onMarkerWithBaseUIClickListener.onMarkerClick(bmIconMarker.m40473e(), bmBaseUI.m40575a());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private C4100s m16650a(MapStatusUpdate mapStatusUpdate) {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return null;
        }
        C4100s c4100sM17707y = c4083b.m17707y();
        MapStatus mapStatusM16814a = mapStatusUpdate.m16814a(this.f18234h, getMapStatus());
        if (mapStatusM16814a == null) {
            return null;
        }
        return mapStatusM16814a.m16803b(c4100sM17707y);
    }

    /* JADX INFO: renamed from: a */
    private final void m16655a(MyLocationConfiguration myLocationConfiguration) {
        Bitmap bitmap;
        C4083b c4083b;
        Bitmap bitmap2;
        Bitmap bitmap3;
        C4083b c4083b2 = this.f18234h;
        if (c4083b2 != null) {
            c4083b2.m17666g();
        }
        ArrayList arrayList = new ArrayList();
        if (myLocationConfiguration.isEnableCustom()) {
            if (myLocationConfiguration.getArrow() != null && (bitmap3 = myLocationConfiguration.getArrow().getBitmap()) != null && !bitmap3.isRecycled()) {
                OverlayLocationData overlayLocationData = new OverlayLocationData();
                overlayLocationData.setImage(bitmap3);
                overlayLocationData.setImgHeight(bitmap3.getHeight());
                overlayLocationData.setImgWidth(bitmap3.getWidth());
                overlayLocationData.setImgType("arrowicon");
                overlayLocationData.setImgName("arrowicon_" + bitmap3.hashCode());
                overlayLocationData.setArrowSize(myLocationConfiguration.getArrowSize());
                overlayLocationData.setRotation(1);
                arrayList.add(overlayLocationData);
            }
            if (myLocationConfiguration.getCustomMarker() != null && (bitmap2 = myLocationConfiguration.getCustomMarker().getBitmap()) != null && !bitmap2.isRecycled()) {
                OverlayLocationData overlayLocationData2 = new OverlayLocationData();
                overlayLocationData2.setImage(bitmap2);
                overlayLocationData2.setImgHeight(bitmap2.getHeight());
                overlayLocationData2.setImgWidth(bitmap2.getWidth());
                overlayLocationData2.setImgType("icon");
                overlayLocationData2.setImgName("icon_" + bitmap2.hashCode());
                overlayLocationData2.setMarkerSize(myLocationConfiguration.getMarkerSize());
                overlayLocationData2.setRotation(myLocationConfiguration.isEnableRotation() ? 1 : 0);
                overlayLocationData2.setAnimation(myLocationConfiguration.isNeedAnimation() ? 1 : 0);
                arrayList.add(overlayLocationData2);
            }
            if (myLocationConfiguration.getGifMarker() != null) {
                OverlayLocationData overlayLocationData3 = new OverlayLocationData();
                overlayLocationData3.setImgType("gificon");
                overlayLocationData3.setImgName("gificon");
                overlayLocationData3.setGIFImgPath(myLocationConfiguration.getGifMarker());
                overlayLocationData3.setMarkerSize(myLocationConfiguration.getMarkerSize());
                overlayLocationData3.setRotation(myLocationConfiguration.isEnableRotation() ? 1 : 0);
                overlayLocationData3.setAnimation(myLocationConfiguration.isNeedAnimation() ? 1 : 0);
                arrayList.add(overlayLocationData3);
            }
        } else if (myLocationConfiguration.getCustomMarker() != null && (bitmap = myLocationConfiguration.getCustomMarker().getBitmap()) != null && !bitmap.isRecycled()) {
            OverlayLocationData overlayLocationData4 = new OverlayLocationData();
            overlayLocationData4.setImage(bitmap);
            overlayLocationData4.setImgHeight(bitmap.getHeight());
            overlayLocationData4.setImgWidth(bitmap.getWidth());
            overlayLocationData4.setImgName("icon");
            overlayLocationData4.setRotation(myLocationConfiguration.enableDirection ? 1 : 0);
            arrayList.add(overlayLocationData4);
        }
        if (arrayList.size() <= 0 || (c4083b = this.f18234h) == null) {
            return;
        }
        c4083b.m17636a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m16651a(int i10) {
        if (i10 == 0) {
            return "数据请求成功";
        }
        switch (i10) {
            case 1004:
                return "网络连接错误";
            case 1005:
                return "请求发送错误";
            case 1006:
                return "响应数据读取失败";
            case 1007:
                return "返回响应数据过大，数据溢出";
            case 1008:
                return "当前网络类型有问题";
            case 1009:
                return "数据不一致";
            case 1010:
                return "请求取消";
            case 1011:
                return "网络超时错误";
            case ARPMessageType.MSG_TYPE_MUSIC_RESET /* 1012 */:
                return "网络连接超时";
            case ARPMessageType.MSG_TYPE_MUSIC_RESET_RES /* 1013 */:
                return "网络发送超时";
            case 1014:
                return "网络接收超时";
            case 1015:
                return "DNS解析错误";
            case 1016:
                return "DNS解析超时";
            case 1017:
                return "网络写错误";
            case 1018:
                return "SSL握手错误";
            case 1019:
                return "SSL握手超时";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16691a(HeatMap heatMap) {
        this.f18221Y.lock();
        try {
            HeatMap heatMap2 = this.f18219W;
            if (heatMap2 != null && this.f18234h != null && heatMap == heatMap2) {
                heatMap2.m16769a();
                this.f18219W.m16770c();
                this.f18219W.f18435C = null;
                this.f18234h.m17660e();
                this.f18219W = null;
                this.f18234h.m17686n(false);
            }
        } finally {
            this.f18221Y.unlock();
        }
    }

    /* JADX INFO: renamed from: a */
    private Point m16643a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIntValue = 0;
        int iIntValue2 = 0;
        for (String str2 : str.replaceAll("^\\{", "").replaceAll("\\}$", "").split(SystemInfoUtil.COMMA)) {
            String[] strArrSplit = str2.replaceAll("\"", "").split(SystemInfoUtil.COLON);
            if ("x".equals(strArrSplit[0])) {
                iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
            }
            if ("y".equals(strArrSplit[0])) {
                iIntValue2 = Integer.valueOf(strArrSplit[1]).intValue();
            }
        }
        return new Point(iIntValue, iIntValue2);
    }

    /* JADX INFO: renamed from: a */
    private BitmapDescriptor m16644a(InfoWindow infoWindow) {
        View view = infoWindow.f18514c;
        if (view != null && infoWindow.f18525n) {
            if (infoWindow.f18522k) {
                if (infoWindow.f18523l <= 0) {
                    infoWindow.f18523l = SysOSUtil.getDensityDpi();
                }
                return BitmapDescriptorFactory.fromViewWithDpi(infoWindow.f18514c, infoWindow.f18523l);
            }
            return BitmapDescriptorFactory.fromView(view);
        }
        return infoWindow.f18513b;
    }

    /* JADX INFO: renamed from: a */
    public boolean m16693a() {
        C4083b c4083b = this.f18234h;
        if (c4083b == null) {
            return false;
        }
        return c4083b.m17655c();
    }

    /* JADX INFO: renamed from: a */
    public void m16692a(TileOverlay tileOverlay) {
        this.f18223a0.lock();
        if (tileOverlay != null) {
            try {
                if (this.f18218V == tileOverlay) {
                    tileOverlay.m16911c();
                    tileOverlay.f19058c = null;
                    C4083b c4083b = this.f18234h;
                    if (c4083b != null) {
                        c4083b.m17603V();
                    }
                }
            } finally {
                this.f18218V = null;
                this.f18223a0.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16657a(ParticleEffectType particleEffectType) {
        BitmapDescriptor bitmapDescriptorFromAsset;
        if (ParticleEffectType.Flower == particleEffectType && !f18195b && (bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset("flower.png")) != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("total", 1);
            bundle.putBundle(String.format("texture_%d", 0), bitmapDescriptorFromAsset.m16739a());
            if (this.f18234h.m17641a(particleEffectType, bundle)) {
                f18195b = true;
            }
        }
        if (ParticleEffectType.Fireworks != particleEffectType || f18196c) {
            return;
        }
        BitmapDescriptor bitmapDescriptorFromAsset2 = BitmapDescriptorFactory.fromAsset("firework_bullet.png");
        BitmapDescriptor bitmapDescriptorFromAsset3 = BitmapDescriptorFactory.fromAsset("firework_tail.png");
        if (bitmapDescriptorFromAsset2 == null || bitmapDescriptorFromAsset3 == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("total", 2);
        bundle2.putBundle(String.format("texture_%d", 0), bitmapDescriptorFromAsset2.m16739a());
        bundle2.putBundle(String.format("texture_%d", 1), bitmapDescriptorFromAsset3.m16739a());
        if (this.f18234h.m17641a(particleEffectType, bundle2)) {
            f18196c = true;
        }
    }
}
