package com.baidu.platform.comapi.map;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.map.OverlayUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.commonutils.C4077a;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.location.CoordinateUtil;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.p177b0.C7644a;
import com.baidu.platform.comapi.map.p177b0.C7645b;
import com.baidu.platform.comapi.map.p177b0.C7646c;
import com.baidu.platform.comapi.map.p177b0.C7647d;
import com.baidu.platform.comapi.map.p178c0.C7650b;
import com.baidu.platform.comapi.map.p178c0.C7651c;
import com.baidu.platform.comapi.util.AbstractHandlerC7696i;
import com.baidu.platform.comapi.util.C7686a;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MapController {
    public static final String ANDROID_SDK_LAYER_TAG = "android_sdk";
    public static final String CITY_AREA_TAG = "cityarea";
    public static final String COMPASS_LAYER_TAG = "compass";
    public static final String DEFAULT_LAYER_TAG = "default";
    public static final String DYNAMIC_MAP_LAYER_TAG = "dynamicmap";
    public static final String FOOTSURFACE_LAYER_TAG = "footsurface";
    public static final String HEATMAP_LAYER_TAG = "heatmap";
    public static final String ITEM_LAYER_TAG = "item";
    public static final String ITSROUTE_LAYER_TAG = "itsroute";
    public static final String LOCAL_LIMIT_MAP_LAYER_TAG = "dynamiclimit";
    public static final String LOCATION_LAYER_TAG = "location";
    public static final int MSG_LONGLINK_CONNECT = 1;
    public static final int MSG_LONGLINK_DISCONNECT = 2;
    public static final String POISON_LAYER_TAG = "poison";
    public static final String POPUP_LAYER_TAG = "popup";
    public static final String RTPOPUP_LAYER_TAG = "rtpopup";
    public static final String RT_POPUP_LAYER_TAG = "rtpopup";
    public static final String SHARELOCATION_BUBBLE = "smshare";
    public static final String STREETPOPUP_LAYER_TAG = "streetpopup";
    public static final String STREETROUTE_LAYER_TAG = "streetroute";

    /* JADX INFO: renamed from: a */
    private static final String f36823a = "MapController";

    /* JADX INFO: renamed from: b */
    private static boolean f36824b = true;

    /* JADX INFO: renamed from: c */
    private static float f36825c = 0.0f;

    /* JADX INFO: renamed from: d */
    private static float f36826d = 0.0f;

    /* JADX INFO: renamed from: e */
    private static boolean f36827e = false;

    /* JADX INFO: renamed from: f */
    private static long f36828f = 0;

    /* JADX INFO: renamed from: g */
    private static List<AppBaseMap> f36829g = new ArrayList();
    public static boolean isCompass = false;
    public static boolean mLocIconOnScreen = true;
    public static boolean m_registered_SENSOR_ORIENTATION;

    /* JADX INFO: renamed from: N */
    private long f36843N;

    /* JADX INFO: renamed from: d0 */
    SoftReference<MapViewInterface> f36859d0;

    /* JADX INFO: renamed from: e0 */
    NaviMapViewListener f36860e0;

    /* JADX INFO: renamed from: f0 */
    private long f36861f0;

    /* JADX INFO: renamed from: h */
    private C7651c f36863h;
    public boolean mHasBmDrawItemDraging;
    public boolean mHasMapObjDraging;
    public boolean mIsMapLoadFinish;
    public boolean mIsMapLoadStart;
    public InterfaceC7678w mOverlayListener;

    /* JADX INFO: renamed from: o */
    private MapFirstFrameCallback f36873o;

    /* JADX INFO: renamed from: q */
    private Point f36875q;

    /* JADX INFO: renamed from: r */
    private LatLng f36876r;

    /* JADX INFO: renamed from: x */
    private Handler f36882x;

    /* JADX INFO: renamed from: i */
    private boolean f36865i = true;

    /* JADX INFO: renamed from: j */
    private boolean f36867j = true;

    /* JADX INFO: renamed from: k */
    int f36869k = 0;

    /* JADX INFO: renamed from: l */
    private int f36870l = 1;

    /* JADX INFO: renamed from: m */
    private int f36871m = 1;

    /* JADX INFO: renamed from: n */
    private boolean f36872n = false;

    /* JADX INFO: renamed from: p */
    private boolean f36874p = false;

    /* JADX INFO: renamed from: s */
    private boolean f36877s = false;

    /* JADX INFO: renamed from: t */
    private boolean f36878t = false;

    /* JADX INFO: renamed from: u */
    private boolean f36879u = false;

    /* JADX INFO: renamed from: v */
    private AppBaseMap f36880v = null;

    /* JADX INFO: renamed from: w */
    private long f36881w = 0;
    public int nearlyRadius = 20;

    /* JADX INFO: renamed from: A */
    private boolean f36830A = false;

    /* JADX INFO: renamed from: B */
    private boolean f36831B = false;

    /* JADX INFO: renamed from: C */
    private boolean f36832C = false;

    /* JADX INFO: renamed from: D */
    private boolean f36833D = false;

    /* JADX INFO: renamed from: E */
    private C7627a f36834E = new C7627a();

    /* JADX INFO: renamed from: F */
    private boolean f36835F = true;

    /* JADX INFO: renamed from: G */
    private boolean f36836G = false;

    /* JADX INFO: renamed from: H */
    private boolean f36837H = true;

    /* JADX INFO: renamed from: I */
    private boolean f36838I = true;

    /* JADX INFO: renamed from: J */
    private boolean f36839J = false;

    /* JADX INFO: renamed from: K */
    private float f36840K = -1.0f;

    /* JADX INFO: renamed from: L */
    private float f36841L = -1.0f;

    /* JADX INFO: renamed from: M */
    private float f36842M = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: O */
    private boolean f36844O = false;

    /* JADX INFO: renamed from: P */
    private boolean f36845P = false;

    /* JADX INFO: renamed from: Q */
    private boolean f36846Q = false;

    /* JADX INFO: renamed from: R */
    private boolean f36847R = true;

    /* JADX INFO: renamed from: S */
    private boolean f36848S = true;

    /* JADX INFO: renamed from: T */
    private boolean f36849T = true;

    /* JADX INFO: renamed from: U */
    private boolean f36850U = true;
    public boolean mIsInertialAnimation = true;

    /* JADX INFO: renamed from: V */
    private boolean f36851V = false;

    /* JADX INFO: renamed from: W */
    MapViewListener f36852W = null;

    /* JADX INFO: renamed from: X */
    CaptureMapListener f36853X = null;

    /* JADX INFO: renamed from: Y */
    InterfaceC7662g f36854Y = null;

    /* JADX INFO: renamed from: Z */
    InterfaceC7680y f36855Z = null;

    /* JADX INFO: renamed from: a0 */
    MapRenderModeChangeListener f36856a0 = null;

    /* JADX INFO: renamed from: b0 */
    EngineMsgListener f36857b0 = null;

    /* JADX INFO: renamed from: c0 */
    MapViewSurfaceListener f36858c0 = null;
    public float mMaxZoomLevel = 22.0f;
    public float mMinZoomLevel = 4.0f;
    public boolean mIsMoving = false;
    public boolean mIsAnimating = false;

    /* JADX INFO: renamed from: g0 */
    private boolean f36862g0 = false;

    /* JADX INFO: renamed from: h0 */
    private boolean f36864h0 = false;

    /* JADX INFO: renamed from: i0 */
    private C7650b f36866i0 = new C7650b(this);

    /* JADX INFO: renamed from: j0 */
    private MapControlMode f36868j0 = MapControlMode.DEFAULT;
    public List<InterfaceC7677v> mListeners = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: y */
    private int f36883y = SysOSUtil.getInstance().getScreenWidth();

    /* JADX INFO: renamed from: z */
    private int f36884z = SysOSUtil.getInstance().getScreenHeight();

    public enum HeatMapType {
        CITY(0),
        SCENERY(1),
        CEMETERY(2);


        /* JADX INFO: renamed from: b */
        private final int f36886b;

        HeatMapType(int i10) {
            this.f36886b = i10;
        }

        public int getId() {
            return this.f36886b;
        }
    }

    public enum MapControlMode {
        DEFAULT(1),
        INDOOR(2),
        STREET(3),
        STREET_WAITING(4);


        /* JADX INFO: renamed from: b */
        private final int f36888b;

        MapControlMode(int i10) {
            this.f36888b = i10;
        }
    }

    public interface MapFirstFrameCallback {
        void onFirstFrameDrawing(MapController mapController);
    }

    public enum MapLayerType {
        DEFAULT(1),
        SATELLITE(2),
        INDOOR(3),
        STREET(5);


        /* JADX INFO: renamed from: b */
        private final int f36890b;

        MapLayerType(int i10) {
            this.f36890b = i10;
        }
    }

    public enum MapSceneMode {
        DEFAULT(0),
        POI(1),
        ROUTE(2),
        INTERNAL(3),
        INDOOR(7);


        /* JADX INFO: renamed from: b */
        private final int f36892b;

        MapSceneMode(int i10) {
            this.f36892b = i10;
        }

        public int getMode() {
            return this.f36892b;
        }
    }

    public enum MapStyleMode {
        DEFAULT(1),
        SEARCH_POI(2),
        SEARCH_ROUTE(3),
        NAV_DAY(4),
        NAV_NIGHT(5),
        WALK_DAY(6),
        INTERNAL(7),
        INTERNAL_SPECIAL(8),
        FOOT_PRINT(9);


        /* JADX INFO: renamed from: b */
        private final int f36894b;

        MapStyleMode(int i10) {
            this.f36894b = i10;
        }

        public int getMode() {
            return this.f36894b;
        }
    }

    public enum RecommendPoiScene {
        BASE(0),
        INTERNATIONAL(1);

        public int value;

        RecommendPoiScene(int i10) {
            this.value = i10;
        }
    }

    public enum RecycleMemoryLevel {
        NORMAL(0),
        FULL(1);


        /* JADX INFO: renamed from: b */
        private final int f36897b;

        RecycleMemoryLevel(int i10) {
            this.f36897b = i10;
        }

        public int getLevel() {
            return this.f36897b;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapController$a */
    public class C7627a {

        /* JADX INFO: renamed from: a */
        public boolean f36898a = false;

        /* JADX INFO: renamed from: b */
        float f36899b = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: c */
        GeoPoint f36900c;

        /* JADX INFO: renamed from: d */
        com.baidu.platform.comapi.basestruct.Point f36901d;

        public C7627a() {
        }

        /* JADX INFO: renamed from: a */
        public void m40761a() {
            this.f36898a = false;
            this.f36899b = LlmConfig.TEMPERATURE_MIN;
            this.f36900c = null;
            this.f36901d = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapController$b */
    @SuppressLint({"HandlerLeak"})
    public class HandlerC7628b extends AbstractHandlerC7696i {

        /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapController$b$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ MapStatus f36904a;

            public a(MapStatus mapStatus) {
                this.f36904a = mapStatus;
            }

            @Override // java.lang.Runnable
            public void run() {
                GeoPoint geoPointFromPixels = (MapController.this.getMapView() == null || MapController.this.getMapView().getProjection() == null) ? null : MapController.this.f36859d0.get().getProjection().fromPixels(this.f36904a.winRound.left + (MapController.this.getScreenWidth() / 2), this.f36904a.winRound.top + (MapController.this.getScreenHeight() / 2));
                if (geoPointFromPixels != null) {
                    MapController.CleanAfterDBClick(MapController.this.f36881w, (float) geoPointFromPixels.getLongitudeE6(), (float) geoPointFromPixels.getLatitudeE6());
                }
                MapController.this.f36845P = false;
            }
        }

        /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapController$b$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C4100s mapStatusInner = MapController.this.getMapStatusInner();
                if (MapController.this.mListeners != null) {
                    for (int i10 = 0; i10 < MapController.this.mListeners.size(); i10++) {
                        InterfaceC7677v interfaceC7677v = MapController.this.mListeners.get(i10);
                        if (interfaceC7677v != null) {
                            interfaceC7677v.mo16725d();
                            MapController.this.f36844O = true;
                            interfaceC7677v.mo16706a(mapStatusInner);
                        }
                    }
                }
            }
        }

        public HandlerC7628b() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.AbstractHandlerC7696i
        /* JADX INFO: renamed from: a */
        public void mo16916a(Message message) {
            boolean z10;
            MapController mapController;
            NaviMapViewListener naviMapViewListener;
            NaviMapViewListener naviMapViewListener2;
            InterfaceC7678w interfaceC7678w;
            InterfaceC7662g interfaceC7662g;
            CaptureMapListener captureMapListener;
            if (message.what == 4000 && (captureMapListener = MapController.this.f36853X) != null) {
                captureMapListener.onGetCaptureMap(message.arg2 == 1);
            }
            if (message.what == 519 && (interfaceC7662g = MapController.this.f36854Y) != null) {
                interfaceC7662g.m40897a();
            }
            if (message.what == 65304 && (interfaceC7678w = MapController.this.mOverlayListener) != null) {
                interfaceC7678w.mo16703a(message.arg2);
            }
            int i10 = message.what;
            if (i10 == 39) {
                if (((Long) message.obj).longValue() != MapController.this.f36881w) {
                    return;
                }
                int i11 = message.arg1;
                if (i11 == 2) {
                    if (MapController.this.mListeners == null) {
                        return;
                    }
                    int i12 = 0;
                    while (true) {
                        int size = MapController.this.mListeners.size();
                        mapController = MapController.this;
                        if (i12 >= size) {
                            break;
                        }
                        InterfaceC7677v interfaceC7677v = mapController.mListeners.get(i12);
                        if (interfaceC7677v != null) {
                            interfaceC7677v.mo16716b();
                        }
                        i12++;
                    }
                    mapController.mIsMoving = false;
                    mapController.mIsAnimating = false;
                } else if (i11 == 100) {
                    if (MapController.this.f36845P) {
                        SoftReference<MapViewInterface> softReference = MapController.this.f36859d0;
                        if (softReference == null || softReference.get() == null) {
                            return;
                        } else {
                            MapTaskManager.getDefaultThreadPool().execute(new a(MapController.this.getMapStatus()));
                        }
                    }
                    if (MapController.this.f36846Q) {
                        MapController.this.f36846Q = false;
                    }
                    MapController.this.f36831B = false;
                    MapController mapController2 = MapController.this;
                    mapController2.mIsMoving = false;
                    mapController2.mIsAnimating = false;
                    if (mapController2.getMapViewListener() != null) {
                        MapController.this.getMapViewListener().onMapAnimationFinish();
                    }
                    if (MapController.this.isNaviMode() && (naviMapViewListener = MapController.this.f36860e0) != null) {
                        naviMapViewListener.onMapAnimationFinish();
                    }
                    MapController mapController3 = MapController.this;
                    if (mapController3.mListeners != null && mapController3.f36844O) {
                        C4100s mapStatusInner = MapController.this.getMapStatusInner();
                        for (int i13 = 0; i13 < MapController.this.mListeners.size(); i13++) {
                            InterfaceC7677v interfaceC7677v2 = MapController.this.mListeners.get(i13);
                            if (interfaceC7677v2 != null) {
                                interfaceC7677v2.mo16706a(mapStatusInner);
                            }
                        }
                    }
                } else if (i11 == 200) {
                    MapController.this.mIsMoving = false;
                } else if (i11 != 300) {
                    if (i11 != 400) {
                        MapRenderModeChangeListener mapRenderModeChangeListener = MapController.this.f36856a0;
                        if (mapRenderModeChangeListener != null) {
                            mapRenderModeChangeListener.onMapRenderModeChange(i11);
                        }
                        if (MapController.this.isNaviMode() && (naviMapViewListener2 = MapController.this.f36860e0) != null) {
                            naviMapViewListener2.onMapRenderModeChange(message.arg1);
                        }
                    } else {
                        for (int i14 = 0; i14 < MapController.this.mListeners.size(); i14++) {
                            InterfaceC7677v interfaceC7677v3 = MapController.this.mListeners.get(i14);
                            if (interfaceC7677v3 != null) {
                                interfaceC7677v3.onFirstMapTileLoaded();
                            }
                        }
                    }
                } else if (MapController.this.f36873o != null) {
                    MapController.this.f36873o.onFirstFrameDrawing(MapController.this);
                }
                MapController mapController4 = MapController.this;
                if (!mapController4.mIsMapLoadFinish && mapController4.f36884z > 0 && MapController.this.f36883y > 0 && MapController.this.getMapView() != null && MapController.this.getMapView().getProjection() != null && MapController.this.getMapView().getProjection().fromPixels(0, 0) != null) {
                    MapController.this.mIsMapLoadFinish = true;
                    MapTaskManager.postToMainThread(new b(), 0L);
                }
                if (MapController.this.mListeners != null) {
                    for (int i15 = 0; i15 < MapController.this.mListeners.size(); i15++) {
                        InterfaceC7677v interfaceC7677v4 = MapController.this.mListeners.get(i15);
                        if (interfaceC7677v4 != null) {
                            interfaceC7677v4.mo16721c();
                        }
                    }
                }
            } else if (i10 == 41) {
                if (((Long) message.obj).longValue() != MapController.this.f36881w) {
                    return;
                }
                MapController mapController5 = MapController.this;
                if (mapController5.mListeners == null) {
                    return;
                }
                if (mapController5.mIsMoving || mapController5.mIsAnimating) {
                    C4100s mapStatusInner2 = mapController5.getMapStatusInner();
                    for (int i16 = 0; i16 < MapController.this.mListeners.size(); i16++) {
                        InterfaceC7677v interfaceC7677v5 = MapController.this.mListeners.get(i16);
                        if (interfaceC7677v5 != null) {
                            interfaceC7677v5.mo16717b(mapStatusInner2);
                        }
                    }
                }
            } else if (i10 == 2082) {
                int i17 = message.arg1;
                if (i17 == 1003) {
                    z10 = true;
                    i17 = 0;
                } else {
                    z10 = false;
                }
                if (OpenLogUtil.isMapLogEnable()) {
                    C4077a.m17512a().m17515a("onMapRenderValidFrame isValid = " + z10 + "; errorCode = " + i17);
                }
                if (MapController.this.mListeners != null) {
                    for (int i18 = 0; i18 < MapController.this.mListeners.size(); i18++) {
                        InterfaceC7677v interfaceC7677v6 = MapController.this.mListeners.get(i18);
                        if (interfaceC7677v6 != null) {
                            interfaceC7677v6.mo16710a(z10, i17);
                        }
                    }
                }
            }
            if (message.what == 512) {
                int i19 = message.arg1;
                if (MapController.this.getMapViewListener() != null) {
                    MapController.this.getMapViewListener().onClickedPopup(i19);
                }
            }
            if (message.what == 50) {
                if (OpenLogUtil.isMapLogEnable()) {
                    C4077a.m17512a().m17515a("EngineMeassage IndoorMap msg.what = " + message.what + "; msg.arg1 = " + message.arg1);
                }
                MapController mapController6 = MapController.this;
                EngineMsgListener engineMsgListener = mapController6.f36857b0;
                if (engineMsgListener != null) {
                    int i20 = message.arg1;
                    if (i20 == 1) {
                        MapController.this.f36857b0.onEnterIndoorMapMode(mapController6.getFocusedBaseIndoorMapInfo());
                    } else if (i20 == 0) {
                        engineMsgListener.onExitIndoorMapMode();
                    }
                }
                MapController mapController7 = MapController.this;
                if (mapController7.mListeners == null) {
                    return;
                }
                IndoorMapInfo focusedBaseIndoorMapInfo = mapController7.getFocusedBaseIndoorMapInfo();
                for (int i21 = 0; i21 < MapController.this.mListeners.size(); i21++) {
                    InterfaceC7677v interfaceC7677v7 = MapController.this.mListeners.get(i21);
                    if (interfaceC7677v7 != null) {
                        int i22 = message.arg1;
                        if (i22 == 0) {
                            interfaceC7677v7.mo16709a(false);
                            MapController.this.mMaxZoomLevel = 22.0f;
                        } else if (i22 == 1) {
                            if (MapController.this.getMapStatus().level < 18.0f || focusedBaseIndoorMapInfo == null) {
                                interfaceC7677v7.mo16709a(false);
                                MapController.this.mMaxZoomLevel = 22.0f;
                            } else {
                                interfaceC7677v7.mo16709a(true);
                                MapController.this.mMaxZoomLevel = 22.0f;
                            }
                        }
                    }
                }
            }
            if (message.what == 51) {
                MapController.this.setNetStatus(message.arg1);
            }
            if (message.what == 65301) {
                MapController mapController8 = MapController.this;
                if (mapController8.f36857b0 != null) {
                    int i23 = message.arg1;
                    if (i23 == 1) {
                        mapController8.getMapBarData();
                    } else if (i23 == 0) {
                        C7686a.m40963a().m40966a(new C7641a());
                    }
                }
            }
        }
    }

    public MapController() {
        this.f36882x = null;
        this.f36882x = new HandlerC7628b();
        m40744b();
    }

    public static native int CleanAfterDBClick(long j10, float f10, float f11);

    public static int GetAdaptKeyCode(int i10) {
        switch (i10) {
            case 19:
                return 17;
            case 20:
                return 19;
            case 21:
                return 16;
            case 22:
                return 18;
            default:
                return 0;
        }
    }

    public static native int MapProc(long j10, int i10, int i11, int i12, int i13, int i14, double d10, double d11, double d12, double d13);

    /* JADX WARN: Code duplicated, block: B:104:0x019c A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:107:0x01be A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01cb A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e4 A[Catch: JSONException -> 0x0104, TRY_ENTER, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01eb A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01fb A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0202 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:123:0x020a A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0213  */
    /* JADX WARN: Code duplicated, block: B:129:0x021e A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:131:0x022c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0235 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:134:0x023e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0247 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0253 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0285 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0296 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02a6 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02b6 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:157:0x02c6 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02d6 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:163:0x02e6 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:166:0x02f8 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0308 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0318 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0326 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0334 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0344 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0354 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:187:0x036f A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:190:0x038a A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:193:0x039a A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:196:0x03aa A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:199:0x03ba A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:202:0x03ca A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:203:0x03d5 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:206:0x03df A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:207:0x03e8 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:210:0x03f2 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:211:0x03fb A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0405 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:215:0x040e A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:218:0x0418 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0421 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:222:0x042b A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0434 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:226:0x043e A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:227:0x0447 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:230:0x0451 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:233:0x0461 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:234:0x046a A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0474 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:238:0x047d A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0487 A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0490  */
    /* JADX WARN: Code duplicated, block: B:247:0x049b A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:248:0x04a4 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:251:0x04ae A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:252:0x04b7 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:255:0x04c1 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:256:0x04ca A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:259:0x04d4 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:262:0x04e0 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:264:0x0501 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:269:0x0512  */
    /* JADX WARN: Code duplicated, block: B:271:0x0515  */
    /* JADX WARN: Code duplicated, block: B:382:0x066f A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:384:0x067d A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:390:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:392:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:429:0x0705 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:431:0x070b A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:450:0x0765 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:452:0x076b A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:453:0x0773 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:455:0x0779 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:456:0x0782 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:458:0x0788 A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:468:0x06a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x0680 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private boolean m40740a(int i10, int i11) {
        int intY;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i12;
        int i13;
        ArrayList arrayList8;
        JSONObject jSONObject;
        int i14;
        MapObj mapObj;
        ItsMapObj itsMapObj;
        com.baidu.platform.comapi.basestruct.Point pointComplexPtToPoint;
        double intX;
        double intY2;
        JSONObject jSONObject2;
        NaviMapViewListener naviMapViewListener;
        NaviMapViewListener naviMapViewListener2;
        if (!m40739a()) {
            return false;
        }
        if (getMapViewListener() == null && this.f36860e0 == null) {
            return false;
        }
        int zoomUnitsInMeter = (int) (((double) this.nearlyRadius) * getZoomUnitsInMeter());
        int intX2 = i10;
        com.baidu.platform.comapi.basestruct.Point pointOnTapInterception = (!isNaviMode() || (naviMapViewListener2 = this.f36860e0) == null) ? null : naviMapViewListener2.onTapInterception(new com.baidu.platform.comapi.basestruct.Point(intX2, i11));
        if (pointOnTapInterception != null) {
            intX2 = pointOnTapInterception.getIntX();
            intY = pointOnTapInterception.getIntY();
        } else {
            intY = i11;
        }
        int i15 = intX2;
        String strGetNearlyObjID = this.f36880v.GetNearlyObjID(-1L, i15, intY, zoomUnitsInMeter);
        if (strGetNearlyObjID == null) {
            return false;
        }
        if (isNaviMode() && (naviMapViewListener = this.f36860e0) != null && naviMapViewListener.onItemClick(strGetNearlyObjID, i15, intY)) {
            return true;
        }
        try {
            JSONObject jSONObject3 = new JSONObject(strGetNearlyObjID);
            ArrayList arrayList9 = new ArrayList();
            if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_MCAR) && (jSONObject2 = jSONObject3.getJSONObject(MapBundleKey.MapObjKey.OBJ_MCAR)) != null) {
                ArrayList arrayList10 = new ArrayList();
                MapObj mapObj2 = new MapObj();
                mapObj2.routeType = MapBundleKey.MapObjKey.OBJ_MCAR;
                if (jSONObject2.has("id")) {
                    mapObj2.routeId = jSONObject2.getInt("id");
                }
                if (jSONObject2.has("status")) {
                    mapObj2.status = jSONObject2.getInt("status");
                }
                if (jSONObject2.has("in")) {
                    mapObj2.index = jSONObject2.getInt("in");
                }
                arrayList10.add(mapObj2);
                if (getMapViewListener() != null) {
                    getMapViewListener().onClickedRouteObj(arrayList10);
                }
                return true;
            }
            JSONArray jSONArray = jSONObject3.getJSONArray("dataset");
            int i16 = ((JSONObject) jSONArray.get(0)).getInt("ty");
            try {
                if (i16 != 22) {
                    if (i16 == 3 || i16 == 13 || i16 == 14 || i16 == 16 || i16 == 15 || i16 == 4 || i16 == 103 || i16 == 25 || i16 == 31 || i16 == 104 || i16 == 5000 || i16 == 6018 || i16 == 6019) {
                        arrayList = new ArrayList();
                        arrayList2 = null;
                        arrayList4 = null;
                        arrayList6 = null;
                        arrayList7 = null;
                        arrayList5 = null;
                    } else {
                        if (i16 == 8 || i16 == 1 || i16 == 2) {
                            arrayList3 = new ArrayList();
                        } else if (i16 == 6) {
                            arrayList6 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList7 = null;
                            arrayList5 = null;
                        } else if (i16 == 24) {
                            arrayList7 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList6 = null;
                            arrayList5 = null;
                        } else if (i16 == 1239) {
                            arrayList3 = new ArrayList();
                        } else if (i16 == 7000) {
                            arrayList5 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList6 = null;
                            arrayList7 = null;
                        } else {
                            arrayList2 = null;
                        }
                        arrayList4 = arrayList3;
                        arrayList2 = null;
                        arrayList = null;
                        arrayList6 = null;
                        arrayList7 = null;
                        arrayList5 = null;
                    }
                    i12 = -1;
                    i13 = 0;
                    while (true) {
                        if (i13 < jSONArray.length()) {
                            jSONObject = (JSONObject) jSONArray.get(i13);
                            i14 = jSONObject.getInt("ty");
                            if (i14 == 26) {
                                jSONArray = jSONArray;
                                arrayList9 = arrayList9;
                                arrayList2 = arrayList2;
                                i13 = i13;
                                arrayList = arrayList;
                                arrayList4 = arrayList4;
                                arrayList6 = arrayList6;
                                arrayList7 = arrayList7;
                                arrayList5 = arrayList5;
                            } else {
                                mapObj = new MapObj();
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LAYER_ID)) {
                                    mapObj.layer_id = (int) jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_LAYER_ID);
                                } else {
                                    mapObj.layer_id = 0;
                                }
                                if (jSONObject.has("ud")) {
                                    mapObj.strUid = jSONObject.getString("ud");
                                } else {
                                    mapObj.strUid = "";
                                }
                                mapObj.strText = jSONObject.optString("tx");
                                if (jSONObject.has("in")) {
                                    mapObj.nIndex = jSONObject.getInt("in");
                                } else if (jSONObject.has("index")) {
                                    mapObj.nIndex = jSONObject.getInt("index");
                                } else {
                                    try {
                                        mapObj.nIndex = 0;
                                    } catch (JSONException unused) {
                                        return false;
                                    }
                                }
                                if (jSONObject.has("geo")) {
                                    pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject.getString("geo"));
                                    com.baidu.platform.comapi.basestruct.Point point = mapObj.geoPt;
                                    if (pointComplexPtToPoint == null) {
                                        intX = 0.0d;
                                    } else {
                                        intX = pointComplexPtToPoint.getIntX();
                                    }
                                    if (pointComplexPtToPoint == null) {
                                        intY2 = 0.0d;
                                    } else {
                                        intY2 = pointComplexPtToPoint.getIntY();
                                    }
                                    point.setTo(intX, intY2);
                                } else {
                                    jSONArray = jSONArray;
                                    i13 = i13;
                                    if (!jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTX) && jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTY)) {
                                        mapObj.geoPt.setTo((int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                        mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                                    }
                                    if (jSONObject.has("indoorpoi")) {
                                        mapObj.indoorpoi = jSONObject.getBoolean("indoorpoi");
                                    }
                                    if (jSONObject.has("onlineType")) {
                                        mapObj.poiOnlineType = jSONObject.getInt("onlineType");
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                        mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                                    }
                                    if (jSONObject.has("ts")) {
                                        mapObj.sltime = jSONObject.getInt("ts");
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                        mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                                        mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                                    }
                                    mapObj.nType = i14;
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                        mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                        mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                        mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                                    }
                                    if (jSONObject.has("ud")) {
                                        mapObj.ssPoiUid = jSONObject.getString("ud");
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                        mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                                    }
                                    if (jSONObject.has("dis")) {
                                        mapObj.offset = jSONObject.getInt("dis");
                                    }
                                    if (jSONObject.has("x")) {
                                        mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                        mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                                    }
                                    if (jSONObject.has("y")) {
                                        mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                        mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                                    }
                                    if (jSONObject.has("z")) {
                                        mapObj.ssZ = jSONObject.getInt("z");
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                                        mapObj.ssRotation = jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                        mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                        mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                                    }
                                    if (jSONObject.has("src")) {
                                        int i17 = jSONObject.getInt("src");
                                        mapObj.dynamicSrc = i17;
                                        i12 = i17;
                                    } else {
                                        mapObj.dynamicSrc = -1;
                                    }
                                    if (jSONObject.has("ad")) {
                                        mapObj.f36907ad = jSONObject.getInt("ad");
                                    } else {
                                        mapObj.f36907ad = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                        mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                                    } else {
                                        mapObj.adstyle = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                        mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                                    } else {
                                        mapObj.qid = "";
                                    }
                                    if (jSONObject.has("puid")) {
                                        mapObj.puid = jSONObject.getString("puid");
                                    } else {
                                        mapObj.puid = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                        mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                                    } else {
                                        mapObj.dysrc = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                        mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                                    } else {
                                        mapObj.dystge = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                        mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                        mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                                    } else {
                                        mapObj.adLog = "";
                                    }
                                    if (jSONObject.has("url")) {
                                        mapObj.url = jSONObject.getString("url");
                                    } else {
                                        mapObj.url = "";
                                    }
                                    if (jSONObject.has("style_id")) {
                                        mapObj.style_id = jSONObject.getInt("style_id");
                                    } else {
                                        try {
                                            mapObj.style_id = 0;
                                        } catch (JSONException unused2) {
                                            return false;
                                        }
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                        mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                                    } else {
                                        mapObj.level = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                        mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                                    } else {
                                        mapObj.clickAction = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                        mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                                    } else {
                                        mapObj.exJson = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                        mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                                    }
                                    if (i16 == 22) {
                                        itsMapObj = new ItsMapObj();
                                        itsMapObj.baseMapObj = mapObj;
                                        itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                        itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                        itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                        if (arrayList2 != 0) {
                                            arrayList2.add(itsMapObj);
                                        }
                                        arrayList6 = arrayList6;
                                    } else if (i16 == 3 && i16 != 13 && i16 != 14 && i16 != 16 && i16 != 15 && i16 != 4 && i16 != 103 && i16 != 25 && i16 != 31 && i16 != 104 && i16 != 5000 && i16 != 6018 && i16 != 6019) {
                                        if (i16 == 8 || i16 == 1 || i16 == 2) {
                                            arrayList4 = arrayList4;
                                            arrayList6 = arrayList6;
                                            arrayList7 = arrayList7;
                                            arrayList5 = arrayList5;
                                            arrayList9 = arrayList9;
                                            if (arrayList4 != null) {
                                                arrayList4.add(mapObj);
                                            }
                                        } else {
                                            if (i16 == 6) {
                                                arrayList6 = arrayList6;
                                                if (arrayList6 != null) {
                                                    arrayList6.add(mapObj);
                                                }
                                            } else {
                                                arrayList6 = arrayList6;
                                                if (i16 == 24) {
                                                    arrayList7 = arrayList7;
                                                    if (arrayList7 != null) {
                                                        arrayList7.add(mapObj);
                                                    }
                                                    arrayList = arrayList;
                                                    arrayList4 = arrayList4;
                                                    arrayList5 = arrayList5;
                                                } else {
                                                    arrayList7 = arrayList7;
                                                    if (i16 == 1234 || i16 == 1236 || i16 == 2000 || i16 == 2001) {
                                                        arrayList4 = arrayList4;
                                                        getMapViewListener().onClickedStreetIndoorPoi(mapObj);
                                                    } else {
                                                        if (i16 == 1235) {
                                                            if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickStreetArrow(mapObj);
                                                            }
                                                        } else if (i16 == 2002) {
                                                            if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickStreetSurface(mapObj);
                                                            }
                                                        } else if (i16 == 1239) {
                                                            arrayList4 = arrayList4;
                                                            if (arrayList4 != null) {
                                                                arrayList4.add(mapObj);
                                                            }
                                                            if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickedRouteLabelObj(arrayList4);
                                                            }
                                                        } else {
                                                            arrayList4 = arrayList4;
                                                            if (i16 != 6000) {
                                                                if (i16 == 7000) {
                                                                    arrayList5 = arrayList5;
                                                                    if (arrayList5 != null) {
                                                                        arrayList5.add(mapObj);
                                                                    }
                                                                } else {
                                                                    arrayList5 = arrayList5;
                                                                    if (i16 == 6002) {
                                                                        if (getMapViewListener() != null) {
                                                                            getMapViewListener().onClickedTrafficUgcEventMapObj(mapObj, jSONObject.optBoolean("bchecked"));
                                                                        }
                                                                    } else if (i16 == 90909 || i16 == 90910 || i16 == 90914 || i16 == 90912 || i16 == 90915 || i16 == 90916) {
                                                                        arrayList9 = arrayList9;
                                                                        if (getMapViewListener() != null) {
                                                                            getMapViewListener().onClickSdkMapObj(i16, jSONObject);
                                                                        }
                                                                    } else {
                                                                        arrayList9 = arrayList9;
                                                                        arrayList9.add(mapObj);
                                                                    }
                                                                }
                                                                arrayList = arrayList;
                                                            } else if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickedTrafficUgcEventMapObj(mapObj, true);
                                                            }
                                                        }
                                                        arrayList4 = arrayList4;
                                                    }
                                                }
                                            }
                                            arrayList9 = arrayList9;
                                        }
                                        arrayList = arrayList;
                                    } else if (arrayList != 0) {
                                        arrayList.add(mapObj);
                                    }
                                    arrayList7 = arrayList7;
                                    arrayList5 = arrayList5;
                                    arrayList9 = arrayList9;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                    mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                                }
                                if (jSONObject.has("indoorpoi")) {
                                    mapObj.indoorpoi = jSONObject.getBoolean("indoorpoi");
                                }
                                if (jSONObject.has("onlineType")) {
                                    mapObj.poiOnlineType = jSONObject.getInt("onlineType");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                    mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                                }
                                if (jSONObject.has("ts")) {
                                    mapObj.sltime = jSONObject.getInt("ts");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                    mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                                    mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                                }
                                mapObj.nType = i14;
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                    mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                    mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                    mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                                }
                                if (jSONObject.has("ud")) {
                                    mapObj.ssPoiUid = jSONObject.getString("ud");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                    mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                                }
                                if (jSONObject.has("dis")) {
                                    mapObj.offset = jSONObject.getInt("dis");
                                }
                                if (jSONObject.has("x")) {
                                    mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                    mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                                }
                                if (jSONObject.has("y")) {
                                    mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                    mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                                }
                                if (jSONObject.has("z")) {
                                    mapObj.ssZ = jSONObject.getInt("z");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                                    mapObj.ssRotation = jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                    mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                    mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                                }
                                if (jSONObject.has("src")) {
                                    int i18 = jSONObject.getInt("src");
                                    mapObj.dynamicSrc = i18;
                                    i12 = i18;
                                } else {
                                    mapObj.dynamicSrc = -1;
                                }
                                if (jSONObject.has("ad")) {
                                    mapObj.f36907ad = jSONObject.getInt("ad");
                                } else {
                                    mapObj.f36907ad = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                    mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                                } else {
                                    mapObj.adstyle = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                    mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                                } else {
                                    mapObj.qid = "";
                                }
                                if (jSONObject.has("puid")) {
                                    mapObj.puid = jSONObject.getString("puid");
                                } else {
                                    mapObj.puid = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                    mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                                } else {
                                    mapObj.dysrc = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                    mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                                } else {
                                    mapObj.dystge = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                    mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                    mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                                } else {
                                    mapObj.adLog = "";
                                }
                                if (jSONObject.has("url")) {
                                    mapObj.url = jSONObject.getString("url");
                                } else {
                                    mapObj.url = "";
                                }
                                if (jSONObject.has("style_id")) {
                                    mapObj.style_id = jSONObject.getInt("style_id");
                                } else {
                                    mapObj.style_id = 0;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                    mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                                } else {
                                    mapObj.level = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                    mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                                } else {
                                    mapObj.clickAction = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                    mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                                } else {
                                    mapObj.exJson = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                    mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                                }
                                if (i16 == 22) {
                                    itsMapObj = new ItsMapObj();
                                    itsMapObj.baseMapObj = mapObj;
                                    itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                    itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                    itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                    if (arrayList2 != 0) {
                                        arrayList2.add(itsMapObj);
                                    }
                                    arrayList6 = arrayList6;
                                } else if (i16 == 3) {
                                    if (arrayList != 0) {
                                        arrayList.add(mapObj);
                                    }
                                } else if (arrayList != 0) {
                                    arrayList.add(mapObj);
                                }
                                arrayList7 = arrayList7;
                                arrayList5 = arrayList5;
                                arrayList9 = arrayList9;
                            }
                            i13++;
                            arrayList7 = arrayList7;
                            arrayList4 = arrayList4;
                            arrayList = arrayList;
                            arrayList5 = arrayList5;
                            arrayList9 = arrayList9;
                            arrayList6 = arrayList6;
                            jSONArray = jSONArray;
                            arrayList2 = arrayList2;
                        } else {
                            arrayList2 = arrayList2;
                            arrayList4 = arrayList4;
                            arrayList6 = arrayList6;
                        }
                        arrayList8 = arrayList;
                        int i19 = i12;
                        if (i16 != 6) {
                            if (i16 == 8) {
                                if (getMapViewListener() != null) {
                                    getMapViewListener().onClickedRouteObj(arrayList4);
                                }
                            } else if (i16 != 25 || i16 == 31) {
                                if (getMapViewListener() != null) {
                                    getMapViewListener().onClickedPoiObj(arrayList8);
                                }
                            } else if (i16 != 5000) {
                                if (i16 != 7000) {
                                    if (i16 != 22) {
                                        if (i16 != 23) {
                                            if (i16 == 103 || i16 == 104) {
                                                if (getMapViewListener() != null) {
                                                    getMapViewListener().onClickedPoiObj(arrayList8);
                                                }
                                            } else if (i16 == 6018 || i16 == 6019) {
                                                if (getMapViewListener() != null) {
                                                    getMapViewListener().onClickedUniversalLayerPoiEventMapObj(arrayList8);
                                                }
                                            } else if (i16 == 6060 || i16 == 6061) {
                                                if (getMapViewListener() != null) {
                                                    getMapViewListener().onClickedMapObj(arrayList9);
                                                }
                                            } else if (i16 == 1 || i16 == 2) {
                                                if (getMapViewListener() != null) {
                                                    getMapViewListener().onClickedRouteObj(arrayList4);
                                                }
                                            } else if (i16 != 3 && i16 != 4) {
                                                switch (i16) {
                                                    case 13:
                                                    case 14:
                                                    case 15:
                                                    case 16:
                                                        if (getMapViewListener() != null) {
                                                            getMapViewListener().onClickedPoiObj(arrayList8);
                                                        }
                                                        break;
                                                    case 17:
                                                    case 18:
                                                    case 19:
                                                        if (getMapViewListener() != null) {
                                                            getMapViewListener().onClickedMapObj(arrayList9);
                                                        }
                                                        break;
                                                    case 20:
                                                        if (getMapViewListener() != null) {
                                                            getMapViewListener().onClickedStreetPopup(strGetNearlyObjID);
                                                        }
                                                        break;
                                                }
                                            } else if (getMapViewListener() != null) {
                                                getMapViewListener().onClickedPoiObj(arrayList8);
                                            }
                                        } else if (getMapViewListener() != null) {
                                            getMapViewListener().onClickedMapObj(arrayList9);
                                        }
                                    } else if (getMapViewListener() != null) {
                                        getMapViewListener().onClickedItsMapObj(arrayList2);
                                    }
                                } else if (getMapViewListener() != null) {
                                    getMapViewListener().onClickedParticleEventMapObj(arrayList5);
                                }
                            } else if (getMapViewListener() != null) {
                                if (i19 == 27) {
                                    getMapViewListener().onClickPolymericMapObj(arrayList8);
                                } else {
                                    getMapViewListener().onClickedPoiObj(arrayList8);
                                }
                            }
                        } else if (getMapViewListener() != null) {
                            getMapViewListener().onClickedMapObj(arrayList6);
                        }
                        return true;
                    }
                }
                arrayList2 = new ArrayList();
                arrayList = null;
                arrayList4 = null;
                arrayList6 = null;
                arrayList7 = null;
                arrayList5 = null;
                i12 = -1;
                i13 = 0;
                while (true) {
                    if (i13 < jSONArray.length()) {
                        jSONObject = (JSONObject) jSONArray.get(i13);
                        i14 = jSONObject.getInt("ty");
                        if (i14 == 26) {
                            jSONArray = jSONArray;
                            arrayList9 = arrayList9;
                            arrayList2 = arrayList2;
                            i13 = i13;
                            arrayList = arrayList;
                            arrayList4 = arrayList4;
                            arrayList6 = arrayList6;
                            arrayList7 = arrayList7;
                            arrayList5 = arrayList5;
                        } else {
                            mapObj = new MapObj();
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LAYER_ID)) {
                                mapObj.layer_id = (int) jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_LAYER_ID);
                            } else {
                                mapObj.layer_id = 0;
                            }
                            if (jSONObject.has("ud")) {
                                mapObj.strUid = jSONObject.getString("ud");
                            } else {
                                mapObj.strUid = "";
                            }
                            mapObj.strText = jSONObject.optString("tx");
                            if (jSONObject.has("in")) {
                                mapObj.nIndex = jSONObject.getInt("in");
                            } else if (jSONObject.has("index")) {
                                mapObj.nIndex = jSONObject.getInt("index");
                            } else {
                                mapObj.nIndex = 0;
                            }
                            if (jSONObject.has("geo")) {
                                pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject.getString("geo"));
                                com.baidu.platform.comapi.basestruct.Point point2 = mapObj.geoPt;
                                if (pointComplexPtToPoint == null) {
                                    intX = 0.0d;
                                } else {
                                    intX = pointComplexPtToPoint.getIntX();
                                }
                                if (pointComplexPtToPoint == null) {
                                    intY2 = 0.0d;
                                } else {
                                    intY2 = pointComplexPtToPoint.getIntY();
                                }
                                point2.setTo(intX, intY2);
                            } else {
                                jSONArray = jSONArray;
                                i13 = i13;
                                if (!jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTX)) {
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                    mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                                }
                                if (jSONObject.has("indoorpoi")) {
                                    mapObj.indoorpoi = jSONObject.getBoolean("indoorpoi");
                                }
                                if (jSONObject.has("onlineType")) {
                                    mapObj.poiOnlineType = jSONObject.getInt("onlineType");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                    mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                                }
                                if (jSONObject.has("ts")) {
                                    mapObj.sltime = jSONObject.getInt("ts");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                    mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                                    mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                                }
                                mapObj.nType = i14;
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                    mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                    mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                    mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                                }
                                if (jSONObject.has("ud")) {
                                    mapObj.ssPoiUid = jSONObject.getString("ud");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                    mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                                }
                                if (jSONObject.has("dis")) {
                                    mapObj.offset = jSONObject.getInt("dis");
                                }
                                if (jSONObject.has("x")) {
                                    mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                    mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                                }
                                if (jSONObject.has("y")) {
                                    mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                    mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                                }
                                if (jSONObject.has("z")) {
                                    mapObj.ssZ = jSONObject.getInt("z");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                                    mapObj.ssRotation = jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                    mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                    mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                                }
                                if (jSONObject.has("src")) {
                                    int i110 = jSONObject.getInt("src");
                                    mapObj.dynamicSrc = i110;
                                    i12 = i110;
                                } else {
                                    mapObj.dynamicSrc = -1;
                                }
                                if (jSONObject.has("ad")) {
                                    mapObj.f36907ad = jSONObject.getInt("ad");
                                } else {
                                    mapObj.f36907ad = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                    mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                                } else {
                                    mapObj.adstyle = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                    mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                                } else {
                                    mapObj.qid = "";
                                }
                                if (jSONObject.has("puid")) {
                                    mapObj.puid = jSONObject.getString("puid");
                                } else {
                                    mapObj.puid = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                    mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                                } else {
                                    mapObj.dysrc = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                    mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                                } else {
                                    mapObj.dystge = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                    mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                    mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                                } else {
                                    mapObj.adLog = "";
                                }
                                if (jSONObject.has("url")) {
                                    mapObj.url = jSONObject.getString("url");
                                } else {
                                    mapObj.url = "";
                                }
                                if (jSONObject.has("style_id")) {
                                    mapObj.style_id = jSONObject.getInt("style_id");
                                } else {
                                    mapObj.style_id = 0;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                    mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                                } else {
                                    mapObj.level = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                    mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                                } else {
                                    mapObj.clickAction = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                    mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                                } else {
                                    mapObj.exJson = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                    mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                                }
                                if (i16 == 22) {
                                    itsMapObj = new ItsMapObj();
                                    itsMapObj.baseMapObj = mapObj;
                                    itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                    itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                    itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                    if (arrayList2 != 0) {
                                        arrayList2.add(itsMapObj);
                                    }
                                    arrayList6 = arrayList6;
                                } else if (i16 == 3) {
                                    if (arrayList != 0) {
                                        arrayList.add(mapObj);
                                    }
                                } else if (arrayList != 0) {
                                    arrayList.add(mapObj);
                                }
                                arrayList7 = arrayList7;
                                arrayList5 = arrayList5;
                                arrayList9 = arrayList9;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                            }
                            if (jSONObject.has("indoorpoi")) {
                                mapObj.indoorpoi = jSONObject.getBoolean("indoorpoi");
                            }
                            if (jSONObject.has("onlineType")) {
                                mapObj.poiOnlineType = jSONObject.getInt("onlineType");
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                            }
                            if (jSONObject.has("ts")) {
                                mapObj.sltime = jSONObject.getInt("ts");
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                                mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                            }
                            mapObj.nType = i14;
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                            }
                            if (jSONObject.has("ud")) {
                                mapObj.ssPoiUid = jSONObject.getString("ud");
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                            }
                            if (jSONObject.has("dis")) {
                                mapObj.offset = jSONObject.getInt("dis");
                            }
                            if (jSONObject.has("x")) {
                                mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                            }
                            if (jSONObject.has("y")) {
                                mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                            }
                            if (jSONObject.has("z")) {
                                mapObj.ssZ = jSONObject.getInt("z");
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                                mapObj.ssRotation = jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                            }
                            if (jSONObject.has("src")) {
                                int i111 = jSONObject.getInt("src");
                                mapObj.dynamicSrc = i111;
                                i12 = i111;
                            } else {
                                mapObj.dynamicSrc = -1;
                            }
                            if (jSONObject.has("ad")) {
                                mapObj.f36907ad = jSONObject.getInt("ad");
                            } else {
                                mapObj.f36907ad = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                            } else {
                                mapObj.adstyle = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                            } else {
                                mapObj.qid = "";
                            }
                            if (jSONObject.has("puid")) {
                                mapObj.puid = jSONObject.getString("puid");
                            } else {
                                mapObj.puid = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                            } else {
                                mapObj.dysrc = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                            } else {
                                mapObj.dystge = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                            } else {
                                mapObj.adLog = "";
                            }
                            if (jSONObject.has("url")) {
                                mapObj.url = jSONObject.getString("url");
                            } else {
                                mapObj.url = "";
                            }
                            if (jSONObject.has("style_id")) {
                                mapObj.style_id = jSONObject.getInt("style_id");
                            } else {
                                mapObj.style_id = 0;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                            } else {
                                mapObj.level = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                            } else {
                                mapObj.clickAction = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                            } else {
                                mapObj.exJson = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                            }
                            if (i16 == 22) {
                                itsMapObj = new ItsMapObj();
                                itsMapObj.baseMapObj = mapObj;
                                itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                if (arrayList2 != 0) {
                                    arrayList2.add(itsMapObj);
                                }
                                arrayList6 = arrayList6;
                            } else if (i16 == 3) {
                                if (arrayList != 0) {
                                    arrayList.add(mapObj);
                                }
                            } else if (arrayList != 0) {
                                arrayList.add(mapObj);
                            }
                            arrayList7 = arrayList7;
                            arrayList5 = arrayList5;
                            arrayList9 = arrayList9;
                        }
                        i13++;
                        arrayList7 = arrayList7;
                        arrayList4 = arrayList4;
                        arrayList = arrayList;
                        arrayList5 = arrayList5;
                        arrayList9 = arrayList9;
                        arrayList6 = arrayList6;
                        jSONArray = jSONArray;
                        arrayList2 = arrayList2;
                    } else {
                        arrayList2 = arrayList2;
                        arrayList4 = arrayList4;
                        arrayList6 = arrayList6;
                    }
                    arrayList8 = arrayList;
                    int i112 = i12;
                    if (i16 != 6) {
                        if (i16 == 8) {
                            if (getMapViewListener() != null) {
                                getMapViewListener().onClickedRouteObj(arrayList4);
                            }
                        } else if (i16 != 25) {
                            if (getMapViewListener() != null) {
                                getMapViewListener().onClickedPoiObj(arrayList8);
                            }
                        } else if (getMapViewListener() != null) {
                            getMapViewListener().onClickedPoiObj(arrayList8);
                        }
                    } else if (getMapViewListener() != null) {
                        getMapViewListener().onClickedMapObj(arrayList6);
                    }
                    return true;
                }
            } catch (JSONException unused3) {
                return false;
            }
        } catch (JSONException unused4) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m40745b(int i10, int i11) {
        JSONObject jSONObject;
        int i12;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        ArrayList arrayList;
        String str9 = "geo";
        String str10 = "index";
        String str11 = "in";
        String str12 = MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION;
        String str13 = "ty";
        String str14 = "z";
        String str15 = "y";
        String str16 = "x";
        String str17 = "ud";
        String str18 = "dis";
        if (!m40739a() || getMapViewListener() == null) {
            return false;
        }
        int i13 = this.nearlyRadius;
        String str19 = MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID;
        String strGetNearlyObjID = this.f36880v.GetNearlyObjID(-1L, i10, i11, (int) (((double) i13) * getZoomUnitsInMeter()));
        if (strGetNearlyObjID == null) {
            return false;
        }
        new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(strGetNearlyObjID).getJSONArray("dataset");
            if (((JSONObject) jSONArray.get(0)).getInt("ty") != 7000) {
                return false;
            }
            ArrayList arrayList2 = new ArrayList();
            int i14 = 0;
            while (i14 < jSONArray.length()) {
                try {
                    jSONObject = (JSONObject) jSONArray.get(i14);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    i12 = i14;
                    str = str13;
                } else {
                    i12 = i14;
                    int i15 = jSONObject.getInt(str13);
                    str = str13;
                    if (i15 != 26) {
                        MapObj mapObj = new MapObj();
                        String str20 = "";
                        if (jSONObject.has(str17)) {
                            mapObj.strUid = jSONObject.getString(str17);
                        } else {
                            mapObj.strUid = "";
                        }
                        mapObj.strText = jSONObject.optString("tx");
                        if (jSONObject.has(str11)) {
                            mapObj.nIndex = jSONObject.getInt(str11);
                        } else if (jSONObject.has(str10)) {
                            mapObj.nIndex = jSONObject.getInt(str10);
                        } else {
                            mapObj.nIndex = 0;
                        }
                        if (jSONObject.has(str9)) {
                            com.baidu.platform.comapi.basestruct.Point pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject.getString(str9));
                            mapObj.geoPt.setTo(pointComplexPtToPoint == null ? 0.0d : pointComplexPtToPoint.getIntX(), pointComplexPtToPoint == null ? 0.0d : pointComplexPtToPoint.getIntY());
                        } else {
                            str17 = str17;
                            str20 = "";
                            str9 = str9;
                            str10 = str10;
                            str11 = str11;
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTX) && jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTY)) {
                                mapObj.geoPt.setTo((int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                            }
                        }
                        if (jSONObject.has("ts")) {
                            mapObj.sltime = jSONObject.getInt("ts");
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                            mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                            mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                        }
                        mapObj.nType = i15;
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                            mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                            mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                        }
                        str2 = str19;
                        if (jSONObject.has(str2)) {
                            mapObj.ssIndoorId = jSONObject.getString(str2);
                        }
                        str3 = str17;
                        if (jSONObject.has(str3)) {
                            mapObj.ssPoiUid = jSONObject.getString(str3);
                        }
                        str18 = str18;
                        if (jSONObject.has(str18)) {
                            mapObj.offset = jSONObject.getInt(str18);
                        }
                        str4 = str16;
                        if (jSONObject.has(str4)) {
                            mapObj.geoPt.setIntX(jSONObject.getInt(str4));
                            mapObj.streetArrowCenterX = jSONObject.getDouble(str4);
                        }
                        str5 = str15;
                        if (jSONObject.has(str5)) {
                            mapObj.geoPt.setIntY(jSONObject.getInt(str5));
                            mapObj.streetArrowCenterY = jSONObject.getDouble(str5);
                        }
                        str6 = str14;
                        if (jSONObject.has(str6)) {
                            mapObj.ssZ = jSONObject.getInt(str6);
                        }
                        str7 = str12;
                        if (jSONObject.has(str7)) {
                            mapObj.ssRotation = jSONObject.getDouble(str7);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                            mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                            mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                        }
                        if (jSONObject.has("src")) {
                            mapObj.dynamicSrc = jSONObject.getInt("src");
                        } else {
                            mapObj.dynamicSrc = -1;
                        }
                        if (jSONObject.has("ad")) {
                            mapObj.f36907ad = jSONObject.getInt("ad");
                        } else {
                            mapObj.f36907ad = -1;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                            mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                        } else {
                            mapObj.adstyle = -1;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                            mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                            str8 = str20;
                        } else {
                            str8 = str20;
                            mapObj.qid = str8;
                        }
                        if (jSONObject.has("puid")) {
                            mapObj.puid = jSONObject.getString("puid");
                        } else {
                            mapObj.puid = str8;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                            mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                        } else {
                            mapObj.adLog = str8;
                        }
                        if (jSONObject.has("url")) {
                            mapObj.url = jSONObject.getString("url");
                        } else {
                            mapObj.url = str8;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                            mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                        } else {
                            mapObj.level = -1;
                        }
                        arrayList = arrayList2;
                        arrayList.add(mapObj);
                    }
                    jSONArray = jSONArray;
                    str19 = str2;
                    str16 = str4;
                    str15 = str5;
                    str14 = str6;
                    str12 = str7;
                    str13 = str;
                    str11 = str11;
                    str9 = str9;
                    str10 = str10;
                    i14 = i12 + 1;
                    arrayList2 = arrayList;
                    str17 = str3;
                }
                str3 = str17;
                arrayList = arrayList2;
                str9 = str9;
                str10 = str10;
                str11 = str11;
                str7 = str12;
                str6 = str14;
                str5 = str15;
                str4 = str16;
                str2 = str19;
                jSONArray = jSONArray;
                str19 = str2;
                str16 = str4;
                str15 = str5;
                str14 = str6;
                str12 = str7;
                str13 = str;
                str11 = str11;
                str9 = str9;
                str10 = str10;
                i14 = i12 + 1;
                arrayList2 = arrayList;
                str17 = str3;
            }
            getMapViewListener().onClickedParticleEventMapObj(arrayList2);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m40749c(int i10, int i11) {
        SoftReference<MapViewInterface> softReference;
        JSONException jSONException;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        if (!m40739a() || (softReference = this.f36859d0) == null || softReference.get() == null) {
            return false;
        }
        String strGetNearlyObjID = this.f36880v.GetNearlyObjID(-1L, i10, i11, this.nearlyRadius);
        if (strGetNearlyObjID == null || strGetNearlyObjID.equals("")) {
            if (this.f36878t || this.mListeners == null || getMapView() == null || getMapView().getProjection() == null) {
                return false;
            }
            GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels(i10, i11);
            for (int i12 = 0; i12 < this.mListeners.size(); i12++) {
                InterfaceC7677v interfaceC7677v = this.mListeners.get(i12);
                if (interfaceC7677v != null) {
                    interfaceC7677v.mo16718b(geoPointFromPixels);
                }
            }
            return false;
        }
        try {
            jSONObject = new JSONObject(strGetNearlyObjID);
            try {
                jSONObject.put(DimenAttr.DIMEN_TYPE_PX, i10);
                jSONObject.put("py", i11);
            } catch (JSONException e10) {
                jSONException = e10;
                jSONException.printStackTrace();
            }
        } catch (JSONException e11) {
            jSONException = e11;
            jSONObject = null;
        }
        if (this.mListeners == null) {
            return false;
        }
        boolean z10 = false;
        for (int i13 = 0; i13 < this.mListeners.size(); i13++) {
            InterfaceC7677v interfaceC7677v2 = this.mListeners.get(i13);
            if (jSONObject != null && interfaceC7677v2 != null) {
                interfaceC7677v2.mo16719b(jSONObject.toString());
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
                if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && jSONObjectOptJSONObject.optInt("ty") >= 90909) {
                    z10 = true;
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    private void m40752d() {
        MessageProxy.unRegisterMessageHandler(4000, this.f36882x);
        MessageProxy.unRegisterMessageHandler(519, this.f36882x);
        MessageProxy.unRegisterMessageHandler(39, this.f36882x);
        MessageProxy.unRegisterMessageHandler(512, this.f36882x);
        MessageProxy.unRegisterMessageHandler(65297, this.f36882x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_VSTREETCLICKBACKGROUND, this.f36882x);
        MessageProxy.unRegisterMessageHandler(50, this.f36882x);
        MessageProxy.unRegisterMessageHandler(51, this.f36882x);
        MessageProxy.unRegisterMessageHandler(65301, this.f36882x);
        MessageProxy.unRegisterMessageHandler(41, this.f36882x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE, this.f36882x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_PRISM_FLOOR_ANIMATE_STOP, this.f36882x);
    }

    public static int getScaleDis(int i10) {
        switch (i10) {
            case 1:
                return 10000000;
            case 2:
                return 5000000;
            case 3:
                return 2000000;
            case 4:
                return CrashStatKey.STATS_REPORT_FINISHED;
            case 5:
                return 500000;
            case 6:
                return 200000;
            case 7:
                return ComplexPt.TEN_THOUSAND;
            case 8:
                return 50000;
            case 9:
                return ErrorCode.ERROR_IVW_ENGINE_UNINI;
            case 10:
                return 20000;
            case 11:
                return 10000;
            case 12:
                return 5000;
            case 13:
                return 2000;
            case 14:
                return 1000;
            case 15:
                return 500;
            case 16:
                return 200;
            case 17:
                return 100;
            case 18:
                return 50;
            case 19:
                return 20;
            case 20:
                return 10;
            case 21:
                return 5;
            case 22:
                return 2;
            default:
                return 0;
        }
    }

    public float GetFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        return !m40739a() ? LlmConfig.TEMPERATURE_MIN : this.f36880v.GetFZoomToBoundF(bundle, bundle2);
    }

    public int MapMsgProc(int i10, int i11, int i12, int i13, int i14, double d10, double d11, double d12, double d13) {
        if (m40739a()) {
            return MapProc(this.f36881w, i10, i11, i12, i13, i14, d10, d11, d12, d13);
        }
        return -1;
    }

    public void SetStyleMode(int i10) {
        setMapScene(i10);
    }

    public void addOneOverlayItem(Bundle bundle) {
        this.f36880v.addOneOverlayItem(bundle);
    }

    public void addStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        if (m40739a()) {
            this.f36880v.AddStreetCustomMarker(bundle, bitmap);
        }
    }

    public void animateTo(GeoPoint geoPoint, int i10) {
        if (m40739a()) {
            MapStatus mapStatus = getMapStatus();
            mapStatus.centerPtX = geoPoint.getLongitude();
            mapStatus.centerPtY = geoPoint.getLatitude();
            setMapStatusWithAnimation(mapStatus, i10);
        }
    }

    public boolean cleanCache(MapLayerType mapLayerType) {
        AppBaseMap appBaseMap = this.f36880v;
        return appBaseMap != null && appBaseMap.cleanCache(mapLayerType.f36890b, false);
    }

    public void clearUniversalLayer() {
        if (m40739a()) {
            this.f36880v.clearUniversalLayer();
        }
    }

    public boolean createByDuplicateAppBaseMap(long j10) {
        AppBaseMap appBaseMap = new AppBaseMap();
        this.f36880v = appBaseMap;
        if (!appBaseMap.CreateByDuplicate(j10)) {
            this.f36880v = null;
            this.f36881w = 0L;
            return false;
        }
        this.f36864h0 = true;
        this.f36881w = this.f36880v.GetId();
        List<AppBaseMap> list = f36829g;
        if (list != null) {
            list.add(this.f36880v);
        }
        return true;
    }

    public void enablePOIAnimation(boolean z10) {
        if (m40739a()) {
            this.f36880v.enablePOIAnimation(z10);
        }
    }

    public void forceSetMapScene(int i10) {
        this.f36870l = i10;
        if (m40739a()) {
            this.f36880v.setMapScene(this.f36870l);
        }
    }

    public boolean forceSetMapThemeScene(int i10, int i11, Bundle bundle) {
        this.f36871m = i10;
        this.f36870l = i11;
        if (m40739a()) {
            return this.f36880v.setMapThemeScene(i10, i11, bundle);
        }
        return false;
    }

    public float getAdapterZoomUnitsEx() {
        return !m40739a() ? LlmConfig.TEMPERATURE_MIN : this.f36880v.GetAdapterZoomUnitsEx();
    }

    public AppBaseMap getBaseMap() {
        return this.f36880v;
    }

    public int getCacheSize(MapLayerType mapLayerType) {
        AppBaseMap appBaseMap = this.f36880v;
        if (appBaseMap == null) {
            return 0;
        }
        return appBaseMap.GetCacheSize(mapLayerType.f36890b);
    }

    public CaptureMapListener getCaptureMapListener() {
        return this.f36853X;
    }

    public String getCityInfoByID(int i10) {
        AppBaseMap appBaseMap = this.f36880v;
        if (appBaseMap != null) {
            return appBaseMap.GetCityInfoByID(i10);
        }
        return null;
    }

    public MapStatus getCurrentMapStatus() {
        return m40737a(false);
    }

    public float getCurrentZoomLevel() {
        Bundle bundleGetMapStatus;
        AppBaseMap appBaseMap = this.f36880v;
        if (appBaseMap == null || (bundleGetMapStatus = appBaseMap.GetMapStatus(false)) == null) {
            return 4.0f;
        }
        return (float) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
    }

    public IndoorMapInfo getFocusedBaseIndoorMapInfo() {
        String[] strArr;
        int[] iArr;
        if (!m40739a()) {
            return null;
        }
        String strGetFocusedBaseIndoorMapInfo = this.f36880v.GetFocusedBaseIndoorMapInfo();
        if (!TextUtils.isEmpty(strGetFocusedBaseIndoorMapInfo)) {
            try {
                JSONObject jSONObject = new JSONObject(strGetFocusedBaseIndoorMapInfo);
                String strOptString = jSONObject.optString("focusindoorid");
                String strOptString2 = jSONObject.optString("curfloor");
                int iOptInt = jSONObject.optInt("idrtype");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("floorlist");
                if (jSONArrayOptJSONArray != null) {
                    strArr = new String[jSONArrayOptJSONArray.length()];
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        arrayList.add(jSONArrayOptJSONArray.getString(i10));
                    }
                    arrayList.toArray(strArr);
                } else {
                    strArr = null;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("floorattribute");
                if (jSONArrayOptJSONArray2 != null) {
                    iArr = new int[jSONArrayOptJSONArray2.length()];
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                        iArr[i11] = jSONArrayOptJSONArray2.optInt(i11);
                    }
                } else {
                    iArr = null;
                }
                return new IndoorMapInfo(strOptString, strOptString2, strArr, iArr, iOptInt, jSONObject.optInt("idrguide"), jSONObject.optString("idrsearch"));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public C7651c getGestureMonitor() {
        if (this.f36863h == null) {
            this.f36863h = new C7651c(this);
        }
        return this.f36863h;
    }

    public Bundle getGestureOptInfoForLog() {
        Bundle bundle = null;
        if (!this.f36834E.f36898a) {
            return null;
        }
        MapStatus mapStatus = getMapStatus();
        int intX = this.f36834E.f36901d.getIntX();
        int intY = this.f36834E.f36901d.getIntY();
        double dSqrt = Math.sqrt((intX * intX) + (intY * intY));
        boolean z10 = false;
        boolean z11 = dSqrt > 100.0d;
        float f10 = this.f36834E.f36899b;
        if (f10 > LlmConfig.TEMPERATURE_MIN && Math.abs(mapStatus.level - f10) >= 0.5d) {
            z10 = true;
        }
        if (z11 || z10) {
            bundle = new Bundle();
            bundle.putDouble("pre_x", this.f36834E.f36900c.getLongitude());
            bundle.putDouble("pre_y", this.f36834E.f36900c.getLatitude());
            bundle.putFloat("pre_level", this.f36834E.f36899b);
        }
        this.f36834E.m40761a();
        return bundle;
    }

    public InterfaceC7662g getHideIndoorPopupListener() {
        return this.f36854Y;
    }

    public EngineMsgListener getIndoorMapListener() {
        return this.f36857b0;
    }

    public LatLng getLatLngGesturesCenter() {
        return this.f36876r;
    }

    public List<InterfaceC7677v> getListeners() {
        return this.mListeners;
    }

    public boolean getMapBarData() {
        if (!m40739a()) {
            return false;
        }
        Bundle bundle = new Bundle();
        this.f36880v.getMapBarData(bundle);
        byte[] byteArray = new byte[0];
        String string = bundle.containsKey("uid") ? bundle.getString("uid") : null;
        String string2 = bundle.containsKey("searchbound") ? bundle.getString("searchbound") : null;
        String string3 = bundle.containsKey("curfloor") ? bundle.getString("curfloor") : null;
        if (bundle.containsKey("barinfo")) {
            byteArray = bundle.getByteArray("barinfo");
        }
        C7686a.m40963a().m40966a(new C7643b(string, string2, string3, byteArray));
        return true;
    }

    public boolean getMapBarShowData() {
        if (!m40739a()) {
            return false;
        }
        return this.f36880v.getMapBarData(new Bundle());
    }

    public boolean getMapClickEnable() {
        return this.f36830A;
    }

    public MapControlMode getMapControlMode() {
        return this.f36868j0;
    }

    public long getMapId() {
        return this.f36881w;
    }

    public MapRenderModeChangeListener getMapRenderModeChangeListener() {
        return this.f36856a0;
    }

    public int getMapScene() {
        if (m40739a()) {
            return this.f36880v.getMapScene();
        }
        return 0;
    }

    public MapStatus getMapStatus() {
        return m40737a(true);
    }

    public C4100s getMapStatusInner() {
        if (!m40739a()) {
            return null;
        }
        Bundle bundleGetMapStatus = this.f36880v.GetMapStatus();
        C4100s c4100s = new C4100s();
        c4100s.m17778a(bundleGetMapStatus);
        return c4100s;
    }

    public int getMapTheme() {
        if (m40739a()) {
            return this.f36880v.getMapTheme();
        }
        return 0;
    }

    public MapViewInterface getMapView() {
        SoftReference<MapViewInterface> softReference = this.f36859d0;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public MapViewListener getMapViewListener() {
        return this.f36852W;
    }

    public MapViewSurfaceListener getMapViewSurfaceListener() {
        return this.f36858c0;
    }

    public NaviMapViewListener getNaviMapViewListener() {
        return this.f36860e0;
    }

    public Point getPointGesturesCenter() {
        return this.f36875q;
    }

    public String getProjectionPt(String str) {
        if (m40739a()) {
            return this.f36880v.getProjectionPt(str);
        }
        return null;
    }

    public int getScaleLevel(int i10, int i11) {
        if (m40739a()) {
            return this.f36880v.getScaleLevel(i10, i11);
        }
        return 0;
    }

    public int getSceneLayerScene() {
        return this.f36870l;
    }

    public int getSceneLayerTheme() {
        return this.f36871m;
    }

    public int getScreenHeight() {
        MapStatus.WinRound winRound = getMapStatus().winRound;
        int i10 = winRound.bottom - winRound.top;
        this.f36884z = i10;
        return i10;
    }

    public int getScreenWidth() {
        MapStatus.WinRound winRound = getMapStatus().winRound;
        int i10 = winRound.right - winRound.left;
        this.f36883y = i10;
        return i10;
    }

    public InterfaceC7680y getStreetArrowClickListener() {
        return this.f36855Z;
    }

    public int getVMPMapCityCode() {
        if (this.f36880v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "map");
        this.f36880v.GetVMPMapCityInfo(bundle);
        return bundle.getInt("code");
    }

    public int getVMPMapCityItsInfo() {
        if (this.f36880v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "its");
        this.f36880v.GetVMPMapCityInfo(bundle);
        return bundle.getInt("rst");
    }

    public int getVMPMapCityLevel() {
        if (this.f36880v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "map");
        this.f36880v.GetVMPMapCityInfo(bundle);
        return bundle.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
    }

    public int getVMPMapCitySatInfo() {
        if (this.f36880v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "sat");
        this.f36880v.GetVMPMapCityInfo(bundle);
        return bundle.getInt("rst");
    }

    public float getZoomLevel() {
        Bundle bundleGetMapStatus;
        AppBaseMap appBaseMap = this.f36880v;
        if (appBaseMap == null || (bundleGetMapStatus = appBaseMap.GetMapStatus()) == null) {
            return 4.0f;
        }
        return (float) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
    }

    public float getZoomToBound(Bundle bundle, int i10, int i11) {
        return !m40739a() ? LlmConfig.TEMPERATURE_MIN : this.f36880v.GetZoomToBound(bundle, i10, i11);
    }

    public float getZoomToBoundF(Bundle bundle) {
        return !m40739a() ? LlmConfig.TEMPERATURE_MIN : this.f36880v.GetZoomToBoundF(bundle);
    }

    public double getZoomUnitsInMeter() {
        Bundle bundleGetMapStatus;
        AppBaseMap baseMap = getBaseMap();
        if (baseMap != null && (bundleGetMapStatus = baseMap.GetMapStatus()) != null) {
            double d10 = bundleGetMapStatus.getFloat("adapterZoomUnits");
            if (d10 > 1.0E-4d) {
                return d10;
            }
        }
        return Math.pow(2.0d, 18.0f - getZoomLevel());
    }

    public void handleClick(MotionEvent motionEvent) {
        MapMsgProc(UIMsg.KEvent.V_WM_LBUTTONCLICK, 0, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16));
    }

    public void handleDoubleClickZoom(MotionEvent motionEvent) {
        if (this.f36837H && System.currentTimeMillis() - this.f36843N >= 100) {
            mapStatusChangeStart();
            this.mIsAnimating = true;
            float y10 = motionEvent.getY();
            float f10 = this.f36841L - y10;
            MapMsgProc(8193, 3, (int) ((f10 / (getScreenHeight() / 9.0f)) * 10000.0f));
            this.f36842M = f10;
            this.f36841L = y10;
            C7686a.m40963a().m40966a(new C7647d());
            if (!isNaviMode() || getNaviMapViewListener() == null) {
                return;
            }
            getNaviMapViewListener().onAction(521, null);
        }
    }

    public void handleDoubleDownClick(MotionEvent motionEvent) {
        this.f36836G = true;
        this.f36840K = motionEvent.getX();
        this.f36841L = motionEvent.getY();
        this.f36843N = System.currentTimeMillis();
        C7686a.m40963a().m40966a(new C7647d());
    }

    public void handleDoubleTouch(MotionEvent motionEvent) {
        SoftReference<MapViewInterface> softReference;
        GeoPoint geoPointFromPixels;
        float latitudeE6;
        NaviMapViewListener naviMapViewListener;
        if (System.currentTimeMillis() - this.f36843N > 150) {
            return;
        }
        if (isNaviMode() && (naviMapViewListener = this.f36860e0) != null) {
            naviMapViewListener.onAction(513, motionEvent);
            return;
        }
        if (!this.f36835F || (softReference = this.f36859d0) == null || softReference.get() == null || this.f36859d0.get().getProjection() == null) {
            return;
        }
        MapStatus mapStatus = getMapStatus();
        float x10 = motionEvent.getX() - (mapStatus.winRound.left + (getScreenWidth() / 2));
        float y10 = (motionEvent.getY() - (mapStatus.winRound.top + (getScreenHeight() / 2))) * (-1.0f);
        boolean z10 = isCompass;
        float longitudeE6 = LlmConfig.TEMPERATURE_MIN;
        if (z10 || this.f36839J) {
            geoPointFromPixels = this.f36859d0.get().getProjection().fromPixels(mapStatus.winRound.left + (getScreenWidth() / 2), mapStatus.winRound.top + (getScreenHeight() / 2));
            x10 = 0.0f;
            y10 = 0.0f;
        } else if (this.f36875q == null || !this.f36877s) {
            LatLng latLng = this.f36876r;
            geoPointFromPixels = (latLng == null || !this.f36877s) ? this.f36859d0.get().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : CoordUtil.ll2mc(latLng);
        } else {
            Projection projection = this.f36859d0.get().getProjection();
            Point point = this.f36875q;
            geoPointFromPixels = projection.fromPixels(point.x, point.y);
        }
        if (geoPointFromPixels != null) {
            longitudeE6 = (float) geoPointFromPixels.getLongitudeE6();
            latitudeE6 = (float) geoPointFromPixels.getLatitudeE6();
        } else {
            latitudeE6 = 0.0f;
        }
        this.f36845P = true;
        Point point2 = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        if (geoPointFromPixels != null && this.mListeners != null) {
            for (int i10 = 0; i10 < this.mListeners.size(); i10++) {
                InterfaceC7677v interfaceC7677v = this.mListeners.get(i10);
                if (interfaceC7677v != null) {
                    interfaceC7677v.mo16707a(geoPointFromPixels);
                    if (interfaceC7677v.mo16712a(point2, getMapStatusInner())) {
                        return;
                    }
                }
            }
        }
        getGestureMonitor().m40799a(this.f36859d0.get().getZoomLevel() + 1.0f);
        mapStatusChangeStart();
        MapMsgProc(8195, (((int) motionEvent.getY()) << 16) | ((int) motionEvent.getX()), ((this.f36884z / 2) << 16) | (this.f36883y / 2), 0, 0, longitudeE6, latitudeE6, x10, y10);
        f36828f = System.currentTimeMillis();
        procGestureForLog(false, null);
    }

    @SuppressLint({"FloatMath"})
    public boolean handleFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        if (!f36824b || !this.f36850U || !this.f36867j) {
            return false;
        }
        float fSqrt = (float) (((double) (((float) Math.sqrt((f10 * f10) + (f11 * f11))) / (SysOSUtil.getInstance().getDensityDPI() / 310.0f))) * 1.3d);
        if (getMapControlMode() != MapControlMode.STREET && fSqrt < 300.0f) {
            this.f36831B = false;
            return false;
        }
        this.f36831B = true;
        if (this.mListeners != null) {
            C4100s mapStatusInner = getMapStatusInner();
            for (int i10 = 0; i10 < this.mListeners.size(); i10++) {
                InterfaceC7677v interfaceC7677v = this.mListeners.get(i10);
                if (interfaceC7677v != null && interfaceC7677v.mo16713a(motionEvent2, f10, f11, mapStatusInner)) {
                    this.f36862g0 = false;
                    return false;
                }
            }
        }
        getGestureMonitor().m40798a();
        mapStatusChangeStart();
        MapMsgProc(34, (int) fSqrt, (((int) motionEvent2.getY()) << 16) | ((int) motionEvent2.getX()));
        if (getMapViewListener() != null) {
            C7686a.m40963a().m40966a(new C7646c());
        }
        this.f36862g0 = false;
        if (this.mListeners != null) {
            for (int i11 = 0; i11 < this.mListeners.size(); i11++) {
                InterfaceC7677v interfaceC7677v2 = this.mListeners.get(i11);
                if (interfaceC7677v2 != null) {
                    interfaceC7677v2.mo16705a(motionEvent2);
                }
            }
        }
        return true;
    }

    public boolean handleKeyEvent(int i10, KeyEvent keyEvent) {
        int iGetAdaptKeyCode = GetAdaptKeyCode(i10);
        if (iGetAdaptKeyCode == 0) {
            return false;
        }
        MapMsgProc(1, iGetAdaptKeyCode, 0);
        return true;
    }

    public void handleLongClick(MotionEvent motionEvent) {
        MapMsgProc(UIMsg.KEvent.V_WM_LBUTTONLONGCLICK, 0, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16));
    }

    public int handleMapModeGet() {
        return MapMsgProc(4113, 0, 0);
    }

    public boolean handlePopupClick(int i10, int i11) {
        return false;
    }

    public void handleRightClick() {
        MapMsgProc(UIMsg.KEvent.V_WM_RBUTTONCLICK, 0, 0);
    }

    public void handleStreetscapeDoubleTouch(MotionEvent motionEvent) {
        float longitudeE6;
        float latitudeE6;
        SoftReference<MapViewInterface> softReference = this.f36859d0;
        if (softReference == null || softReference.get() == null || this.f36859d0.get().getProjection() == null) {
            return;
        }
        MapStatus mapStatus = getMapStatus();
        Projection projection = this.f36859d0.get().getProjection();
        MapStatus.WinRound winRound = mapStatus.winRound;
        GeoPoint geoPointFromPixels = projection.fromPixels(winRound.left + (this.f36883y / 2), winRound.top + (this.f36884z / 2));
        if (geoPointFromPixels != null) {
            longitudeE6 = (float) geoPointFromPixels.getLongitudeE6();
            latitudeE6 = (float) geoPointFromPixels.getLatitudeE6();
        } else {
            longitudeE6 = LlmConfig.TEMPERATURE_MIN;
            latitudeE6 = 0.0f;
        }
        MapMsgProc(8195, (((int) motionEvent.getY()) << 16) | ((int) motionEvent.getX()), ((this.f36884z / 2) << 16) | (this.f36883y / 2), 0, 0, longitudeE6, latitudeE6, 0.0d, 0.0d);
    }

    public boolean handleTouchEvent(MotionEvent motionEvent) {
        if (!m40739a()) {
            return false;
        }
        if (!this.f36831B) {
            this.f36866i0.m40791a(motionEvent);
        }
        if (motionEvent.getPointerCount() == 2) {
            this.f36865i = true;
            f36824b = false;
            m40748c();
            procGestureForLog(false, null);
        }
        if (motionEvent.getAction() != 2 && this.f36836G) {
            this.f36865i = true;
            m40748c();
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f36865i = true;
            m40738a(motionEvent);
        } else if (action == 1) {
            f36824b = true;
            this.f36865i = true;
            handleTouchUp(motionEvent);
        } else {
            if (action != 2) {
                return false;
            }
            if (this.f36836G) {
                handleDoubleClickZoom(motionEvent);
            } else if (this.f36850U) {
                handleTouchMove(motionEvent);
            }
        }
        if (this.mListeners != null) {
            for (int i10 = 0; i10 < this.mListeners.size(); i10++) {
                InterfaceC7677v interfaceC7677v = this.mListeners.get(i10);
                if (interfaceC7677v != null) {
                    interfaceC7677v.mo16705a(motionEvent);
                }
            }
        }
        return true;
    }

    public boolean handleTouchMove(MotionEvent motionEvent) {
        if (!f36824b || System.currentTimeMillis() - f36828f < 300) {
            return true;
        }
        int i10 = 0;
        if (this.mHasMapObjDraging) {
            if (getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                if (this.mListeners != null) {
                    while (i10 < this.mListeners.size()) {
                        InterfaceC7677v interfaceC7677v = this.mListeners.get(i10);
                        if (interfaceC7677v != null && geoPointFromPixels != null) {
                            interfaceC7677v.mo16730g(geoPointFromPixels);
                        }
                        i10++;
                    }
                }
            }
            return true;
        }
        if (this.mHasBmDrawItemDraging) {
            if (getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels2 = getMapView().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                if (this.mListeners != null) {
                    while (i10 < this.mListeners.size()) {
                        InterfaceC7677v interfaceC7677v2 = this.mListeners.get(i10);
                        if (interfaceC7677v2 != null && geoPointFromPixels2 != null) {
                            interfaceC7677v2.mo16723c(geoPointFromPixels2);
                        }
                        i10++;
                    }
                }
            }
            return true;
        }
        float fAbs = Math.abs(motionEvent.getX() - f36825c);
        float fAbs2 = Math.abs(motionEvent.getY() - f36826d);
        double density = SysOSUtil.getInstance().getDensity();
        if (density > 1.5d) {
            density *= 1.5d;
        }
        float f10 = (float) density;
        if (f36827e && fAbs / f10 <= 3.0f && fAbs2 / f10 <= 3.0f) {
            return true;
        }
        f36827e = false;
        if (isCompass) {
            C7686a.m40963a().m40966a(new C7644a());
        }
        procGestureForLog(true, new com.baidu.platform.comapi.basestruct.Point(fAbs, fAbs2));
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        float x11 = f36825c - motionEvent.getX();
        float y11 = f36826d - motionEvent.getY();
        Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        Point point2 = new Point((int) (motionEvent.getRawX() + x11), (int) (motionEvent.getRawY() + y11));
        if (x10 < 0) {
            x10 = 0;
        }
        if (y10 < 0) {
            y10 = 0;
        }
        if (this.mListeners != null) {
            C4100s mapStatusInner = getMapStatusInner();
            for (int i11 = 0; i11 < this.mListeners.size(); i11++) {
                InterfaceC7677v interfaceC7677v3 = this.mListeners.get(i11);
                if (interfaceC7677v3 != null && interfaceC7677v3.mo16724c(point2, point, mapStatusInner)) {
                    this.f36831B = false;
                    this.f36874p = true;
                    this.f36862g0 = true;
                    return false;
                }
            }
        }
        if (this.f36865i) {
            getGestureMonitor().m40804d();
            this.f36865i = false;
        }
        mapStatusChangeStart();
        MapMsgProc(3, 0, (y10 << 16) | x10);
        C7686a.m40963a().m40966a(new C7645b(false, true));
        this.f36831B = false;
        this.f36874p = true;
        this.f36862g0 = true;
        return false;
    }

    public boolean handleTouchSingleClick(MotionEvent motionEvent) {
        NaviMapViewListener naviMapViewListener;
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (m40745b(x10, y10) || handlePopupClick(x10, y10)) {
            return true;
        }
        if (OverlayUtil.isOverlayUpgrade() && m40742a(x10, y10, this.f36879u)) {
            return true;
        }
        this.f36879u = m40749c(x10, y10);
        if (m40741a(1, x10, y10)) {
            return true;
        }
        if (this.f36830A && m40740a(x10, y10)) {
            return true;
        }
        if (isNaviMode() && (naviMapViewListener = this.f36860e0) != null) {
            naviMapViewListener.onAction(514, motionEvent);
        }
        if (getMapViewListener() == null) {
            return false;
        }
        getMapViewListener().onClickedBackground((int) motionEvent.getX(), (int) motionEvent.getY());
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:75:0x0115  */
    /* JADX WARN: Code duplicated, block: B:77:0x0119  */
    /* JADX WARN: Code duplicated, block: B:86:0x012e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0138  */
    public boolean handleTouchUp(MotionEvent motionEvent) {
        int i10;
        InterfaceC7677v interfaceC7677v;
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (x10 < 0) {
            x10 = 0;
        }
        if (y10 < 0) {
            y10 = 0;
        }
        if (this.mHasMapObjDraging) {
            if (this.mListeners != null && getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels(x10, y10);
                for (int i11 = 0; i11 < this.mListeners.size(); i11++) {
                    InterfaceC7677v interfaceC7677v2 = this.mListeners.get(i11);
                    if (interfaceC7677v2 != null && geoPointFromPixels != null) {
                        interfaceC7677v2.mo16728e(geoPointFromPixels);
                    }
                }
            }
            this.mHasMapObjDraging = false;
            return true;
        }
        if (this.mHasBmDrawItemDraging) {
            if (this.mListeners != null && getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels2 = getMapView().getProjection().fromPixels(x10, y10);
                for (int i12 = 0; i12 < this.mListeners.size(); i12++) {
                    InterfaceC7677v interfaceC7677v3 = this.mListeners.get(i12);
                    if (interfaceC7677v3 != null && geoPointFromPixels2 != null) {
                        interfaceC7677v3.mo16729f(geoPointFromPixels2);
                    }
                }
            }
            this.mHasBmDrawItemDraging = false;
            return true;
        }
        if (f36824b) {
            MapMsgProc(5, 0, x10 | (y10 << 16));
        }
        if (!this.f36831B && getMapViewListener() != null) {
            getMapViewListener().onMapAnimationFinish();
        }
        if (!this.f36831B && isNaviMode() && getNaviMapViewListener() != null) {
            getNaviMapViewListener().onMapAnimationFinish();
        }
        boolean z10 = motionEvent.getEventTime() - this.f36861f0 < 300 && Math.abs(motionEvent.getX() - f36825c) < 10.0f && Math.abs(motionEvent.getY() - f36826d) < 10.0f;
        C4100s mapStatusInner = getMapStatusInner();
        if (!this.f36831B) {
            if (!z10) {
                float f10 = mapStatusInner.f20496a;
                if (f10 >= this.mMaxZoomLevel || f10 < this.mMinZoomLevel) {
                    if (this.f36862g0) {
                        if (!this.f36845P && !this.f36846Q && !this.mIsAnimating && this.mListeners != null) {
                            for (i10 = 0; i10 < this.mListeners.size(); i10++) {
                                interfaceC7677v = this.mListeners.get(i10);
                                if (interfaceC7677v != null) {
                                    interfaceC7677v.mo16706a(mapStatusInner);
                                }
                            }
                            this.mIsMoving = false;
                        }
                    }
                } else if (!this.f36845P) {
                    while (i10 < this.mListeners.size()) {
                        interfaceC7677v = this.mListeners.get(i10);
                        if (interfaceC7677v != null) {
                            interfaceC7677v.mo16706a(mapStatusInner);
                        }
                    }
                    this.mIsMoving = false;
                }
            } else if (this.f36862g0) {
                if (!this.f36845P) {
                    while (i10 < this.mListeners.size()) {
                        interfaceC7677v = this.mListeners.get(i10);
                        if (interfaceC7677v != null) {
                            interfaceC7677v.mo16706a(mapStatusInner);
                        }
                    }
                    this.mIsMoving = false;
                }
            }
        }
        this.f36862g0 = false;
        this.f36831B = false;
        C7686a.m40963a().m40966a(new C7645b(true, false));
        C7686a.m40963a().m40966a(new C7646c());
        return true;
    }

    public boolean handleTrackballEvent(MotionEvent motionEvent) {
        int i10;
        if (!m40739a()) {
            return false;
        }
        if (motionEvent.getAction() == 2) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            if (rawX > LlmConfig.TEMPERATURE_MIN) {
                i10 = 18;
            } else {
                i10 = rawX < LlmConfig.TEMPERATURE_MIN ? 16 : 0;
            }
            if (rawY > LlmConfig.TEMPERATURE_MIN) {
                i10 = 19;
            } else if (rawY < LlmConfig.TEMPERATURE_MIN) {
                i10 = 17;
            }
            if (i10 == 0) {
                return false;
            }
            MapMsgProc(1, i10, 0);
        }
        return true;
    }

    public boolean handleZoomTo(int i10) {
        if (i10 == 0) {
            MapMsgProc(4097, -1, 0);
        } else if (i10 == 1) {
            MapMsgProc(4096, -1, 0);
        }
        return false;
    }

    public boolean importMapTheme(int i10) {
        if (m40739a()) {
            return this.f36880v.importMapTheme(i10);
        }
        return false;
    }

    public void initAppBaseMap() {
        if (f36829g.size() == 0) {
            initBaseMap();
        } else {
            createByDuplicateAppBaseMap(f36829g.get(0).GetId());
        }
    }

    public void initBaseMap() {
        AppBaseMap appBaseMap = new AppBaseMap();
        this.f36880v = appBaseMap;
        appBaseMap.Create();
        this.f36881w = this.f36880v.GetId();
        List<AppBaseMap> list = f36829g;
        if (list != null) {
            list.add(this.f36880v);
        }
    }

    public void initMapResources(Bundle bundle) {
        if (this.f36832C || bundle == null || this.f36880v == null) {
            return;
        }
        boolean z10 = SysOSUtil.getInstance().getDensityDPI() >= 180;
        this.nearlyRadius = (SysOSUtil.getInstance().getDensityDPI() * 25) / 240;
        String string = bundle.getString("modulePath");
        String string2 = bundle.getString("appSdcardPath");
        String string3 = bundle.getString("appCachePath");
        String string4 = bundle.getString("appSecondCachePath");
        String string5 = bundle.getString("engineErrorPath");
        int i10 = bundle.getInt("mapTmpMax");
        int i11 = bundle.getInt("domTmpMax");
        int i12 = bundle.getInt("itsTmpMax");
        int i13 = bundle.getInt("ssgTmpMax");
        String str = z10 ? "/h/" : "/l/";
        String str2 = string + "/cfg";
        String str3 = string2 + "/vmp";
        String strConcat = str2.concat("/a/");
        String strConcat2 = str2.concat("/a/");
        String strConcat3 = str3.concat(str);
        String strConcat4 = str3.concat(str);
        String str4 = string3 + "/tmp/";
        Bundle bundle2 = new Bundle();
        bundle2.putString("cfgdataroot", strConcat);
        bundle2.putString("vmpdataroot", strConcat3);
        bundle2.putString("tmpdataroot", str4);
        bundle2.putString("tmpdatapast", string4 + "/tmp/");
        bundle2.putString("importroot", strConcat4);
        bundle2.putString("stylerespath", strConcat2);
        if (string5 != null && string5.length() > 0) {
            bundle2.putString("engineerrorpath", string5);
        }
        if (this.f36883y <= 0 || this.f36884z <= 0) {
            this.f36883y = SysOSUtil.getInstance().getScreenWidth();
            this.f36884z = SysOSUtil.getInstance().getScreenWidth();
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("MapControl init screenWidth: " + this.f36883y + "; screenHeight: " + this.f36884z);
        }
        bundle2.putInt("cx", this.f36883y);
        bundle2.putInt("cy", this.f36884z);
        bundle2.putInt("ndpi", SysOSUtil.getInstance().getDensityDPI());
        bundle2.putFloat("fdpi", SysOSUtil.getInstance().getDensityDPI());
        bundle2.putInt("maptmpmax", i10);
        bundle2.putInt("domtmpmax", i11);
        bundle2.putInt("itstmpmax", i12);
        bundle2.putInt("ssgtmpmax", i13);
        bundle2.putInt("pathchange", 0);
        if (bundle.containsKey("maptheme")) {
            bundle2.putInt("maptheme", bundle.getInt("maptheme"));
        }
        if (bundle.containsKey("mapscene")) {
            bundle2.putInt("mapscene", bundle.getInt("mapscene"));
        }
        if (bundle.containsKey("fontsizelevel")) {
            bundle2.putInt("fontsizelevel", bundle.getInt("fontsizelevel"));
        }
        if (!JNIInitializer.isUserTest()) {
            JNIInitializer.isDebug();
        }
        if (this.f36880v.initWithOptions(bundle2, false)) {
            this.f36880v.SetMapStatus(bundle);
            this.f36832C = true;
            return;
        }
        Log.e(f36823a, "MapControl init fail!");
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("MapControl init fail");
        }
        HashMap map = new HashMap();
        map.put("E", "0");
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "0.2", map);
    }

    public boolean is3DGestureEnable() {
        return this.f36847R;
    }

    public boolean isBaseIndoorMapMode() {
        if (m40739a()) {
            return this.f36880v.IsBaseIndoorMapMode();
        }
        return false;
    }

    public boolean isCanTouchMove() {
        return this.f36850U;
    }

    public boolean isDoubleClickMoveZoom() {
        return this.f36837H;
    }

    public boolean isDoubleClickZoom() {
        return this.f36835F;
    }

    public boolean isDuplicate() {
        return this.f36864h0;
    }

    public boolean isEnableDMoveZoom() {
        return this.f36836G;
    }

    public boolean isEnableIndoor3D() {
        if (m40739a()) {
            return this.f36880v.isEnableIndoor3D();
        }
        return true;
    }

    public boolean isEnableZoom() {
        return this.f36849T;
    }

    public boolean isEnlargeCenterWithDoubleClickEnabled() {
        return this.f36839J;
    }

    public boolean isFlingEnabled() {
        return this.f36867j;
    }

    public boolean isInFocusBarBorder(GeoPoint geoPoint, double d10) {
        return m40739a() && geoPoint != null && this.f36880v.IsPointInFocusBarBorder(geoPoint.getLongitude(), geoPoint.getLatitude(), d10);
    }

    public boolean isInFocusIndoorBuilding(GeoPoint geoPoint) {
        return m40739a() && geoPoint != null && this.f36880v.IsPointInFocusIDRBorder(geoPoint.getLongitude(), geoPoint.getLatitude());
    }

    public boolean isMapAnimationRunning() {
        if (m40739a()) {
            return this.f36880v.isAnimationRunning();
        }
        return false;
    }

    public boolean isMovedMap() {
        return this.f36874p;
    }

    public boolean isNaviMode() {
        if (m40739a()) {
            return this.f36880v.isNaviMode();
        }
        return false;
    }

    public boolean isOverlookGestureEnable() {
        return this.f36848S;
    }

    public boolean isPressedOnPopup(int i10, int i11) {
        return false;
    }

    public boolean isSetBackgroundDraw() {
        AppBaseMap appBaseMap = this.f36880v;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.isSupBackgroundDraw();
    }

    public boolean isStreetArrowShown() {
        if (m40739a()) {
            return this.f36880v.IsStreetArrowShown();
        }
        return false;
    }

    public boolean isStreetCustomMarkerShown() {
        if (m40739a()) {
            return this.f36880v.IsStreetCustomMarkerShown();
        }
        return false;
    }

    public boolean isStreetPOIMarkerShown() {
        if (m40739a()) {
            return this.f36880v.IsStreetPOIMarkerShown();
        }
        return false;
    }

    public boolean isStreetRoadClickable() {
        if (m40739a()) {
            return this.f36880v.IsStreetRoadClickable();
        }
        return false;
    }

    public boolean isTwoTouchClickZoomEnabled() {
        return this.f36838I;
    }

    public void mapStatusChangeStart() {
        if (this.mIsMoving) {
            return;
        }
        this.mIsMoving = true;
        this.mIsAnimating = false;
        if (this.mListeners != null) {
            C4100s mapStatusInner = getMapStatusInner();
            for (int i10 = 0; i10 < this.mListeners.size(); i10++) {
                InterfaceC7677v interfaceC7677v = this.mListeners.get(i10);
                if (interfaceC7677v != null) {
                    interfaceC7677v.mo16722c(mapStatusInner);
                }
            }
        }
    }

    public void onPause() {
        if (m40739a()) {
            this.f36880v.OnPause();
        }
    }

    public void onResume() {
        if (m40739a()) {
            this.f36880v.OnResume();
        }
    }

    public void procGestureForLog(boolean z10, com.baidu.platform.comapi.basestruct.Point point) {
        if (!this.f36834E.f36898a) {
            MapStatus mapStatus = getMapStatus();
            C7627a c7627a = this.f36834E;
            c7627a.f36898a = true;
            c7627a.f36899b = mapStatus.level;
            c7627a.f36900c = new GeoPoint(mapStatus.centerPtX, mapStatus.centerPtY);
            this.f36834E.f36901d = new com.baidu.platform.comapi.basestruct.Point(0, 0);
        }
        if (z10) {
            int iAbs = Math.abs(point.getIntX());
            int iAbs2 = Math.abs(point.getIntY());
            com.baidu.platform.comapi.basestruct.Point point2 = this.f36834E.f36901d;
            point2.setIntX(point2.getIntX() + iAbs);
            com.baidu.platform.comapi.basestruct.Point point3 = this.f36834E.f36901d;
            point3.setIntY(point3.getIntY() + iAbs2);
        }
    }

    public void recycleMemory(RecycleMemoryLevel recycleMemoryLevel) {
        if (m40739a()) {
            this.f36880v.recycleMemory(recycleMemoryLevel.getLevel());
        }
    }

    public void registMapViewListener(InterfaceC7677v interfaceC7677v) {
        List<InterfaceC7677v> list;
        if (interfaceC7677v == null || (list = this.mListeners) == null) {
            return;
        }
        list.add(interfaceC7677v);
    }

    public void removeOneOverlayItem(Bundle bundle) {
        this.f36880v.removeOneOverlayItem(bundle);
    }

    public void removeStreetAllCustomMarker() {
        if (m40739a()) {
            this.f36880v.RemoveStreetAllCustomMarker();
        }
    }

    public void removeStreetCustomMarker(String str) {
        if (m40739a()) {
            this.f36880v.RemoveStreetCustomMaker(str);
        }
    }

    public void saveScreenToLocal(String str, int i10, int i11, int i12, int i13) {
        if (!m40739a() || TextUtils.isEmpty(str)) {
            return;
        }
        String string = null;
        if (i12 != 0 && i13 != 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", i10);
                jSONObject.put("y", i11);
                jSONObject.put("width", i12);
                jSONObject.put("height", i13);
                string = jSONObject.toString();
            } catch (Exception unused) {
            }
        }
        this.f36880v.SaveScreenToLocal(str, string);
    }

    public void scrollBy(int i10, int i11) {
        if (i10 == 0 && i11 == 0) {
            return;
        }
        MapStatus.WinRound winRound = getMapStatus().winRound;
        m40758d(winRound.left + (this.f36883y / 2) + i10, winRound.top + (this.f36884z / 2) + i11);
    }

    public void set3DGestureEnable(boolean z10) {
        this.f36847R = z10;
    }

    public void setActingTwoClickZoom(boolean z10) {
        this.f36846Q = z10;
    }

    public void setAllStreetCustomMarkerVisibility(boolean z10) {
        if (m40739a()) {
            this.f36880v.SetAllStreetCustomMarkerVisibility(z10);
        }
    }

    public void setCanTouchMove(boolean z10) {
        this.f36850U = z10;
    }

    public void setCaptureMapListener(CaptureMapListener captureMapListener) {
        this.f36853X = captureMapListener;
    }

    public void setDoubleClickGesturesCenter(boolean z10) {
        this.f36877s = z10;
    }

    public void setDoubleClickMoveZoomEnable(boolean z10) {
        this.f36837H = z10;
    }

    public void setDoubleClickZoom(boolean z10) {
        this.f36835F = z10;
    }

    public void setEnableIndoor3D(boolean z10) {
        if (m40739a()) {
            this.f36880v.setEnableIndoor3D(z10);
        }
    }

    public void setEnableZoom(boolean z10) {
        this.f36849T = z10;
    }

    public void setEngineMsgListener(EngineMsgListener engineMsgListener) {
        this.f36857b0 = engineMsgListener;
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z10) {
        this.f36839J = z10;
    }

    public void setFlingEnable(boolean z10) {
        this.f36867j = z10;
    }

    public void setHideIndoorPopupListener(InterfaceC7662g interfaceC7662g) {
        this.f36854Y = interfaceC7662g;
    }

    public void setInertialAnimation(boolean z10) {
        this.mIsInertialAnimation = z10;
        this.f36845P = z10;
        this.f36846Q = z10;
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.f36876r = latLng;
    }

    public boolean setLayerSceneMode(long j10, MapSceneMode mapSceneMode) {
        if (m40739a()) {
            return this.f36880v.SetLayerSceneMode(j10, mapSceneMode.getMode());
        }
        return false;
    }

    public void setMapClickEnable(boolean z10) {
        this.f36830A = z10;
    }

    public int setMapControlMode(MapControlMode mapControlMode) {
        if (!m40739a()) {
            return -1;
        }
        this.f36868j0 = mapControlMode;
        return this.f36880v.SetMapControlMode(mapControlMode.f36888b);
    }

    public void setMapFirstFrameCallback(MapFirstFrameCallback mapFirstFrameCallback) {
        this.f36873o = mapFirstFrameCallback;
    }

    public void setMapRenderModeChangeListener(MapRenderModeChangeListener mapRenderModeChangeListener) {
        this.f36856a0 = mapRenderModeChangeListener;
    }

    public void setMapScene(int i10) {
        if (i10 == getMapScene()) {
            return;
        }
        this.f36870l = i10;
        if (m40739a()) {
            this.f36880v.setMapScene(this.f36870l);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatus(MapStatus mapStatus) {
        if (!m40739a() || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt("left", mapStatus.winRound.left);
        bundle.putInt("right", mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putInt("animatime", mapStatus.animationTime);
        bundle.putInt("animation", mapStatus.hasAnimation);
        bundle.putInt("animationType", mapStatus.animationType);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
        mapStatusChangeStart();
        this.f36880v.SetMapStatus(bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatusWithAnimation(MapStatus mapStatus, int i10) {
        if (!m40739a() || this.f36880v == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        if (isCompass || this.f36839J) {
            bundle.putDouble("centerptx", mapStatus.centerPtX);
            bundle.putDouble("centerpty", mapStatus.centerPtY);
        } else if (this.f36875q == null || !this.f36877s) {
            LatLng latLng = this.f36876r;
            if (latLng == null || !this.f36877s) {
                bundle.putDouble("centerptx", mapStatus.centerPtX);
                bundle.putDouble("centerpty", mapStatus.centerPtY);
            } else {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
                bundle.putDouble("centerptx", geoPointLl2mc.getLongitudeE6());
                bundle.putDouble("centerpty", geoPointLl2mc.getLatitudeE6());
            }
        } else {
            Projection projection = this.f36859d0.get().getProjection();
            Point point = this.f36875q;
            GeoPoint geoPointFromPixels = projection.fromPixels(point.x, point.y);
            bundle.putDouble("centerptx", geoPointFromPixels.getLongitudeE6());
            bundle.putDouble("centerpty", geoPointFromPixels.getLatitudeE6());
        }
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt("left", mapStatus.winRound.left);
        bundle.putInt("right", mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putInt("animation", 1);
        bundle.putInt("animatime", i10);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
        mapStatusChangeStart();
        this.mIsAnimating = true;
        this.f36880v.SetMapStatus(bundle);
    }

    public boolean setMapTheme(int i10, Bundle bundle) {
        if (!m40739a()) {
            return false;
        }
        if (this.f36880v.getMapTheme() == i10) {
            return true;
        }
        this.f36871m = i10;
        return this.f36880v.setMapTheme(i10, bundle);
    }

    public boolean setMapThemeScene(int i10, int i11, Bundle bundle) {
        if (!m40739a()) {
            return false;
        }
        if (this.f36880v.getMapTheme() == i10 && this.f36880v.getMapScene() == i11) {
            return true;
        }
        this.f36871m = i10;
        this.f36870l = i11;
        return this.f36880v.setMapThemeScene(i10, i11, bundle);
    }

    public void setMapViewInterface(MapViewInterface mapViewInterface) {
        this.f36859d0 = new SoftReference<>(mapViewInterface);
    }

    public void setMapViewListener(MapViewListener mapViewListener) {
        this.f36852W = mapViewListener;
    }

    public void setMapViewSurfaceListener(MapViewSurfaceListener mapViewSurfaceListener) {
        this.f36858c0 = mapViewSurfaceListener;
    }

    public void setMaxAndMinZoomLevel(float f10, float f11) {
        this.mMaxZoomLevel = f10;
        this.mMinZoomLevel = f11;
    }

    public void setNaviMapViewListener(NaviMapViewListener naviMapViewListener) {
        this.f36860e0 = naviMapViewListener;
    }

    public void setNetStatus(int i10) {
        EngineMsgListener engineMsgListener = this.f36857b0;
        if (engineMsgListener == null) {
            return;
        }
        if (i10 == 1) {
            engineMsgListener.onLongLinkConnect();
        } else if (i10 == 2 && this.f36869k != i10) {
            engineMsgListener.onLongLinkDisConnect();
        }
        this.f36869k = i10;
    }

    public void setOverlayListener(InterfaceC7678w interfaceC7678w) {
        this.mOverlayListener = interfaceC7678w;
    }

    public void setOverlayMapCallBack(C7671p c7671p) {
        AppBaseMap appBaseMap;
        if (c7671p == null || (appBaseMap = this.f36880v) == null) {
            return;
        }
        appBaseMap.SetCallback(c7671p);
    }

    public void setOverlookGestureEnable(boolean z10) {
        this.f36848S = z10;
    }

    public void setPointGesturesCenter(Point point) {
        this.f36875q = point;
    }

    public void setRecommendPOIScene(RecommendPoiScene recommendPoiScene) {
        if (m40739a()) {
            this.f36880v.setRecommendPOIScene(recommendPoiScene.value);
        }
    }

    public void setSDKLayerBelowBmLayer(boolean z10) {
        this.f36851V = z10;
    }

    public void setScreenSize(int i10, int i11) {
        this.f36883y = i10;
        this.f36884z = i11;
    }

    public void setStreetArrowClickListener(InterfaceC7680y interfaceC7680y) {
        this.f36855Z = interfaceC7680y;
    }

    public void setStreetArrowShow(boolean z10) {
        if (m40739a()) {
            this.f36880v.SetStreetArrowShow(z10);
        }
    }

    public void setStreetMarkerClickable(String str, boolean z10) {
        if (m40739a()) {
            this.f36880v.SetStreetMarkerClickable(str, z10);
        }
    }

    public void setStreetRoadClickable(boolean z10) {
        if (m40739a()) {
            this.f36880v.SetStreetRoadClickable(z10);
        }
    }

    public void setStyleMode(MapStyleMode mapStyleMode) {
        if (m40739a()) {
            this.f36880v.SetStyleMode(mapStyleMode.getMode());
        }
    }

    public void setSupBackgroundDraw(boolean z10) {
        AppBaseMap appBaseMap = this.f36880v;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setSupBackgroundDraw(z10);
    }

    public void setTargetStreetCustomMarkerVisibility(boolean z10, String str) {
        if (m40739a()) {
            this.f36880v.SetTargetStreetCustomMarkerVisibility(z10, str);
        }
    }

    public void setTravelMode(boolean z10) {
        this.f36872n = z10;
    }

    public void setTwoTouchClickZoomEnabled(boolean z10) {
        this.f36838I = z10;
    }

    public void setUniversalFilter(String str) {
        if (m40739a()) {
            this.f36880v.setUniversalFilter(str);
        }
    }

    public void showBaseIndoorMap(boolean z10) {
        if (m40739a()) {
            this.f36880v.ShowBaseIndoorMap(z10);
        }
    }

    public void showStreetPOIMarker(boolean z10) {
        if (m40739a()) {
            this.f36880v.ShowStreetPOIMarker(z10);
        }
    }

    public void showUniversalLayer(Bundle bundle) {
        if (m40739a()) {
            this.f36880v.showUniversalLayer(bundle);
        }
    }

    public void startIndoorAnimation() {
        if (m40739a()) {
            this.f36880v.StartIndoorAnimation();
        }
    }

    public boolean switchBaseIndoorMapFloor(String str, String str2) {
        if (m40739a()) {
            return this.f36880v.SwitchBaseIndoorMapFloor(str, str2);
        }
        return false;
    }

    public void unInit() {
        AppBaseMap appBaseMap;
        m40752d();
        Handler handler = this.f36882x;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f36882x = null;
        }
        List<AppBaseMap> list = f36829g;
        if (list != null) {
            list.remove(this.f36880v);
        }
        List<InterfaceC7677v> list2 = this.mListeners;
        if (list2 != null) {
            list2.clear();
        }
        if (this.f36832C && (appBaseMap = this.f36880v) != null) {
            appBaseMap.Release();
            this.f36880v = null;
            this.f36832C = false;
        }
        if (this.f36856a0 != null) {
            this.f36856a0 = null;
        }
    }

    public void unInitForMultiTextureView() {
        AppBaseMap appBaseMap;
        if (!this.f36832C || (appBaseMap = this.f36880v) == null) {
            return;
        }
        appBaseMap.Release();
        this.f36880v = null;
        this.f36832C = false;
    }

    public void updateDrawFPS() {
        if (m40739a()) {
            this.f36880v.updateDrawFPS();
        }
    }

    public void updateOneOverlayItem(Bundle bundle) {
        this.f36880v.updateOneOverlayItem(bundle);
    }

    public int MapMsgProc(int i10, int i11, int i12) {
        return MapMsgProc(i10, i11, i12, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d);
    }

    public void saveScreenToLocal(String str) {
        saveScreenToLocal(str, 0, 0, 0, 0);
    }

    /* JADX INFO: renamed from: d */
    public void m40758d(int i10, int i11) {
        if (m40739a()) {
            this.f36880v.MoveToScrPoint(i10, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m40748c() {
        this.f36836G = false;
        this.f36842M = LlmConfig.TEMPERATURE_MIN;
        this.f36840K = -1.0f;
        this.f36841L = -1.0f;
    }

    public void setMapStatus(Bundle bundle) {
        if (m40739a()) {
            this.f36880v.SetMapStatus(bundle);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatus(MapStatus mapStatus, boolean z10) {
        if (!m40739a() || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt("left", mapStatus.winRound.left);
        bundle.putInt("right", mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putInt("animation", 0);
        bundle.putInt("animatime", 0);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", z10 ? 1 : 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
        this.f36880v.SetMapStatus(bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatusWithAnimation(MapStatus mapStatus, int i10, boolean z10) {
        if (!m40739a() || this.f36880v == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt("left", mapStatus.winRound.left);
        bundle.putInt("right", mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putInt("animation", 1);
        bundle.putInt("animatime", i10);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", z10 ? 1 : 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
        this.f36880v.SetMapStatus(bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatusWithAnimation(MapStatus mapStatus, int i10, int i11) {
        if (!m40739a() || this.f36880v == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("animationType", i10);
        bundle.putInt("animatime", i11);
        bundle.putInt("left", mapStatus.winRound.left);
        bundle.putInt("right", mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        if (i10 != 4) {
            bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
            bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, mapStatus.rotation);
            bundle.putDouble("overlooking", mapStatus.overlooking);
            bundle.putDouble("centerptx", mapStatus.centerPtX);
            bundle.putDouble("centerpty", mapStatus.centerPtY);
            bundle.putDouble("centerptz", mapStatus.centerPtZ);
            bundle.putLong("gleft", mapStatus.geoRound.left);
            bundle.putLong("gright", mapStatus.geoRound.right);
            bundle.putLong("gbottom", mapStatus.geoRound.bottom);
            bundle.putLong("gtop", mapStatus.geoRound.top);
            bundle.putFloat("xoffset", mapStatus.xOffset);
            bundle.putFloat("yoffset", mapStatus.yOffset);
            bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
            bundle.putString("panoid", mapStatus.panoId);
            bundle.putInt("autolink", 0);
            bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
            bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
            bundle.putInt("ssext", mapStatus.streetExt);
            bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
            bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
            bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
        }
        this.f36880v.SetNewMapStatus(bundle);
    }

    /* JADX INFO: renamed from: b */
    private void m40744b() {
        MessageProxy.registerMessageHandler(4000, this.f36882x);
        MessageProxy.registerMessageHandler(519, this.f36882x);
        MessageProxy.registerMessageHandler(39, this.f36882x);
        MessageProxy.registerMessageHandler(512, this.f36882x);
        MessageProxy.registerMessageHandler(65297, this.f36882x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_VSTREETCLICKBACKGROUND, this.f36882x);
        MessageProxy.registerMessageHandler(50, this.f36882x);
        MessageProxy.registerMessageHandler(51, this.f36882x);
        MessageProxy.registerMessageHandler(65301, this.f36882x);
        MessageProxy.registerMessageHandler(41, this.f36882x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE, this.f36882x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_PRISM_FLOOR_ANIMATE_STOP, this.f36882x);
    }

    /* JADX INFO: renamed from: a */
    private boolean m40739a() {
        return this.f36832C && this.f36880v != null;
    }

    /* JADX INFO: renamed from: a */
    private void m40738a(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        f36825c = x10;
        f36826d = y10;
        MapMsgProc(4, 0, x10 | (y10 << 16));
        f36827e = true;
        this.f36861f0 = motionEvent.getDownTime();
    }

    /* JADX INFO: renamed from: a */
    private boolean m40742a(int i10, int i11, boolean z10) {
        SoftReference<MapViewInterface> softReference = this.f36859d0;
        if (softReference != null && softReference.get() != null) {
            int zoomUnitsInMeter = (int) (((double) this.nearlyRadius) * getZoomUnitsInMeter());
            MapViewInterface mapViewInterface = this.f36859d0.get();
            int size = mapViewInterface.getBmlayers().size() - 1;
            while (size >= 0) {
                int i12 = i10;
                int i13 = i11;
                boolean z11 = z10;
                if (mapViewInterface.getBmlayers().get(size).m40479a(i12, i13, zoomUnitsInMeter, z11, this.f36851V)) {
                    return true;
                }
                size--;
                i10 = i12;
                i11 = i13;
                z10 = z11;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m40741a(int i10, int i11, int i12) {
        int i13;
        long j10;
        int iOptInt;
        int i14;
        String strGetNearlyObjID;
        boolean z10 = false;
        if (!m40739a()) {
            return false;
        }
        SoftReference<MapViewInterface> softReference = this.f36859d0;
        if (softReference != null && softReference.get() != null) {
            MapViewInterface mapViewInterface = this.f36859d0.get();
            long j11 = 0;
            try {
                int size = mapViewInterface.getOverlays().size() - 1;
                while (true) {
                    if (size < 0) {
                        i14 = -1;
                        iOptInt = -1;
                        j10 = j11;
                        break;
                        break;
                    }
                    Overlay overlay = mapViewInterface.getOverlays().get(size);
                    if (overlay.mType == 27) {
                        j10 = overlay.mLayerID;
                        try {
                            int zoomUnitsInMeter = (int) (((double) this.nearlyRadius) * getZoomUnitsInMeter());
                            AppBaseMap appBaseMap = this.f36880v;
                            if (appBaseMap != null && (strGetNearlyObjID = appBaseMap.GetNearlyObjID(j10, i11, i12, zoomUnitsInMeter)) != null && !strGetNearlyObjID.equals("")) {
                                JSONObject jSONObject = (JSONObject) new JSONObject(strGetNearlyObjID).getJSONArray("dataset").get(0);
                                int i15 = jSONObject.getInt("itemindex");
                                try {
                                    iOptInt = jSONObject.optInt("clickindex", -1);
                                    z10 = true;
                                    i14 = i15;
                                    break;
                                } catch (JSONException unused) {
                                    i13 = i15;
                                    j11 = j10;
                                    iOptInt = -1;
                                    j10 = j11;
                                    i14 = i13;
                                    break;
                                }
                            }
                            j11 = j10;
                        } catch (JSONException unused2) {
                            i13 = -1;
                        }
                        j11 = j10;
                        iOptInt = -1;
                        j10 = j11;
                        i14 = i13;
                        break;
                        break;
                    }
                    size--;
                }
            } catch (JSONException unused3) {
                i13 = -1;
            }
            if (i10 == 1 && getMapViewListener() != null && getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels = mapViewInterface.getProjection().fromPixels(i11, i12);
                if (iOptInt != -1) {
                    getMapViewListener().onClickedItem(i14, iOptInt, geoPointFromPixels, j10);
                } else {
                    getMapViewListener().onClickedItem(i14, geoPointFromPixels, j10);
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    private MapStatus m40737a(boolean z10) {
        if (!m40739a()) {
            return new MapStatus();
        }
        Bundle bundleGetMapStatus = this.f36880v.GetMapStatus(z10);
        if (bundleGetMapStatus == null) {
            return new MapStatus();
        }
        MapStatus mapStatus = new MapStatus();
        mapStatus.level = (float) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
        mapStatus.rotation = (int) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
        mapStatus.overlooking = (int) bundleGetMapStatus.getDouble("overlooking");
        mapStatus.centerPtX = bundleGetMapStatus.getDouble("centerptx");
        mapStatus.centerPtY = bundleGetMapStatus.getDouble("centerpty");
        mapStatus.centerPtZ = bundleGetMapStatus.getDouble("centerptz");
        mapStatus.winRound.left = bundleGetMapStatus.getInt("left");
        mapStatus.winRound.right = bundleGetMapStatus.getInt("right");
        mapStatus.winRound.top = bundleGetMapStatus.getInt("top");
        mapStatus.winRound.bottom = bundleGetMapStatus.getInt("bottom");
        mapStatus.geoRound.left = bundleGetMapStatus.getLong("gleft");
        mapStatus.geoRound.right = bundleGetMapStatus.getLong("gright");
        mapStatus.geoRound.top = bundleGetMapStatus.getLong("gtop");
        mapStatus.geoRound.bottom = bundleGetMapStatus.getLong("gbottom");
        mapStatus.xOffset = bundleGetMapStatus.getFloat("xoffset");
        mapStatus.yOffset = bundleGetMapStatus.getFloat("yoffset");
        mapStatus.bfpp = bundleGetMapStatus.getInt("bfpp") == 1;
        mapStatus.panoId = bundleGetMapStatus.getString("panoid");
        mapStatus.streetIndicateAngle = bundleGetMapStatus.getFloat("siangle");
        mapStatus.isBirdEye = bundleGetMapStatus.getInt("isbirdeye") == 1;
        mapStatus.streetExt = bundleGetMapStatus.getInt("ssext");
        mapStatus.roadOffsetX = bundleGetMapStatus.getFloat("roadOffsetX");
        mapStatus.roadOffsetY = bundleGetMapStatus.getFloat("roadOffsetY");
        mapStatus.bOverlookSpringback = bundleGetMapStatus.getInt("boverlookback") == 1;
        mapStatus.minOverlooking = (int) bundleGetMapStatus.getFloat("minoverlook");
        mapStatus.xScreenOffset = bundleGetMapStatus.getFloat("xScreenOffset");
        mapStatus.yScreenOffset = bundleGetMapStatus.getFloat("yScreenOffset");
        mapStatus.adapterZoomUnits = bundleGetMapStatus.getFloat("adapterZoomUnits");
        MapStatus.GeoBound geoBound = mapStatus.geoRound;
        if (geoBound.left <= -20037508) {
            geoBound.left = -20037508L;
        }
        if (geoBound.right >= 20037508) {
            geoBound.right = 20037508L;
        }
        if (geoBound.top >= 20037508) {
            geoBound.top = 20037508L;
        }
        if (geoBound.bottom <= -20037508) {
            geoBound.bottom = -20037508L;
        }
        return mapStatus;
    }
}
